package Medium3;

public class Calculator {

    public static void calc(Exercises exercises, int time) {
        int a = exercises.totalCaloriesCalc(time);
        System.out.println("Количество потраченных каллорий: " + a + ". Упражнение: " +  exercises.getName()+ ". Время: " + time + " минут.");
    }

}
