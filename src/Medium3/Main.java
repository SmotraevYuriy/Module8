package Medium3;

public class Main {
    public static void main(String[] args) {

        Calculator calculator = new Calculator();
        calculator.calc(new Running(), 30);
        calculator.calc(new Jumping(),20);
        calculator.calc(new Swimming(),40);
    }
}
