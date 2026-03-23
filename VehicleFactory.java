package Design_Parking;

public class VehicleFactory {

    public Vehicle createVehicle(VehicleType type, String licensePlate) {
        if (type == null || licensePlate == null || licensePlate.isBlank()) {
            throw new IllegalArgumentException("Vehicle type and plate are required.");
        }
        return new StandardVehicle(licensePlate.trim(), type);
    }
}
