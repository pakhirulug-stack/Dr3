package Dr3;

import java.util.ArrayList;
import java.util.List;

public class Order {
    private final List<OrderItem> items = new ArrayList<>();

    public void addItem(String name, int qty, double price) {
        items.add(new OrderItem(name, qty, price));
    }

    public List<OrderItem> getItems() {
        return items;
    }
}
