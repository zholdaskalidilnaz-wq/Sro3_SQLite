package com.example.myapplication;

public class Task {
    int id;
    String title;
    String deadline;
    String category;

    public Task(int id, String title, String deadline, String category) {
        this.id = id;
        this.title = title;
        this.deadline = deadline;
        this.category = category;
    }
}