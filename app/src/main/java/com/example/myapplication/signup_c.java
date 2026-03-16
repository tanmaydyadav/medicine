package com.example.myapplication;

public class signup_c {

    public signup_c() {
    }

    String username,password,confirm_pass;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getConfirm_pass() {
        return confirm_pass;
    }

    public void setConfirm_pass(String confirm_pass) {
        this.confirm_pass = confirm_pass;
    }

    public signup_c(String username, String password, String confirm_pass) {
        this.username = username;
        this.password = password;
        this.confirm_pass = confirm_pass;

    }

}