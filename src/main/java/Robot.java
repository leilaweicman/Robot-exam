import java.util.Date;

public abstract class Robot {
    private final String name;
    private final String manufacturer;
    private final int manufactureYear;
    private final Date registrationDate;

    protected Robot(String name, String manufacturer, int manufactureYear, Date registrationDate) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Robot name cannot be null or empty");
        }
        if (manufacturer == null || manufacturer.isEmpty()) {
            throw new IllegalArgumentException("Manufacturer cannot be null or empty");
        }
        if (manufactureYear <= 0) {
            throw new IllegalArgumentException("Manufacture year must be positive");
        }
        if (registrationDate == null) {
            throw new IllegalArgumentException("Registration date cannot be null");
        }
        this.name = name;
        this.manufacturer = manufacturer;
        this.manufactureYear = manufactureYear;
        this.registrationDate = registrationDate;
    }

    public String getName() {
        return name;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public int getManufactureYear() {
        return manufactureYear;
    }

    public Date getRegistrationDate() {
        return registrationDate;
    }

    public abstract String getTechnicalDescription();
}
