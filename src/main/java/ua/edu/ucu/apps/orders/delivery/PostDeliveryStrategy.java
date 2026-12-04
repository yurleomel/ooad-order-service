package ua.edu.ucu.apps.orders.delivery;

import java.util.List;
import ua.edu.ucu.apps.orders.order.Item;

/** Delivery by Ukrposhta. */
public class PostDeliveryStrategy implements Delivery {
    @Override
    public String deliver(List<Item> items) {
        return "Ukrposhta shipment, items: " + items.size();
    }
}
