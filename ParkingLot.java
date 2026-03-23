package Design_Parking;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ParkingLot {
    private final String name;
    private final List<ParkingFloor> floors;
    private final SpotAllocationStrategy allocationStrategy;
    private final ParkingFeeStrategy feeStrategy;

    public ParkingLot(
        String name,
        List<ParkingFloor> floors,
        SpotAllocationStrategy allocationStrategy,
        ParkingFeeStrategy feeStrategy
    ) {
        this.name = name;
        this.floors = new ArrayList<>(floors);
        this.allocationStrategy = allocationStrategy;
        this.feeStrategy = feeStrategy;
    }

    public String getName() {
        return name;
    }

    public List<ParkingFloor> getFloors() {
        return Collections.unmodifiableList(floors);
    }

    public SpotAllocationStrategy getAllocationStrategy() {
        return allocationStrategy;
    }

    public ParkingFeeStrategy getFeeStrategy() {
        return feeStrategy;
    }
}
