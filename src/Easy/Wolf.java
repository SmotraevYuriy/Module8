package Easy;

public class Wolf extends Animal  {
    @Override
    public void walk() {
        System.out.println("Крадусь по лесу");
    }

    @Override
    public void say() {
        System.out.println("Я волк. Уууу");
    }
}
