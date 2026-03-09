import java.util.List;

public class MonthlySummary {
    private List<Bill> bills;
    private String referenceMonth;

    public MonthlySummary() {
    }

    public MonthlySummary(List<Bill> bills, String referenceMonth) {
        this.bills = bills;
        this.referenceMonth = referenceMonth;
    }

    public void calculateTotalForMonth() {
        System.out.println("Calculating the total for the monthly summary of: " + referenceMonth);
    }

    public void countPaidBills() {
        System.out.println("Counting paid bills for the month: " + referenceMonth);
    }

    public void countPendingBills() {
        System.out.println("Counting pending bills for the month: " + referenceMonth);
    }

    public void exportToCalendar() {
        System.out.println("Exporting bills for the month " + referenceMonth + " to the calendar.");
    }
}
