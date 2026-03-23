package Design_Parking;

public interface SpotAllocationStrategy {
    SpotSelection findSpot(ParkingLot lot, Vehicle vehicle);
}
