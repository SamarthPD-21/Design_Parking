package Design_Parking;

public class LegacyBankAdapter implements PaymentGateway {
    private final LegacyBankApi legacyBankApi;

    public LegacyBankAdapter(LegacyBankApi legacyBankApi) {
        this.legacyBankApi = legacyBankApi;
    }

    @Override
    public boolean pay(double amount) {
        long paise = Math.round(amount * 100);
        return legacyBankApi.makePaymentInPaise(paise);
    }
}
