import java.time.LocalDate;

public class Notification {

    private String message;

    private String hasBeenRead;

    private LocalDate date;

    public Notification() {
    }

    public Notification(String message, String hasBeenRead, LocalDate date) {
        this.message = message;
        this.hasBeenRead = hasBeenRead;
        this.date = date;
    }

    public void markAsRead() {
        System.out.println("Marcando notificação como lida: " + message);
    }

}
