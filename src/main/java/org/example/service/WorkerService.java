package org.example.service;

import org.example.entity.job.Job;
import org.example.entity.worker.Worker;
import org.example.queue.job.JobQueue;

public class WorkerService extends Thread {
    private Worker worker;
    private final JobQueue jobQueue;

    public WorkerService(Worker worker, JobQueue jobQueue) {
        this.worker = worker;
        this.jobQueue = jobQueue;
    }

    @Override
    public void run() {
        try{
            while (true) {
                Job job = jobQueue.take();
                job.execute();
            }
        } catch (InterruptedException e) {
            System.out.println("Worker Service Interrupted");
        }
    }
}
