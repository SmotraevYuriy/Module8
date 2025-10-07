package Easy;

public class Donkey extends Animal {
    @Override
    public void walk() {
        System.out.println("Цок-цок");
    }

    @Override
    public void say() {
        System.out.println("Я осёл. Иа-Иа");
    }
}
