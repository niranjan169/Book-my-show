package service;

import model.User;
import model.Show;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;

public class WaitlistService {
    private final Map<String, Queue<User>> waitlist = new ConcurrentHashMap<>();

    public void addToWaitlist(User user, Show show) {
        waitlist.computeIfAbsent(show.getShowId(), k -> new ConcurrentLinkedQueue<>()).add(user);
        System.out.println("User " + user.getName() + " added to waitlist for show " + show.getShowId());
    }

    public User notifyNextUser(Show show) {
        Queue<User> queue = waitlist.get(show.getShowId());
        if (queue != null && !queue.isEmpty()) {
            User nextUser = queue.poll();
            System.out.println("Notifying next user from waitlist: " + nextUser.getName());
            return nextUser;
        }
        return null;
    }
}
