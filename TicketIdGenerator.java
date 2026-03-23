package Design_Parking;

import java.util.concurrent.atomic.AtomicInteger;

public class TicketIdGenerator {
    private static final TicketIdGenerator INSTANCE = new TicketIdGenerator();
    private final AtomicInteger counter = new AtomicInteger(1000);

    private TicketIdGenerator() {
    }

    public static TicketIdGenerator getInstance() {
        return INSTANCE;
    }

    public String nextId() {
        return "TKT-" + counter.incrementAndGet();
    }
}
