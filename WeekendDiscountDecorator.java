package Design_Parking;

import java.time.DayOfWeek;
import java.time.LocalDateTime;

public class WeekendDiscountDecorator extends FeeStrategyDecorator {

    public WeekendDiscountDecorator(ParkingFeeStrategy delegate) {
        super(delegate);
    }

    @Override
    public double calculateFee(ParkingTicket ticket, LocalDateTime exitTime) {
        double base = super.calculateFee(ticket, exitTime);
        DayOfWeek day = exitTime.getDayOfWeek();
        boolean weekend = day == DayOfWeek.SATURDAY || day == DayOfWeek.SUNDAY;
        return weekend ? base * 0.9 : base;
    }
}
