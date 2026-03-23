package Design_Parking;

public class LegacyBankApi {

    public boolean makePaymentInPaise(long paise) {
        System.out.println("LegacyBankApi processed payment: " + paise + " paise");
        return paise > 0;
    }
}
