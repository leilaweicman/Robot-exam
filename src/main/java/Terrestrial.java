import java.util.Date;

public class Terrestrial extends Robot implements ResistanceEvaluable{
    private final int maximumSpeed;
    private final TractionType tractionType;

    protected Terrestrial(String name, String manufacturer, int manufactureYear, Date registrationDate, int maximumSpeed, TractionType tractionType) {
        super(name, manufacturer, manufactureYear, registrationDate);
        //TODO: validation
        this.maximumSpeed = maximumSpeed;
        this.tractionType = tractionType;
    }

    public int getMaximumSpeed() {
        return maximumSpeed;
    }

    public TractionType getTractionType() {
        return tractionType;
    }

    @Override
    public String getTechnicalDescription() {
        return getName() + ", manufactured by " + getManufacturer() + " in, "
                + getManufactureYear() + " use traction type " + tractionType
                + " and reaches up to " + getMaximumSpeed() + " km/h.";
    }

    @Override
    public String getResistanceReport() {
        String suitable = " confirmed. Suitable for competition";
        if (!getTractionType().equals(TractionType.TRACKS)) {
            suitable = " not confirmed. Not suitable for competition";
        }

        return getName() + ": traction " + getTractionType() + suitable;
    }
}
