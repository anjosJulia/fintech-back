import java.util.List;

public class User {

    String id;

    String name;

    String email;

    List<Notification> notifications;

    public User() {
    }

    public User(String id, String name, String email, List<Notification> notifications) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.notifications = notifications;
    }

    public void showNotifications() {
        System.out.println("Exibindo todas as notificações do usuário: " + name);
    }

}
