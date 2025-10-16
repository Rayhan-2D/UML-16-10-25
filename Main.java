public class Main {
    public static void main(String[] args) {
        ElectricCar tesla = new ElectricCar("Tesla", 2023, "Model S", 100, 1.5);
        GasolineCar supra = new GasolineCar("Toyota", 2022, "Supra", 60, 12.5);
        Motorcycle yamaha = new Motorcycle("Yamaha", 2021, 155, "Sport");

        System.out.println("=== Electric Car ===");
        tesla.displayInfo();

        System.out.println("\n=== Gasoline Car ===");
        supra.displayInfo();

        System.out.println("\n=== Motorcycle ===");
        yamaha.displayInfo();
    }
}
