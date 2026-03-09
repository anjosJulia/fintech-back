import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Category category = new Category("Alimentação", "#FF0000", "🍔", true);

        Bill bill = new Bill(
                "1",
                "Conta de Luz",
                "150.00",
                LocalDate.of(2026, 2, 20),
                LocalDate.of(2026, 2, 21),
                true,
                true,
                category,
                UrgencyEnum.HIGH
        );
        bill.calculateUrgency();

        Notification notification = new Notification(
                "Sua conta vence amanhã!",
                "false",
                LocalDate.of(2026, 2, 19)
        );
        notification.markAsRead();

        List<Bill> bills = new ArrayList<>();
        bills.add(bill);
        MonthlySummary summary = new MonthlySummary(bills, "Fevereiro/2026");
        summary.calculateTotalForMonth();

        List<Notification> notifications = new ArrayList<>();
        notifications.add(notification);
        User user = new User("42", "Maria", "maria@email.com", notifications);
        user.showNotifications();

        UrgencyEnum urgency = UrgencyEnum.fromDays(5);
        System.out.println("UrgencyEnum.fromDays(5): " + urgency);

        category.displayCategory();
    }
}
