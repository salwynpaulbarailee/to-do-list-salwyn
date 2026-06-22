package com.prototype.to_dolist;

public class Task {
    private int id;
    private String item;
    private boolean completed;

    public Task(int id, String item, boolean completed) {
        this.id = id;
        this.item = item;
        this.completed = completed;
    }

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getItem() {
        return item;
    }
    public void setItem(String item) {
        this.item = item;
    }
    public boolean isCompleted() {
        return completed;
    }
    public void setCompleted(boolean completed) {
        this.completed = completed;
    }


}
