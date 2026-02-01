package org.example.service;

import org.example.entity.worker.Worker;

public class WorkerService extends Thread {
    private Worker worker;

    public WorkerService(Worker worker) {
        this.worker = worker;
    }

    @Override
    public void run() {
        System.out.println("Worker: " + worker.getName() +
                " started his job: " + worker.getJob());

        for (int i = 0; i < 100000; i++) {
            worker.incrementCompletedJobs();
        }
    }
}
