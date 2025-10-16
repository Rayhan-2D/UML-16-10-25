class Car extends VehicleTR {
    String model;
    String fuelType;

    public Car(String brand, int year, String model, String fuelType) {
        super(brand, year);
        this.model = model;
        this.fuelType = fuelType;
    }

    public void displayInfo() {
        super.displayInfo();
        System.out.println("Model: " + model);
        System.out.println("Fuel Type: " + fuelType);
    }
}

class Motorcycle extends VehicleTR {
    int engineCapacity;
    String type;

    public Motorcycle(String brand, int year, int engineCapacity, String type) {
        super(brand, year);
        this.engineCapacity = engineCapacity;
        this.type = type;
    }

    public void displayInfo() {
        super.displayInfo();
        System.out.println("Engine Capacity: " + engineCapacity + " cc");
        System.out.println("Type: " + type);
    }
}
