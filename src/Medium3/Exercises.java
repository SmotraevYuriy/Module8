package Medium3;

public abstract class Exercises {
    private String name;
    public int caloriesPerMinute;

    public Exercises(String name) {
        this.name = name;
    }

    public int getCaloriesPerMinute() {
        return caloriesPerMinute;
    }

    public String getName() {
        return name;
    }

    abstract int caloriesCalc();

    public int totalCaloriesCalc(int time) {
        return caloriesCalc() * time;
    }

    public String toString() {
        return "Упражнение: " + name;
    }
}

