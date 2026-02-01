package org.example.metric;

import java.util.concurrent.atomic.AtomicInteger;

public class JobMetric {
    private final AtomicInteger jobsCompleted = new AtomicInteger();

    public void incrementCompletedJobs() {
        jobsCompleted.incrementAndGet();
    }

    public int getCompletedJobs() {
        return jobsCompleted.get();
    }
}
