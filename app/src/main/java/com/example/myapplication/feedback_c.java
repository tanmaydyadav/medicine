package com.example.myapplication;

public class feedback_c {

    String user_namee, your_email, your_mno, your_feedback;


    public feedback_c() {
    }

    public feedback_c(String user_namee, String your_email, String your_mno, String your_feedback) {
        this.user_namee = user_namee;
        this.your_email = your_email;
        this.your_mno = your_mno;
        this.your_feedback = your_feedback;
    }

    public String getUser_namee() {
        return user_namee;
    }

    public void setUser_namee(String user_namee) {
        this.user_namee = user_namee;
    }

    public String getYour_email() {
        return your_email;
    }

    public void setYour_email(String your_email) {
        this.your_email = your_email;
    }

    public String getYour_mno() {
        return your_mno;
    }

    public void setYour_mno(String your_mno) {
        this.your_mno = your_mno;
    }

    public String getYour_feedback() {
        return your_feedback;
    }

    public void setYour_feedback(String your_feedback) {
        this.your_feedback = your_feedback;
    }
}
