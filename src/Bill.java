import java.time.LocalDate;

public class Bill {
    private String id;

    private String name;

    private String value;

    private LocalDate dueDate;

    private LocalDate paymentDate;

    private boolean hasAutomaticPayment;

    private boolean payed;

    private Category category;

    private UrgencyEnum urgency;

    public Bill() {
    }

    public Bill(String id, String name, String value, LocalDate dueDate, LocalDate paymentDate, boolean hasAutomaticPayment, boolean payed, Category category, UrgencyEnum urgency) {
        this.id = id;
        this.name = name;
        this.value = value;
        this.dueDate = dueDate;
        this.paymentDate = paymentDate;
        this.hasAutomaticPayment = hasAutomaticPayment;
        this.payed = payed;
        this.category = category;
        this.urgency = urgency;
    }

    public void calculateUrgency() {
        System.out.println("Calculando urgência da conta: " + name);
    }
}
