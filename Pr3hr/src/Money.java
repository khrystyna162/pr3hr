import java.util.Objects;


public final class Money {
    private final String currency;
    private final double amount;

    public Money(String currency, double amount) {
        if (currency == null || currency.trim().isEmpty()) {
            throw new IllegalArgumentException("Валюта не може бути порожньою");
        }
        if (amount < 0) {
            throw new IllegalArgumentException("Сума не може бути від'ємною");
        }
        this.currency = currency.toUpperCase();
        this.amount = amount;
    }


    public Money add(Money other) {
        if (!this.currency.equals(other.currency)) {
            throw new IllegalArgumentException("Неможливо додати гроші в різних валютах: " +
                    this.currency + " та " + other.currency);
        }
        return new Money(this.currency, this.amount + other.amount);
    }


    public Money subtract(Money other) {
        if (!this.currency.equals(other.currency)) {
            throw new IllegalArgumentException("Неможливо відняти гроші в різних валютах");
        }
        if (this.amount < other.amount) {
            throw new IllegalArgumentException("Недостатньо коштів");
        }
        return new Money(this.currency, this.amount - other.amount);
    }


    public Money multiply(int quantity) {
        if (quantity < 0) {
            throw new IllegalArgumentException("Кількість не може бути від'ємною");
        }
        return new Money(this.currency, this.amount * quantity);
    }


    public boolean isGreaterOrEqual(Money other) {
        if (!this.currency.equals(other.currency)) {
            throw new IllegalArgumentException("Неможливо порівняти різні валюти");
        }
        return this.amount >= other.amount;
    }

    public String getCurrency() {
        return currency;
    }

    public double getAmount() {
        return amount;
    }


    public String format() {
        String symbol = switch (currency) {
            case "USD" -> "$";
            case "EUR" -> "€";
            case "UAH" -> "₴";
            case "GBP" -> "£";
            default -> currency + " ";
        };
        return symbol + String.format("%.2f", amount);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Money money = (Money) o;
        return Double.compare(money.amount, amount) == 0 &&
                Objects.equals(currency, money.currency);
    }

    @Override
    public int hashCode() {
        return Objects.hash(currency, amount);
    }

    @Override
    public String toString() {
        return format();
    }
}