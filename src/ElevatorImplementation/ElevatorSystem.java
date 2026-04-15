package ElevatorImplementation;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ElevatorSystem {
    List<Elevator> elevators;
    Scheduler scheduler;
    ExecutorService executorService;

    ElevatorSystem(int numElevators){
        elevators = new ArrayList<>();
        scheduler = new Scheduler();
        executorService = Executors.newFixedThreadPool(numElevators);
        for (int i = 1; i <= numElevators; i++) {
            Elevator e = new Elevator(i);
            elevators.add(e);
            executorService.submit(e);
        }
    }

    public void requestElevator(int floor, Direction direction) {
        ExternalRequest request = new ExternalRequest(floor, direction);

        Elevator e = scheduler.assignElevator(elevators, request);
        System.out.println("Assigned Elevator " + e.id + " to floor " + floor);

        e.addExternalRequest(request);
    }

    public void internalRequest(int elevatorId, int destination) {
        Elevator e = elevators.get(elevatorId - 1);
        e.addInternalRequest(new InternalRequest(destination));
    }

    public void shutdown() {
        executorService.shutdownNow();
    }
}
