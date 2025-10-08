package Medium2;

public class Product {
    private String name;
    private int volumeProduct;

    public Product(String name, int volumeProduct) {
        this.name = name;
        this.volumeProduct = volumeProduct;
    }

    public int getVolumeProduct() {
        return volumeProduct;
    }

    public String getName() {
        return name;
    }

    public String toString() {
        return "Название: " + name + ", объем: " + volumeProduct;
    }

}
