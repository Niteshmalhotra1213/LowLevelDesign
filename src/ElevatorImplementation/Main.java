package ElevatorImplementation;

public class Main {

    public static void main(String[] args) throws InterruptedException {
            ElevatorSystem system = new ElevatorSystem(3);

            system.requestElevator(3, Direction.UP);
            system.requestElevator(7, Direction.DOWN);
            system.requestElevator(2, Direction.DOWN);
            system.internalRequest(1, 5);
            system.internalRequest(2, 4);
            system.requestElevator(8, Direction.UP);
            system.requestElevator(5, Direction.UP);

            Thread.sleep(2000);


        }
    }

