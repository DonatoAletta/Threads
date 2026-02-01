package org.example.entity.job;

public class Job {

    private final int id;

    public Job(int id) {
        this.id = id;
    }

    public void execute() {
        System.out.println(
                Thread.currentThread().getName() + ": Job " + id + " is executing"
        );
    }
}
