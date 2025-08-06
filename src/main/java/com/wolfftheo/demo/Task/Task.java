package com.wolfftheo.demo.Task;



public class Task {
    
    private int id;
    private String title;
    private boolean done;

    Task() {}
    Task(String title) {
        this.id = 0;
        this.title = title;
        this.done = false;
    }

    public Task(int id, String title, boolean done){
        this.id = id;
        this.title = title;
        this.done = done;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public boolean isDone() {
        return done;
    }

    public void setDone(boolean done) {
        this.done = done;
    }

}
