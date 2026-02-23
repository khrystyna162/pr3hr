public enum OrderStatus {
    NEW("Нове"),
    CONFIRMED("Підтверджене"),
    SHIPPED("Відправлене"),
    DELIVERED("Доставлене"),
    CANCELLED("Скасоване");

    private final String displayName;

    OrderStatus(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }


    public boolean canTransitionTo(OrderStatus newStatus) {
        return switch (this) {
            case NEW -> newStatus == CONFIRMED || newStatus == CANCELLED;
            case CONFIRMED -> newStatus == SHIPPED || newStatus == CANCELLED;
            case SHIPPED -> newStatus == DELIVERED;
            case DELIVERED, CANCELLED -> false; // Фінальні стани
        };
    }


    public boolean allowsModification() {
        return this == NEW || this == CONFIRMED;
    }

    @Override
    public String toString() {
        return displayName;
    }
}