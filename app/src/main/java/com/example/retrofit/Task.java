package com.example.retrofit;
public class Task {
    private int id;
    private String title;

    /** Informacja czy zadanie jest juz wykonane. */
    private boolean done;
    public int getId() {
        return id;
    }
    public String getTitle() {
        return title;
    }
    public boolean isDone() {
        return done;
    }
}