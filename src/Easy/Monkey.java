package Easy;

public class Monkey extends Animal {
    @Override
    public void walk() {
        System.out.println("Лазаю по деревьям");
    }

    @Override
    public void say() {
        System.out.println("Я макака. У-у");
    }
}
