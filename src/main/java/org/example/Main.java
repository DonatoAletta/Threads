package org.example;


import org.example.entity.worker.Worker;
import org.example.queue.job.JobQueue;
import org.example.queue.producer.JobProducer;
import org.example.service.WorkerService;

public class Main {
    public static void main(String[] args) throws InterruptedException {

        JobQueue queue = new JobQueue();

        WorkerService w1 = new WorkerService(new Worker("Nathan", "Lumberjack"), queue);
        WorkerService w2 = new WorkerService(new Worker("John", "Farmer"), queue);

        w1.start();
        w2.start();

        JobProducer producer = new JobProducer(queue);
        producer.start();

        producer.join();

        w1.interrupt();
        w2.interrupt();
    }
}