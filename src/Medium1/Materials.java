package Medium1;

public class Materials {
    private String name;
    private String author;
    private String type;

    public Materials(String name, String author, String type) {
        this.name = name;
        this.author = author;
        this.type = type;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "Материал: " + type + ", Название: " + name + ", Автор: " + author;
    }
}
