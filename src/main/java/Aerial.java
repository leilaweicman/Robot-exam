import java.util.Date;

public class Aerial extends Robot implements ResistanceEvaluable{

    private final int maximumAltitude;
    private final int flightRange;

    protected Aerial(String name, String manufacturer, int manufactureYear, Date registrationDate, int maximumAltitude, int flighRange) {
        super(name, manufacturer, manufactureYear, registrationDate);

        //TODO: validation
        this.maximumAltitude = maximumAltitude;
        this.flightRange = flighRange;
    }

    public int getFlightRange() {
        return flightRange;
    }

    public int getMaximumAltitude() {
        return maximumAltitude;
    }

    @Override
    public String getTechnicalDescription() {
        return getName() + " flies up to " + getMaximumAltitude() + " m for "
                + getFlightRange() + " minutes. Manufactured in " + getManufactureYear()
                + " by " + getManufacturer();
    }

    @Override
    public String getResistanceReport() {
        String suitable = " minuts. Suitable for competition";
        if (getFlightRange() < 60 ) {
            suitable = " minuts. Not suitable for competition";
        }

        return getName() + ": autonomy of " + getFlightRange() + suitable;
    }
}
