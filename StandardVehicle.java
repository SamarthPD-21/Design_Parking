package Design_Parking;

public class StandardVehicle implements Vehicle {
    private final String licensePlate;
    private final VehicleType type;

    public StandardVehicle(String licensePlate, VehicleType type) {
        this.licensePlate = licensePlate;
        this.type = type;
    }

    private StandardVehicle(StandardVehicle other) {
        this.licensePlate = other.licensePlate;
        this.type = other.type;
    }

    @Override
    public String getLicensePlate() {
        return licensePlate;
    }

    @Override
    public VehicleType getType() {
        return type;
    }

    @Override
    public Vehicle cloneVehicle() {
        return new StandardVehicle(this);
    }
}
