package Dr3;

public class PayPalPayment implements IPayment {
    @Override
    public void pay(double amount) {
        System.out.println("Paid by PayPal: " + amount);
    }
}

