import java.util.Objects;


public final class ProductDetails {
    private final String name;
    private final String description;
    private final Dimensions dimensions;

    public ProductDetails(String name, String description, Dimensions dimensions) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Назва товару не може бути порожньою");
        }
        if (dimensions == null) {
            throw new IllegalArgumentException("Габарити товару обов'язкові");
        }

        this.name = name;
        this.description = description != null ? description : "";
        this.dimensions = dimensions;
    }


    public String getShortDescription() {
        if (description.length() <= 100) {
            return description;
        }
        return description.substring(0, 97) + "...";
    }


    public boolean hasRequiredData() {
        return !name.trim().isEmpty() && dimensions != null;
    }


    public ProductDetails withAdditionalDescription(String additionalInfo) {
        String newDescription = description + "\n" + additionalInfo;
        return new ProductDetails(name, newDescription, dimensions);
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public Dimensions getDimensions() {
        return dimensions;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ProductDetails that = (ProductDetails) o;
        return Objects.equals(name, that.name) &&
                Objects.equals(description, that.description) &&
                Objects.equals(dimensions, that.dimensions);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, description, dimensions);
    }

    @Override
    public String toString() {
        return String.format("ProductDetails[name=%s, dimensions=%s]", name, dimensions);
    }
}