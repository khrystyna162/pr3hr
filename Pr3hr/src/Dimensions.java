import java.util.Objects;


public final class Dimensions {
    private final double length;  // см
    private final double width;   // см
    private final double height;  // см

    // Максимальні розміри для доставки (наприклад)
    private static final double MAX_LENGTH = 200.0;
    private static final double MAX_WIDTH = 150.0;
    private static final double MAX_HEIGHT = 150.0;

    public Dimensions(double length, double width, double height) {
        if (length <= 0 || width <= 0 || height <= 0) {
            throw new IllegalArgumentException("Всі габарити повинні бути додатніми");
        }

        this.length = length;
        this.width = width;
        this.height = height;
    }


    public double calculateVolume() {
        return length * width * height;
    }


    public boolean fitsShippingLimits() {
        return length <= MAX_LENGTH && width <= MAX_WIDTH && height <= MAX_HEIGHT;
    }


    public double calculateVolumetricWeight() {

        return calculateVolume() / 5000.0;
    }

    public double getLength() {
        return length;
    }

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }

    public String format() {
        return String.format("%.1f × %.1f × %.1f см (об'єм: %.2f см³)",
                length, width, height, calculateVolume());
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Dimensions that = (Dimensions) o;
        return Double.compare(that.length, length) == 0 &&
                Double.compare(that.width, width) == 0 &&
                Double.compare(that.height, height) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(length, width, height);
    }

    @Override
    public String toString() {
        return format();
    }
}