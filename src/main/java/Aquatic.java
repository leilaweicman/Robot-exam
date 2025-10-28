import java.util.Date;

public class Aquatic extends Robot {
    private final int maximumDepth;
    private final PropulsionSystem propulsionSystem;

    protected Aquatic(String name, String manufacturer, int manufactureYear, Date registrationDate, int maximumDepth, PropulsionSystem propulsionSystem) {
        super(name, manufacturer, manufactureYear, registrationDate);
        //TODO: validation
        this.maximumDepth = maximumDepth;
        this.propulsionSystem = propulsionSystem;
    }

    public int getMaximumDepth() {
        return maximumDepth;
    }

    public PropulsionSystem getPropulsionSystem() {
        return propulsionSystem;
    }

    @Override
    public String getTechnicalDescription() {
        return getName() + " reaches a depth of " + getMaximumDepth() + " m with type propulsion "
                + getPropulsionSystem() + ". Manufactured by " + getManufacturer() + " in, "
                + getManufactureYear();
    }
}
