import java.util.ArrayList;
import java.util.List;

public class RobotSystem {
    private final List<Robot> robots = new ArrayList<>();

    public void addRobot(Robot robot) {
        if (robot == null) {
            throw new IllegalArgumentException("Robot cannot be null");
        }
        robots.add(robot);
    }

    public List<Robot> getAllRobots() {
        return new ArrayList<>(robots);
    }

    public List<Robot> filterTerrestrialRobotsWithSpeedGreaterThan(int speed) {
        return robots.stream()
                .filter(robot -> robot instanceof Terrestrial terrestrial
                        && terrestrial.getMaximumSpeed() > speed)
                .toList();
    }

    public List<Robot> filterRobotsByManufacturer(String manufacturer) {
        return robots.stream()
                .filter(robot -> robot.getManufacturer().equalsIgnoreCase(manufacturer))
                .toList();
    }
}
