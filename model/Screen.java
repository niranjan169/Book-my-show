package model;

import java.util.ArrayList;
import java.util.List;

public class Screen {
    private final String screenId;
    private final Theatre theatre;
    private final List<Seat> seats;

    public Screen(String screenId, Theatre theatre) {
        this.screenId = screenId;
        this.theatre = theatre;
        this.seats = new ArrayList<>();
    }

    public void addSeat(Seat seat) {
        seats.add(seat);
    }

    public String getScreenId() { return screenId; }
    public Theatre getTheatre() { return theatre; }
    public List<Seat> getSeats() { return seats; }
}
