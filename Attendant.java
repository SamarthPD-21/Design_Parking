package Design_Parking;

public class Attendant {
    private final String name;
    private final boolean authorized;

    public Attendant(String name, boolean authorized) {
        this.name = name;
        this.authorized = authorized;
    }

    public String getName() {
        return name;
    }

    public boolean isAuthorized() {
        return authorized;
    }
}
