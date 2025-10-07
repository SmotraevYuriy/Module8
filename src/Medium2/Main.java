package Medium2;

public class Main {
    public static void main(String[] args) {
        int fridgeVolumeAll = 100;
        Fridge fridge = new Fridge(fridgeVolumeAll);
        fridge.addProduct(new Cabbage());
        fridge.addProduct(new Pork());
        fridge.addProduct(new Sausage());
        fridge.addProduct(new Watermelon());
        fridge.addProduct(new Egg());
    }
}
