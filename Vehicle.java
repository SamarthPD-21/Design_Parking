package Design_Parking;

public interface Vehicle {
    String getLicensePlate();

    VehicleType getType();

    Vehicle cloneVehicle();
}
