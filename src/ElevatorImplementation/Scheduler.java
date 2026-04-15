package ElevatorImplementation;

import java.util.List;

public class Scheduler {
    public Elevator assignElevator(List<Elevator> elevators, ExternalRequest externalRequest){
        Elevator best = null;
        int minDistance = Integer.MAX_VALUE;
        for(Elevator elevator : elevators){
            if(elevator.isMovingToward(externalRequest.getFloor(), externalRequest.getDirection())) {
                int distance = elevator.distanceTo(externalRequest.getFloor());
                if (distance < minDistance) {
                    minDistance = distance;
                    best = elevator;
                }
            }
        }

        if (best == null) {
            for (Elevator e : elevators) {
                int dist = e.distanceTo(externalRequest.getFloor());
                if (dist < minDistance) {
                    minDistance = dist;
                    best = e;
                }
            }
        }
        return best;
    }
}
