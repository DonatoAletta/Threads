package org.example;


import org.example.entity.worker.Worker;
import org.example.entity.worker.WorkerInit;
import org.example.service.WorkerService;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        WorkerInit worker = new WorkerInit();

        List<Worker> workers = worker.initWorkers();

        for (Worker w : workers) {
            WorkerService ws = new WorkerService(w);
            ws.start();
        }

        for (Worker w : workers) {
            System.out.println(w.getName() + " jobs completed: " + w.getJobMetric());
        }
    }
}