package Design_Parking;

public class NearestSpotAllocationStrategy implements SpotAllocationStrategy {

    @Override
    public SpotSelection findSpot(ParkingLot lot, Vehicle vehicle) {
        for (ParkingFloor floor : lot.getFloors()) {
            for (ParkingSpot spot : floor.getSpots()) {
                if (spot.canPark(vehicle)) {
                    return new SpotSelection(floor, spot);
                }
            }
        }
        return null;
    }
}
