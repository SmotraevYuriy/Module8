package Hard1;

public class Main {
    public static void main(String[] args) {

        DillerCenter dillerCenter = new DillerCenter(10);

        dillerCenter.addCar(new Tractor("МТЗ", 2014, 50600, "К300"));
        dillerCenter.addCar(new PassengerCar("Toyota", 2020, 120000, "Avalon"));
        dillerCenter.addCar(new PassengerCar("Toyota", 2018, 100000, "Avalon"));
        dillerCenter.addCar(new Truck("FAW", 2023, 560000,"F1"));

        dillerCenter.sellCar("Toyota","Avalon", 2018);
        dillerCenter.sellCar("Toyota","Avalon", 2016);

        dillerCenter.findCar("МТЗ", "К300", 2014);
        dillerCenter.findCar("МТЗ", "К300", 2010);

        dillerCenter.showAllCars();
        dillerCenter.minMaxPrice();
    }

}
