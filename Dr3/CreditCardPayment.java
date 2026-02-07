package Dr3;

public class CreditCardPayment implements IPayment {
    @Override
    public void pay(double amount) {
        System.out.println("Paid by Credit Card: " + amount);
    }
}
