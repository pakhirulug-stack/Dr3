package Dr3;

public class DiscountCalculator {

    public double calculateTotal(Order order) {
        double total = 0;

        for (OrderItem item : order.getItems()) {
            total += item.getPrice() * item.getQty();
        }

        return total * 0.9;
    }
}
