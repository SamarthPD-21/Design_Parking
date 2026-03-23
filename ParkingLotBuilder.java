package Design_Parking;

import java.util.ArrayList;
import java.util.List;

public class ParkingLotBuilder {
    private String name = "Default Parking";
    private SpotAllocationStrategy allocationStrategy = new NearestSpotAllocationStrategy();
    private ParkingFeeStrategy feeStrategy;
    private final List<ParkingFloor> floors = new ArrayList<>();

    public ParkingLotBuilder withName(String name) {
        this.name = name;
        return this;
    }

    public ParkingLotBuilder withAllocationStrategy(SpotAllocationStrategy allocationStrategy) {
        this.allocationStrategy = allocationStrategy;
        return this;
    }

    public ParkingLotBuilder withFeeStrategy(ParkingFeeStrategy feeStrategy) {
        this.feeStrategy = feeStrategy;
        return this;
    }

    public ParkingLotBuilder addFloor(int floorNumber, int bikeSpots, int carSpots, int truckSpots) {
        List<ParkingSpot> spots = new ArrayList<>();

        ParkingSpot bikeTemplate = new ParkingSpot("BIKE-TEMPLATE", VehicleType.BIKE);
        ParkingSpot carTemplate = new ParkingSpot("CAR-TEMPLATE", VehicleType.CAR);
        ParkingSpot truckTemplate = new ParkingSpot("TRUCK-TEMPLATE", VehicleType.TRUCK);

        for (int i = 1; i <= bikeSpots; i++) {
            spots.add(bikeTemplate.cloneWithId("F" + floorNumber + "-B" + i));
        }
        for (int i = 1; i <= carSpots; i++) {
            spots.add(carTemplate.cloneWithId("F" + floorNumber + "-C" + i));
        }
        for (int i = 1; i <= truckSpots; i++) {
            spots.add(truckTemplate.cloneWithId("F" + floorNumber + "-T" + i));
        }

        floors.add(new ParkingFloor(floorNumber, spots));
        return this;
    }

    public ParkingLot build() {
        if (feeStrategy == null) {
            throw new IllegalStateException("Fee strategy must be configured before build().");
        }
        if (floors.isEmpty()) {
            throw new IllegalStateException("At least one floor is required.");
        }
        return new ParkingLot(name, floors, allocationStrategy, feeStrategy);
    }
}
