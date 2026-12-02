public class Employee {
    private final String id;
    private final String name;

    public Employee(String id, String name) {
        if (id == null || id.trim().isEmpty()) throw new IllegalArgumentException("ID не может быть пустым");
        if (name == null || name.trim().isEmpty()) throw new IllegalArgumentException("Имя не может быть пустым");
        this.id = id;
        this.name = name;
    }
    public String getId() { return id; }
    public String getName() { return name; }
}