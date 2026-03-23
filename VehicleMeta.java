package Design_Parking;

public class VehicleMeta {
    private final VehicleType type;
    private final int sizeUnits;
    private final double hourlyRate;

    public VehicleMeta(VehicleType type, int sizeUnits, double hourlyRate) {
        this.type = type;
        this.sizeUnits = sizeUnits;
        this.hourlyRate = hourlyRate;
    }

    public VehicleType getType() {
        return type;
    }

    public int getSizeUnits() {
        return sizeUnits;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }
}
