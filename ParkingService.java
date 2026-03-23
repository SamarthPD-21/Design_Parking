package Design_Parking;

public interface ParkingService {
    ParkingTicket parkVehicle(Vehicle vehicle);

    ParkingTicket unparkVehicle(String ticketId);
}
