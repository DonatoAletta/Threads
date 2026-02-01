package org.example.queue.job;

import org.example.entity.job.Job;

import java.util.LinkedList;
import java.util.Queue;

public class JobQueue {
    private final Queue<Job> queue = new LinkedList<>();

    public synchronized void put(Job job) {
        queue.add(job);
        notify();
    }

    public synchronized Job take()throws InterruptedException {
        while (queue.isEmpty()) {
            wait();
        }
        return queue.poll();
    }
}
