package Hard1;

import Medium1.Materials;

public class DillerCenter {
    private Automobile[] automobiles;

    public DillerCenter (int capacity) {
        this.automobiles = new Automobile[capacity];
    }

    public void addCar(Automobile automobile) {
        int a = 0;
        for (int i = 0; i < automobiles.length; i++) {
            if (automobiles[i] == null) {
                automobiles[i] = automobile;
                System.out.println(automobile);
                System.out.println("Машина принята");
                a++;
                break;
            }
        }
        if (a == 0) {
            System.out.println("В центре больше нет мест");
        }
    }

    public void sellCar(String name, String model, int dateOfProduction) {
        int a = 0;
        for (int i = 0; i < automobiles.length; i++) {
            if (automobiles[i] != null) {
                if (automobiles[i].getName().equals(name) && automobiles[i].getModel().equals(model) && automobiles[i].getDateOfProduction() == dateOfProduction) {
                    System.out.println(automobiles[i]);
                    automobiles[i] = null;
                    System.out.println("Продажа прошла успешно");
                    a++;
                }
            }
        }
        if (a == 0) {
            System.out.println("Нет в наличии машины по вашему запросу: "  + name + " " + model + " " + dateOfProduction);
        }
    }

    public void showAllCars() {
        System.out.println("Все машины:");
        for (int i = 0; i < automobiles.length; i++) {
            if (automobiles[i] != null) {
                System.out.println(automobiles[i]);
            }
        }
    }

    public void findCar(String name, String model, int dateOfProduction) {
        int a = 0;
        for (int i = 0; i < automobiles.length; i++) {
            if (automobiles[i] != null) {
                if (automobiles[i].getName().equals(name) && automobiles[i].getModel().equals(model) && automobiles[i].getDateOfProduction() == dateOfProduction) {
                    System.out.println("Машина в наличии: " + automobiles[i]);
                    a++;
                }
            }
        }
        if (a == 0) {
            System.out.println("Нет в наличии машины по вашему запросу: "  + name + " " + model + " " + dateOfProduction);
        }
    }

    public void minMaxPrice () {
        int a = 0;
        int max = 0;
        int min = 0;
        for (int i = 0; i < automobiles.length; i++) {
            if (automobiles[i] != null) {
                max = automobiles[i].getPrice();
                a = i;
                break;
            }
        }

        for (int i = 0; i < automobiles.length; i++) {
            if (automobiles[i] != null) {
                if (automobiles[i].getPrice() > max) {
                    max = automobiles[i].getPrice();
                    a = i;
                }
            }
        }

        System.out.println("Самая дорогая машина: " + automobiles[a]);

        for (int i = 0; i < automobiles.length; i++) {
            if (automobiles[i] != null) {
                min = automobiles[i].getPrice();
                a = i;
                break;
            }
        }

        for (int i = 0; i < automobiles.length; i++) {
            if (automobiles[i] != null) {
                if (automobiles[i].getPrice() < min) {
                    min = automobiles[i].getPrice();
                    a = i;
                }
            }
        }

        System.out.println("Самая дешевая машина: " + automobiles[a]);

    }

}
