package Design_Parking;

import java.time.LocalDateTime;

public interface ParkingFeeStrategy {
    double calculateFee(ParkingTicket ticket, LocalDateTime exitTime);
}
