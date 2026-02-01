package org.example.entity.worker;

import java.util.ArrayList;
import java.util.List;

public class WorkerInit {

    public List<Worker> initWorkers(){
        List<Worker> workers = new ArrayList<Worker>();
        workers.add(new Worker("John", "Firefighter"));
        workers.add(new Worker("Ambra", "Climber"));
        workers.add(new Worker("Bob", "Barman"));
        workers.add(new Worker("Christal", "Lumberjack"));

        return workers;
    }
}
