import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.UUID;


public class Order {
    private final UUID id;
    private final UUID customerId;
    private final List<OrderItemDetails> items;
    private Money totalPrice;
    private OrderStatus status;
    private Address shippingAddress;

    public Order(UUID id, UUID customerId, Address shippingAddress) {
        if (id == null) {
            throw new IllegalArgumentException("ID замовлення не може бути null");
        }
        if (customerId == null) {
            throw new IllegalArgumentException("ID клієнта не може бути null");
        }
        if (shippingAddress == null) {
            throw new IllegalArgumentException("Адреса доставки не може бути null");
        }

        this.id = id;
        this.customerId = customerId;
        this.shippingAddress = shippingAddress;
        this.items = new ArrayList<>();
        this.status = OrderStatus.NEW;
        this.totalPrice = new Money("UAH", 0);
    }


    public void addItem(OrderItemDetails item) {
        if (!status.allowsModification()) {
            throw new IllegalStateException(
                    "Неможливо змінити замовлення зі статусом: " + status);
        }

        if (item == null) {
            throw new IllegalArgumentException("Товар не може бути null");
        }


        boolean found = false;
        for (int i = 0; i < items.size(); i++) {
            OrderItemDetails existing = items.get(i);
            if (existing.getProductId().equals(item.getProductId())) {// Збільшуємо кількість
                items.set(i, existing.increaseQuantity(item.getQuantity()));
                found = true;
                break;
            }
        }

        if (!found) {
            items.add(item);
        }

        recalculateTotal();
    }


    public void removeItem(UUID productId) {
        if (!status.allowsModification()) {
            throw new IllegalStateException(
                    "Неможливо змінити замовлення зі статусом: " + status);
        }

        items.removeIf(item -> item.getProductId().equals(productId));
        recalculateTotal();
    }


    public void updateItemQuantity(UUID productId, int newQuantity) {
        if (!status.allowsModification()) {
            throw new IllegalStateException(
                    "Неможливо змінити замовлення зі статусом: " + status);
        }

        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).getProductId().equals(productId)) {
                items.set(i, items.get(i).withQuantity(newQuantity));
                recalculateTotal();
                return;
            }
        }

        throw new IllegalArgumentException("Товар не знайдено в замовленні");
    }


    public void changeStatus(OrderStatus newStatus) {
        if (newStatus == null) {
            throw new IllegalArgumentException("Новий статус не може бути null");
        }

        if (!status.canTransitionTo(newStatus)) {
            throw new IllegalStateException(
                    String.format("Неможливий перехід від %s до %s", status, newStatus));
        }

        this.status = newStatus;
    }


    public void changeShippingAddress(Address newAddress) {
        if (!status.allowsModification()) {
            throw new IllegalStateException(
                    "Неможливо змінити адресу для замовлення зі статусом: " + status);
        }

        if (newAddress == null) {
            throw new IllegalArgumentException("Нова адреса не може бути null");
        }

        this.shippingAddress = newAddress;
    }


    private void recalculateTotal() {
        if (items.isEmpty()) {
            this.totalPrice = new Money("UAH", 0);
            return;
        }

        Money total = items.get(0).calculateTotal();
        for (int i = 1; i < items.size(); i++) {
            total = total.add(items.get(i).calculateTotal());
        }
        this.totalPrice = total;
    }


    public void confirm() {
        if (items.isEmpty()) {
            throw new IllegalStateException("Неможливо підтвердити порожнє замовлення");
        }
        changeStatus(OrderStatus.CONFIRMED);
    }

    public void ship() {
        changeStatus(OrderStatus.SHIPPED);
    }


    public void deliver() {
        changeStatus(OrderStatus.DELIVERED);
    }


    public void cancel() {
        changeStatus(OrderStatus.CANCELLED);
    }

    public UUID getId() {
        return id;
    }

    public UUID getCustomerId() {
        return customerId;
    }

    public List<OrderItemDetails> getItems() {
        return Collections.unmodifiableList(items);
    }

    public Money getTotalPrice() {
        return totalPrice;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public Address getShippingAddress() {
        return shippingAddress;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Order order = (Order) o;
        return Objects.equals(id, order.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return String.format("Order[id=%s, status=%s, items=%d, total=%s]",
                id, status, items.size(), totalPrice);
    }
}