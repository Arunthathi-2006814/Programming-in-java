abstract class RobotModule {

    final int moduleID;

    RobotModule(int moduleID) {
        this.moduleID = moduleID;
    }

    
    abstract void initialize();

    
    abstract void executeOperation();

    
    void displayModuleID() {
        System.out.println("Module ID: " + moduleID);
    }
}


class Navigation extends RobotModule {

    Navigation(int id) {
        super(id);
    }

    void initialize() {
        System.out.println("Navigation module initialized.");
    }

    void executeOperation() {
        System.out.println("Robot is calculating the route and moving.");
    }
}


class ObjectDetection extends RobotModule {

    ObjectDetection(int id) {
        super(id);
    }

    void initialize() {
        System.out.println("Object Detection module initialized.");
    }

    void executeOperation() {
        System.out.println("Robot is detecting nearby objects.");
    }
}


class ObstacleAvoidance extends RobotModule {

    ObstacleAvoidance(int id) {
        super(id);
    }

    void initialize() {
        System.out.println("Obstacle Avoidance module initialized.");
    }

    void executeOperation() {
        System.out.println("Robot is detecting and avoiding obstacles.");
    }
}


public class Abstract10 {

    public static void main(String[] args) {

        Navigation nav = new Navigation(101);

        ObjectDetection obj = new ObjectDetection(102);

        ObstacleAvoidance obs = new ObstacleAvoidance(103);

        System.out.println("----- NAVIGATION MODULE -----");
        nav.displayModuleID();
        nav.initialize();
        nav.executeOperation();

        System.out.println("\n----- OBJECT DETECTION MODULE -----");
        obj.displayModuleID();
        obj.initialize();
        obj.executeOperation();

        System.out.println("\n----- OBSTACLE AVOIDANCE MODULE -----");
        obs.displayModuleID();
        obs.initialize();
        obs.executeOperation();
    }
}
