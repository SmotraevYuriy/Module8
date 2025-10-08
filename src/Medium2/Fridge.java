package Medium2;

public class Fridge {
    private int fridgeVolumeFill;
    private int fridgeVolumeAll;

    public Fridge(int fridgeVolumeAll) {
        this.fridgeVolumeAll = fridgeVolumeAll;
    }

    public int addProduct(Product product) {
        int a = product.getVolumeProduct();
        if (fridgeVolumeFill < fridgeVolumeAll) {
            fridgeVolumeFill += a;
            System.out.println("Добавлен продукт: " + product.getName());
        }
        else {
            System.out.println("Невозможно добавить " + product.getName() + ". Превышен объем холодильника");
        }
        return fridgeVolumeFill;
    }


}
