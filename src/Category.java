public class Category {
    private String name;

    private String color;

    private String icon;

    private boolean priority;

    public Category() {
    }

    public Category(String name, String color, String icon, boolean priority) {
        this.name = name;
        this.color = color;
        this.icon = icon;
        this.priority = priority;
    }

    public void displayCategory() {
        System.out.println("Exibindo categoria: " + name);
    }
}
