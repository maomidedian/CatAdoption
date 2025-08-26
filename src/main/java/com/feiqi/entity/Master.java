package com.feiqi.entity;

public class Master {
    public Master(){};

    public Master(String username, String userpwd) {
        this.username = username;
        this.userpwd = userpwd;
    }

    private String username;
    private String userpwd;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getUserpwd() {
        return userpwd;
    }

    public void setUserpwd(String userpwd) {
        this.userpwd = userpwd;
    }
}
