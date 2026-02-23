import java.util.Objects;
import java.util.UUID;


public class Product {
    private final UUID id;
    private ProductDetails details;
    private Money price;
    private Stock stock;

    public Product(UUID id, ProductDetails details, Money price, Stock stock) {
        if (id == null) {
            throw new IllegalArgumentException("ID товару не може бути null");
        }
        if (details == null) {
            throw new IllegalArgumentException("Деталі товару не можуть бути null");
        }
        if (price == null) {
            throw new IllegalArgumentException("Ціна не може бути null");
        }
        if (stock == null) {
            throw new IllegalArgumentException("Залишки не можуть бути null");
        }

        this.id = id;
        this.details = details;
        this.price = price;
        this.stock = stock;
    }


    public boolean isAvailableForOrder(int requestedQuantity) {
        return stock.isSufficient(requestedQuantity);
    }


    public void reserveStock(int quantity) {
        if (!isAvailableForOrder(quantity)) {
            throw new IllegalStateException(
                    String.format("Недостатньо товару '%s'. Доступно: %d, запитано: %d",
                            details.getName(), stock.getQuantity(), quantity));
        }
        this.stock = stock.decrease(quantity);
    }


    public void replenishStock(int quantity) {
        this.stock = stock.increase(quantity);
    }


    public void updatePrice(Money newPrice) {
        if (newPrice == null) {
            throw new IllegalArgumentException("Нова ціна не може бути null");
        }

        this.price = newPrice;
    }


    public void updateDetails(ProductDetails newDetails) {
        if (newDetails == null) {
            throw new IllegalArgumentException("Нові деталі не можуть бути null");
        }
        this.details = newDetails;
    }

    public UUID getId() {
        return id;
    }

    public ProductDetails getDetails() {
        return details;
    }

    public Money getPrice() {
        return price;
    }

    public Stock getStock() {
        return stock;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Product product = (Product) o;
        return Objects.equals(id, product.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return String.format("Product[id=%s, name=%s, price=%s, stock=%d]",
                id, details.getName(), price, stock.getQuantity());
    }
}