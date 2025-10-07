package Medium3;

public class Running extends Exercises{
    int caloriesPerMinute = 15;
    public Running() {
        super("Бег");
    }

    public int caloriesCalc() {
        caloriesPerMinute = 60 / 5;
        return caloriesPerMinute;
    }

}
