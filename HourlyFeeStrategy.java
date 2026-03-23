package Design_Parking;

import java.time.Duration;
import java.time.LocalDateTime;

public class HourlyFeeStrategy implements ParkingFeeStrategy {
    private final VehicleMetaFactory metaFactory;

    public HourlyFeeStrategy(VehicleMetaFactory metaFactory) {
        this.metaFactory = metaFactory;
    }

    @Override
    public double calculateFee(ParkingTicket ticket, LocalDateTime exitTime) {
        long minutes = Duration.between(ticket.getEntryTime(), exitTime).toMinutes();
        long billableHours = Math.max(1, (minutes + 59) / 60);
        double rate = metaFactory.getMeta(ticket.getVehicle().getType()).getHourlyRate();
        return billableHours * rate;
    }
}
