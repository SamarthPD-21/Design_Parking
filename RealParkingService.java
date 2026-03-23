package Design_Parking;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

public class RealParkingService implements ParkingService {
    private final ParkingLot lot;
    private final PaymentGateway paymentGateway;
    private final Map<String, ParkingTicket> activeTickets = new HashMap<>();

    public RealParkingService(ParkingLot lot, PaymentGateway paymentGateway) {
        this.lot = lot;
        this.paymentGateway = paymentGateway;
    }

    @Override
    public ParkingTicket parkVehicle(Vehicle vehicle) {
        Vehicle clonedVehicle = vehicle.cloneVehicle();
        SpotSelection selection = lot.getAllocationStrategy().findSpot(lot, clonedVehicle);

        if (selection == null) {
            throw new IllegalStateException("No available spot for vehicle type: " + clonedVehicle.getType());
        }

        selection.spot().park(clonedVehicle);

        String ticketId = TicketIdGenerator.getInstance().nextId();
        ParkingTicket ticket = new ParkingTicket(
            ticketId,
            clonedVehicle,
            selection.floor(),
            selection.spot(),
            LocalDateTime.now()
        );

        activeTickets.put(ticketId, ticket);
        return ticket;
    }

    @Override
    public ParkingTicket unparkVehicle(String ticketId) {
        ParkingTicket ticket = activeTickets.remove(ticketId);
        if (ticket == null) {
            throw new IllegalArgumentException("Invalid ticket id: " + ticketId);
        }

        ticket.getSpot().unpark();

        LocalDateTime exitTime = LocalDateTime.now();
        ticket.markExit(exitTime);

        double fee = lot.getFeeStrategy().calculateFee(ticket, exitTime);
        ticket.setFee(fee);

        boolean paid = paymentGateway.pay(fee);
        if (!paid) {
            throw new IllegalStateException("Payment failed for ticket " + ticketId);
        }

        return ticket;
    }
}
