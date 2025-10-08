package Hard1;

public class Automobile {
    private String name;
    private String model;
    private int dateOfProduction;
    private int price;
    private String type;

    public Automobile(String name, int dateOfProduction, int price, String type, String model) {
        this.name = name;
        this.model = model;
        this.dateOfProduction = dateOfProduction;
        this.price = price;
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public String getModel() {
        return model;
    }

    public int getDateOfProduction() {
        return dateOfProduction;
    }

    public int getPrice() {
        return price;
    }

    public String getType() {
        return type;
    }

    public String toString() {
        return "Тип: " + type + ", название: " + name + ", модель: " + model + ", год выпуска: " + dateOfProduction + ", цена: " + price;
    }
}
