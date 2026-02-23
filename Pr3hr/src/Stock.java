import java.util.Objects;


public final class Stock {
    private final int quantity;

    public Stock(int quantity) {
        if (quantity < 0) {
            throw new IllegalArgumentException("Кількість на складі не може бути від'ємною");
        }
        this.quantity = quantity;
    }


    public boolean isAvailable() {
        return quantity > 0;
    }


    public boolean isSufficient(int requestedQuantity) {
        return quantity >= requestedQuantity;
    }


    public Stock decrease(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Кількість для зменшення повинна бути додатньою");
        }
        if (amount > quantity) {
            throw new IllegalArgumentException(
                    String.format("Недостатньо товару на складі. Доступно: %d, запитано: %d",
                            quantity, amount));
        }
        return new Stock(quantity - amount);
    }


    public Stock increase(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Кількість для збільшення повинна бути додатньою");
        }
        return new Stock(quantity + amount);
    }

    public int getQuantity() {
        return quantity;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Stock stock = (Stock) o;
        return quantity == stock.quantity;
    }

    @Override
    public int hashCode() {
        return Objects.hash(quantity);
    }

    @Override
    public String toString() {
        return String.format("Stock[quantity=%d, available=%s]", quantity, isAvailable());
    }
}