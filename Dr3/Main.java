package Dr3;

public class Main {
    public static void main(String[] args) {

        Order order = new Order();
        order.addItem("Phone", 2, 500);
        order.addItem("Case", 1, 50);

        DiscountCalculator calculator = new DiscountCalculator();
        IPayment payment = new CreditCardPayment();
        INotification notification = new EmailNotification();

        OrderService service = new OrderService(calculator, payment, notification);
        service.checkout(order);
    }
}
