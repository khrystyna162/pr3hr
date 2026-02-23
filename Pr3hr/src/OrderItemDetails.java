import java.util.Objects;
import java.util.UUID;


public final class OrderItemDetails {
    private final UUID productId;
    private final int quantity;
    private final Money price;

    public OrderItemDetails(UUID productId, int quantity, Money price) {
        if (productId == null) {
            throw new IllegalArgumentException("ID товару не може бути null");
        }
        if (quantity < 1) {
            throw new IllegalArgumentException("Кількість повинна бути не менше 1");
        }
        if (price == null) {
            throw new IllegalArgumentException("Ціна не може бути null");
        }

        this.productId = productId;
        this.quantity = quantity;
        this.price = price;
    }


    public Money calculateTotal() {
        return price.multiply(quantity);
    }


    public OrderItemDetails withQuantity(int newQuantity) {
        return new OrderItemDetails(productId, newQuantity, price);
    }


    public OrderItemDetails increaseQuantity(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Кількість для збільшення повинна бути додатньою");
        }
        return new OrderItemDetails(productId, quantity + amount, price);
    }

    public UUID getProductId() {
        return productId;
    }

    public int getQuantity() {
        return quantity;
    }

    public Money getPrice() {
        return price;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        OrderItemDetails that = (OrderItemDetails) o;
        return quantity == that.quantity &&
                Objects.equals(productId, that.productId) &&
                Objects.equals(price, that.price);
    }

    @Override
    public int hashCode() {
        return Objects.hash(productId, quantity, price);
    }

    @Override
    public String toString() {
        return String.format("OrderItem[productId=%s, quantity=%d, price=%s, total=%s]",
                productId, quantity, price, calculateTotal());
    }
}