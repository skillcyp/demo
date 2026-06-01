package org.example.demo20;

public class Service {
    public static User getUser() {
        return user;
    }

    public static void setUser(User user) {
        Service.user = user;
    }

    public static  User user;

}
