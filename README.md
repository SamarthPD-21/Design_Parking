# Multilevel Parking Lot (LLD)

This is a practical, human-like implementation of a multilevel parking lot system.

The goal is to keep the design realistic and simple while applying design patterns **only where they naturally fit**.

## Features

- Create a multilevel parking lot with type-specific spots (`BIKE`, `CAR`, `TRUCK`)
- Park and unpark vehicles
- Generate parking tickets with timestamps
- Calculate fee using pluggable pricing rules
- Process payment through an adapter over a legacy API
- Guard core operations with a proxy (authorization + logging)

## Design Patterns Used (Only Where Useful)

1. **Builder**
- `ParkingLotBuilder` builds `ParkingLot` floor-by-floor with configurable spot counts.

2. **Factory**
- `VehicleFactory` creates vehicle instances based on `VehicleType`.

3. **Prototype**
- `ParkingSpot` supports `cloneWithId(...)`, used by builder to quickly create spot instances from templates.

4. **Strategy**
- `SpotAllocationStrategy` for choosing a parking spot.
- `ParkingFeeStrategy` for fee calculation.

5. **Adapter**
- `LegacyBankAdapter` adapts `LegacyBankApi` to the internal `PaymentGateway` interface.

6. **Proxy**
- `ParkingServiceProxy` wraps `RealParkingService` to add access control and operation logs.

7. **Decorator**
- `FeeStrategyDecorator` and `WeekendDiscountDecorator` decorate base fee strategy with extra pricing rule.

8. **Flyweight**
- `VehicleMetaFactory` caches reusable metadata (`sizeUnits`, `hourlyRate`) per vehicle type.

9. **Singleton**
- `TicketIdGenerator` ensures a single ID source for ticket generation.

## Run

From workspace root (the parent of `Design_Parking`):

```bash
javac Design_Parking/*.java
java Design_Parking.Main
```

## Notes

- Patterns are intentionally lightweight.
- No pattern is added if it does not improve clarity or extensibility.
