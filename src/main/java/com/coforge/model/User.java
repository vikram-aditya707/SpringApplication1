package com.coforge.model;

public class User {

    private int userId;
    private String userName;
    private int userAge;

    public User(int userId, String userName, int userAge) {
        super();
        this.userId = userId;
        this.userName = userName;
        this.userAge = userAge;
    }

    public int getUserId() {
        return userId;
    }

    public String getUserName() {
        return userName;
    }

    public int getUserAge() {
        return userAge;
    }
}