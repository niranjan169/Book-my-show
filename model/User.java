package model;

public class User {
    private final String userId;
    private final String name;
    private final String email;

    public User(String userId, String name, String email) {
        this.userId = userId;
        this.name = name;
        this.email = email;
    }

    public String getUserId() { return userId; }
    public String getName() { return name; }
    public String getEmail() { return email; }

    public void login() {
        System.out.println("User " + name + " logged in.");
    }

    public void logout() {
        System.out.println("User " + name + " logged out.");
    }
}
