package Medium3;

public class Swimming extends Exercises {
    public Swimming() {
        super("Плаванье");
    }

    public int caloriesCalc() {
        caloriesPerMinute = 60 / 4;
        return caloriesPerMinute;
    }

}
