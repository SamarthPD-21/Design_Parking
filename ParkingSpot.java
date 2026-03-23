package Design_Parking;

public class ParkingSpot {
    private final String spotId;
    private final VehicleType supportedType;
    private Vehicle parkedVehicle;

    public ParkingSpot(String spotId, VehicleType supportedType) {
        this.spotId = spotId;
        this.supportedType = supportedType;
    }

    public ParkingSpot cloneWithId(String newId) {
        return new ParkingSpot(newId, this.supportedType);
    }

    public String getSpotId() {
        return spotId;
    }

    public VehicleType getSupportedType() {
        return supportedType;
    }

    public boolean isOccupied() {
        return parkedVehicle != null;
    }

    public boolean canPark(Vehicle vehicle) {
        return !isOccupied() && vehicle.getType() == supportedType;
    }

    public void park(Vehicle vehicle) {
        if (!canPark(vehicle)) {
            throw new IllegalStateException("Spot " + spotId + " cannot park " + vehicle.getType());
        }
        this.parkedVehicle = vehicle;
    }

    public Vehicle unpark() {
        Vehicle removed = parkedVehicle;
        parkedVehicle = null;
        return removed;
    }
}
