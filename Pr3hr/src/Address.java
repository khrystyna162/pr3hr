import java.util.Objects;
import java.util.regex.Pattern;


public final class Address {
    private final String country;
    private final String city;
    private final String street;
    private final String postalCode;

    private static final Pattern POSTAL_CODE_UA = Pattern.compile("\\d{5}");
    private static final Pattern POSTAL_CODE_US = Pattern.compile("\\d{5}(-\\d{4})?");

    public Address(String country, String city, String street, String postalCode) {
        if (country == null || country.trim().isEmpty()) {
            throw new IllegalArgumentException("Країна не може бути порожньою");
        }
        if (city == null || city.trim().isEmpty()) {
            throw new IllegalArgumentException("Місто не може бути порожнім");
        }
        if (street == null || street.trim().isEmpty()) {
            throw new IllegalArgumentException("Вулиця не може бути порожньою");
        }
        if (postalCode == null || postalCode.trim().isEmpty()) {
            throw new IllegalArgumentException("Поштовий індекс не може бути порожнім");
        }

        this.country = country;
        this.city = city;
        this.street = street;
        this.postalCode = postalCode;

        validatePostalCode();
    }


    private void validatePostalCode() {
        boolean valid = switch (country.toLowerCase()) {
            case "ukraine", "україна" -> POSTAL_CODE_UA.matcher(postalCode).matches();
            case "usa", "united states" -> POSTAL_CODE_US.matcher(postalCode).matches();
            default -> postalCode.length() >= 4 && postalCode.length() <= 10;
        };

        if (!valid) {
            throw new IllegalArgumentException(
                    "Невірний формат поштового індексу для країни " + country);
        }
    }

    public String getCountry() {
        return country;
    }

    public String getCity() {
        return city;
    }

    public String getStreet() {
        return street;
    }

    public String getPostalCode() {
        return postalCode;
    }


    public String format() {
        return String.format("%s, %s, %s, %s", street, city, postalCode, country);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Address address = (Address) o;
        return Objects.equals(country, address.country) &&
                Objects.equals(city, address.city) &&
                Objects.equals(street, address.street) &&
                Objects.equals(postalCode, address.postalCode);
    }

    @Override
    public int hashCode() {
        return Objects.hash(country, city, street, postalCode);
    }

    @Override
    public String toString() {
        return format();
    }
}