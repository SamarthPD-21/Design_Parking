package Design_Parking;

public class ParkingServiceProxy implements ParkingService {
    private final ParkingService target;
    private final Attendant attendant;

    public ParkingServiceProxy(ParkingService target, Attendant attendant) {
        this.target = target;
        this.attendant = attendant;
    }

    @Override
    public ParkingTicket parkVehicle(Vehicle vehicle) {
        authorize();
        System.out.println("[Proxy] " + attendant.getName() + " parking " + vehicle.getLicensePlate());
        return target.parkVehicle(vehicle);
    }

    @Override
    public ParkingTicket unparkVehicle(String ticketId) {
        authorize();
        System.out.println("[Proxy] " + attendant.getName() + " unparking ticket " + ticketId);
        return target.unparkVehicle(ticketId);
    }

    private void authorize() {
        if (!attendant.isAuthorized()) {
            throw new SecurityException("Attendant is not authorized.");
        }
    }
}
