package ua.edu.ucu.apps.orders.order;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;
import ua.edu.ucu.apps.orders.delivery.Delivery;
import ua.edu.ucu.apps.orders.payment.Payment;

/** Combines payment and delivery strategies and notifies observers of status changes. */
public class Order {
    private static final AtomicLong NEXT_ID = new AtomicLong(1);

    private final long id = NEXT_ID.getAndIncrement();
    private final List<Item> items = new ArrayList<>();
    private final Set<OrderObserver> observers = new LinkedHashSet<>();
    private Payment payment;
    private Delivery delivery;
    private OrderStatus status = OrderStatus.NEW;
    private String trackingNote;

    public long getId() {
        return id;
    }

    public void addItem(Item item) {
        items.add(item);
    }

    public void removeItem(Item item) {
        items.remove(item);
    }

    public List<Item> getItems() {
        return List.copyOf(items);
    }

    public void setPaymentStrategy(Payment payment) {
        this.payment = payment;
    }

    public void setDeliveryStrategy(Delivery delivery) {
        this.delivery = delivery;
    }

    public double calculateTotalPrice() {
        double total = 0;
        for (Item item : items) {
            total += item.price();
        }
        return total;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public String getTrackingNote() {
        return trackingNote;
    }

    public void subscribe(OrderObserver observer) {
        observers.add(observer);
    }

    public void unsubscribe(OrderObserver observer) {
        observers.remove(observer);
    }

    /** Pays, then delivers, notifying observers of each status. Returns false if the payment is declined. */
    public synchronized boolean processOrder() {
        if (status == OrderStatus.SHIPPED) {
            return true;
        }
        if (payment == null || delivery == null || items.isEmpty()) {
            throw new IllegalStateException("Items, a payment strategy and a delivery strategy are required");
        }
        if (status != OrderStatus.PAID) {
            if (!payment.pay(calculateTotalPrice())) {
                updateStatus(OrderStatus.PAYMENT_FAILED);
                return false;
            }
            updateStatus(OrderStatus.PAID);
        }

        trackingNote = delivery.deliver(getItems());
        updateStatus(OrderStatus.SHIPPED);
        return true;
    }

    private void updateStatus(OrderStatus newStatus) {
        if (status == newStatus) {
            return;
        }
        status = newStatus;
        for (OrderObserver observer : List.copyOf(observers)) {
            observer.update(this, newStatus);
        }
    }
}
