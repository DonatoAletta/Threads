package org.example.entity.worker;

import org.example.metric.JobMetric;

public class Worker {
    private String name;
    private String job;
    private JobMetric jobMetric;


    public Worker(String name, String job) {
        this.name = name;
        this.job = job;
        this.jobMetric = new JobMetric();
    }

    public String getName() {
        return name;
    }

    public String getJob() {
        return job;
    }

    public void incrementCompletedJobs() {
        this.jobMetric.incrementCompletedJobs();
    }

    public int getJobMetric() {
        return jobMetric.getCompletedJobs();
    }
}
