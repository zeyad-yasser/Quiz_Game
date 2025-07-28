package org.example;

public class User {
    private String  userName;
    private int userRecord=0;
    User(){}
    User(String userName, int userRecord) {
       this.userName=userName;
       this.userRecord= userRecord;
   }
    void setUserName(String userName) {
       this.userName= userName;
    }
    void setUserRecord(int userRecord) { this.userRecord= userRecord;}
    String getUserName() {
        return this.userName;
    }
    int getUserRecord() {
       return this.userRecord;
    }

    void increaseUserRecord() {
        this.userRecord++;
    }

}
