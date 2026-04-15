package ElevatorImplementation;

import java.util.Collections;
import java.util.TreeSet;
import java.util.concurrent.PriorityBlockingQueue;

public class Elevator  implements Runnable{
    int id;
    volatile int currentFloor;
    volatile Direction direction;
    PriorityBlockingQueue<Integer> upStops;
    PriorityBlockingQueue<Integer> downStops;

    public Elevator(int id) {
        this.id = id;
        this.currentFloor = 1;
        this.direction = Direction.IDLE;
        this.upStops = new PriorityBlockingQueue<>();
        this.downStops = new PriorityBlockingQueue<>(10, Collections.reverseOrder());
    }

    public synchronized void addExternalRequest(ExternalRequest request){
        if(currentFloor < request.getFloor()){
            upStops.offer(request.getFloor());
        }else if (currentFloor > request.getFloor()){
            downStops.offer(request.getFloor());
        }
    }

    public synchronized void addInternalRequest(InternalRequest request){
        if(currentFloor < request.getDestinationFloor()){
            upStops.offer(request.getDestinationFloor());
        }else if (currentFloor > request.getDestinationFloor()){
            downStops.offer(request.getDestinationFloor());
        }
    }

    private void moveUp() throws InterruptedException{
        while(!upStops.isEmpty()){
            int  next = upStops.poll();
            travelTo(next);
        }
    }

    private void moveDown() throws InterruptedException{
        while(!downStops.isEmpty()){
            int  next = downStops.poll();
            travelTo(next);
        }
    }

    private void travelTo (int floor) throws InterruptedException{
        while(currentFloor != floor){
            if(currentFloor < floor) currentFloor++;
            else currentFloor--;
            System.out.println("Elevator " + id + " at floor " + currentFloor);
            Thread.sleep(500); // simulate movement
        }
    }

    @Override
    public void run() {
        try {
            while (true) {
                if (direction == Direction.UP || direction == Direction.IDLE) {
                    if (!upStops.isEmpty()) {
                        direction = Direction.UP;
                        moveUp();
                    } else if (!downStops.isEmpty()) {
                        direction = Direction.DOWN;
                        moveDown();
                    } else {
                        direction = Direction.IDLE;
                        Thread.sleep(300);
                    }
                } else {
                    if (!downStops.isEmpty()) {
                        direction = Direction.DOWN;
                        moveDown();
                    } else if (!upStops.isEmpty()) {
                        direction = Direction.UP;
                        moveUp();
                    } else {
                        direction = Direction.IDLE;
                        Thread.sleep(300);
                    }
                }
                System.out.println("Elevator " + id + " moved to floor " + currentFloor + " going " + direction);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public boolean isMovingToward(int floor, Direction reqDir){
        if(direction == Direction.IDLE) return true;
        if(direction == reqDir) {
            if(direction == Direction.UP && floor >= currentFloor) return  true;
            if(direction == Direction.DOWN && floor <= currentFloor) return  true;
        }
        return false;
    }

    public int distanceTo(int floor){
        return Math.abs(currentFloor - floor);
    }

}
