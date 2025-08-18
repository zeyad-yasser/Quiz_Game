package org.example;


public class User {
    private String userName;
    private int userRecord = 0;

    public User(String userName) {
        this.userName = userName;
    }

    public String getUserName() {
        return userName;
    }

    public int getUserRecord() {
        return userRecord;
    }

    public void increaseUserRecord() {
        userRecord++;
    }
}

