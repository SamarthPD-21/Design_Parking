package Design_Parking;

public class Main {

    public static void main(String[] args) {
        VehicleMetaFactory metaFactory = new VehicleMetaFactory();

        ParkingFeeStrategy feeStrategy =
            new WeekendDiscountDecorator(new HourlyFeeStrategy(metaFactory));

        ParkingLot lot = new ParkingLotBuilder()
            .withName("City Center Parking")
            .withAllocationStrategy(new NearestSpotAllocationStrategy())
            .withFeeStrategy(feeStrategy)
            .addFloor(1, 2, 3, 1)
            .addFloor(2, 2, 2, 1)
            .build();

        PaymentGateway gateway = new LegacyBankAdapter(new LegacyBankApi());
        ParkingService realService = new RealParkingService(lot, gateway);
        ParkingService service = new ParkingServiceProxy(realService, new Attendant("Ravi", true));

        VehicleFactory vehicleFactory = new VehicleFactory();
        Vehicle car = vehicleFactory.createVehicle(VehicleType.CAR, "KA-01-AB-1234");
        Vehicle bike = vehicleFactory.createVehicle(VehicleType.BIKE, "KA-02-CD-0099");

        ParkingTicket carTicket = service.parkVehicle(car);
        ParkingTicket bikeTicket = service.parkVehicle(bike);

        System.out.println(
            "Parked " + carTicket.getVehicle().getLicensePlate() +
            " at " + carTicket.getSpot().getSpotId() +
            " (Ticket: " + carTicket.getTicketId() + ")"
        );

        System.out.println(
            "Parked " + bikeTicket.getVehicle().getLicensePlate() +
            " at " + bikeTicket.getSpot().getSpotId() +
            " (Ticket: " + bikeTicket.getTicketId() + ")"
        );

        ParkingTicket closedCarTicket = service.unparkVehicle(carTicket.getTicketId());
        System.out.println(
            "Unparked " + closedCarTicket.getVehicle().getLicensePlate() +
            " | Fee Paid: " + closedCarTicket.getFee()
        );

        ParkingTicket closedBikeTicket = service.unparkVehicle(bikeTicket.getTicketId());
        System.out.println(
            "Unparked " + closedBikeTicket.getVehicle().getLicensePlate() +
            " | Fee Paid: " + closedBikeTicket.getFee()
        );

        System.out.println("Parking flow completed.");
    }
}
