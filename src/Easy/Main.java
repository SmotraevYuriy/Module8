package Easy;

public class Main {
    public static void main(String[] args) {

        Animal[] animals = new Animal[5];
        Donkey donkey = new Donkey();
        Elephant elephant = new Elephant();
        Monkey monkey = new Monkey();
        Tiger tiger = new Tiger();
        Wolf wolf = new Wolf();

        animals[0] = donkey;
        animals[1] = elephant;
        animals[2] = monkey;
        animals[3] = tiger;
        animals[4] = wolf;

        for (Animal animal : animals) {
            animal.say();
            animal.walk();
        }
    }
}

