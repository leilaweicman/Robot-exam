import java.util.Date;

public class Main {
    public static void main(String[] args) {

        RobotSystem robotSystem = new RobotSystem();

        Terrestrial terrestrial = new Terrestrial("TankBot", "RoboCorp", 2022, new Date(), 40, TractionType.TRACKS);
        Aquatic aquatic = new Aquatic("AquaRunner", "AquaTech", 2021, new Date(), 500, PropulsionSystem.PROPELLER);
        Aerial aerial = new Aerial("SkyDancer", "AeroDynamics", 2023, new Date(), 3000, 90);

        robotSystem.addRobot(terrestrial);
        robotSystem.addRobot(aerial);
        robotSystem.addRobot(aquatic);

        System.out.println(robotSystem.filterRobotsByManufacturer("AquaTech").stream()
                .map(Robot::getName)
                .toList());

        System.out.println(robotSystem.filterTerrestrialRobotsWithSpeedGreaterThan(30).stream()
                .map(Robot::getName)
                .toList());

        //TODO: print all robots with description
    }
}
