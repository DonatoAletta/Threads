package org.example.queue.producer;

import org.example.entity.job.Job;
import org.example.queue.job.JobQueue;

public class JobProducer extends Thread {

    private final JobQueue jobQueue;

    public JobProducer(JobQueue jobQueue) {
        this.jobQueue = jobQueue;
    }

    @Override
    public void run() {
        for (int i = 0; i < 100000; i++) {
            jobQueue.put(new Job(i));
        }
    }
}
