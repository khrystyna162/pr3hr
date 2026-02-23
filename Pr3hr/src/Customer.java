import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.UUID;


public class Customer {
    private final UUID id;
    private String name;
    private String email;
    private Address address;
    private final List<Order> orders;

    public Customer(UUID id, String name, String email, Address address) {
        if (id == null) {
            throw new IllegalArgumentException("ID клієнта не може бути null");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Ім'я клієнта не може бути порожнім");
        }
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("Email має бути валідним");
        }
        if (address == null) {
            throw new IllegalArgumentException("Адреса не може бути null");
        }

        this.id = id;
        this.name = name;
        this.email = email;
        this.address = address;
        this.orders = new ArrayList<>();
    }


    public void changeAddress(Address newAddress) {
        if (newAddress == null) {
            throw new IllegalArgumentException("Нова адреса не може бути null");
        }


        if (hasActiveOrders()) {
            System.out.println("УВАГА: У клієнта є активні замовлення. " +
                    "Зміна адреси вплине тільки на нові замовлення.");
        }

        this.address = newAddress;
    }


    public void addOrder(Order order) {
        if (order == null) {
            throw new IllegalArgumentException("Замовлення не може бути null");
        }
        if (!order.getCustomerId().equals(this.id)) {
            throw new IllegalArgumentException("Замовлення належить іншому клієнту");
        }
        orders.add(order);
    }


    public boolean hasActiveOrders() {
        return orders.stream()
                .anyMatch(order -> order.getStatus() != OrderStatus.DELIVERED &&
                        order.getStatus() != OrderStatus.CANCELLED);
    }


    public List<Order> getActiveOrders() {
        return orders.stream()
                .filter(order -> order.getStatus() != OrderStatus.DELIVERED &&
                        order.getStatus() != OrderStatus.CANCELLED)
                .toList();
    }


    public void updateEmail(String newEmail) {
        if (newEmail == null || !newEmail.contains("@")) {
            throw new IllegalArgumentException("Email має бути валідним");
        }
        this.email = newEmail;
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public Address getAddress() {
        return address;
    }

    public List<Order> getOrders() {
        return Collections.unmodifiableList(orders);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Customer customer = (Customer) o;
        return Objects.equals(id, customer.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return String.format("Customer[id=%s, name=%s, email=%s, orders=%d]",
                id, name, email, orders.size());
    }
}