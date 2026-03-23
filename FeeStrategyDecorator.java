package Design_Parking;

import java.time.LocalDateTime;

public abstract class FeeStrategyDecorator implements ParkingFeeStrategy {
    protected final ParkingFeeStrategy delegate;

    protected FeeStrategyDecorator(ParkingFeeStrategy delegate) {
        this.delegate = delegate;
    }

    @Override
    public double calculateFee(ParkingTicket ticket, LocalDateTime exitTime) {
        return delegate.calculateFee(ticket, exitTime);
    }
}
