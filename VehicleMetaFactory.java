package Design_Parking;

import java.util.EnumMap;
import java.util.Map;

public class VehicleMetaFactory {
    private final Map<VehicleType, VehicleMeta> cache = new EnumMap<>(VehicleType.class);

    public VehicleMetaFactory() {
        cache.put(VehicleType.BIKE, new VehicleMeta(VehicleType.BIKE, 1, 20));
        cache.put(VehicleType.CAR, new VehicleMeta(VehicleType.CAR, 2, 50));
        cache.put(VehicleType.TRUCK, new VehicleMeta(VehicleType.TRUCK, 4, 90));
    }

    public VehicleMeta getMeta(VehicleType type) {
        VehicleMeta meta = cache.get(type);
        if (meta == null) {
            throw new IllegalArgumentException("Unknown vehicle type: " + type);
        }
        return meta;
    }
}
