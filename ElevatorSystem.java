import java.util.*;

interface ElevatorOperations {
    void requestFloor(int floor);
    void start();
}

class Elevator implements ElevatorOperations {
    private int currentFloor = 0;
    private boolean goingUp = true;
    private Set<Integer> requestedFloors = new TreeSet<>();
    private final int MAX_FLOOR = 10;
    private final int MIN_FLOOR = 0;

    // Request a floor
    public void requestFloor(int floor) {
        if (floor < MIN_FLOOR || floor > MAX_FLOOR) {
            System.out.println("Invalid floor. Please enter a floor between 0 and 10.");
        } else if (floor == currentFloor) {
            System.out.println("Elevator is already on this floor.");
        } else if (requestedFloors.contains(floor)) {
            System.out.println("Floor " + floor + " is already in queue.");
        } else {
            requestedFloors.add(floor);
            System.out.println("Floor " + floor + " requested.");
        }
    }

    
    public void start() {
        while (true) {
            if (requestedFloors.isEmpty()) {
                System.out.println("\n[INFO] No requests. Elevator waiting at floor " + currentFloor + ".");
                waitForUserInput();  
            } else {
                moveElevator();
            }
        }
    }

 
    private void moveElevator() {
        List<Integer> sortedFloors = new ArrayList<>(requestedFloors);
        sortedFloors.sort(goingUp ? Comparator.naturalOrder() : Comparator.reverseOrder());

        for (int floor : sortedFloors) {
            if (goingUp && floor > currentFloor || !goingUp && floor < currentFloor) {
                while (currentFloor != floor) {
                    currentFloor += goingUp ? 1 : -1;
                    logStatus();
                    sleep();
                }
                requestedFloors.remove(floor);
                System.out.println("[STOP] Stopped at floor " + currentFloor);
                sleep();
            }
        }

        
        if (!hasRequestsInDirection()) {
            goingUp = !goingUp;
        }
    }

    
    private boolean hasRequestsInDirection() {
        for (int floor : requestedFloors) {
            if (goingUp && floor > currentFloor || !goingUp && floor < currentFloor) {
                return true;
            }
        }
        return false;
    }

    
    private void sleep() {
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            System.out.println("Elevator interrupted.");
        }
    }

   
    private void logStatus() {
        System.out.println("[MOVING] Elevator at floor: " + currentFloor + " | Direction: " + (goingUp ? "Up" : "Down"));
    }

    
    private void waitForUserInput() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter floor number to request (or type -1 to quit): ");
        int floor = scanner.nextInt();
        if (floor == -1) {
            System.out.println("Exiting...");
            System.exit(0);
        }
        requestFloor(floor);
    }
}


class ServiceElevator extends Elevator {
   
}

public class ElevatorSystem {
    public static void main(String[] args) {
        Elevator elevator = new Elevator();
        elevator.start();
    }
}
