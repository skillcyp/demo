package org.example.demo20;

public class User {
    public User(String fullfio, String role) {
        this.fullfio = fullfio;
        this.role = role;
    }

    public String getFullfio() {
        return fullfio;
    }

    public String getRole() {
        return role;
    }

    private String fullfio;
    private  String role;
}
