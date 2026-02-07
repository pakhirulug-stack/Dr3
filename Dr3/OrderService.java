package Dr3;

public class OrderService {

    private final DiscountCalculator calculator;
    private final IPayment payment;
    private final INotification notification;

    public OrderService(DiscountCalculator calculator, IPayment payment, INotification notification) {
        this.calculator = calculator;
        this.payment = payment;
        this.notification = notification;
    }

    public void checkout(Order order) {
        double total = calculator.calculateTotal(order);
        payment.pay(total);
        notification.send("Dr3.Order confirmed. Total = " + total);
    }
}
