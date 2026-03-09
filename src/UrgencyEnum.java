public enum UrgencyEnum {

    OVERDUE(Integer.MIN_VALUE, -1),
    DUE_TODAY(0, 0),
    HIGH(1, 3),
    MEDIUM(4, 7),
    LOW(8, Integer.MAX_VALUE);

    private final int minDays;
    private final int maxDays;

    UrgencyEnum(int minDays, int maxDays) {
        this.minDays = minDays;
        this.maxDays = maxDays;
    }

    public static UrgencyEnum fromDays(int days) {
        for (UrgencyEnum urgency : values()) {
            if (days >= urgency.minDays && days <= urgency.maxDays) {
                return urgency;
            }
        }
        throw new IllegalStateException("No urgency mapped for days: " + days);
    }
}