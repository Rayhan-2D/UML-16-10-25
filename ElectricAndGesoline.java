class ElectricCar extends Car {
    int batteryCapacity;
    double chargingTime;

    public ElectricCar(String brand, int year, String model, int batteryCapacity, double chargingTime) {
        super(brand, year, model, "Electric");
        this.batteryCapacity = batteryCapacity;
        this.chargingTime = chargingTime;
    }

    public void displayInfo() {
        super.displayInfo();
        System.out.println("Battery Capacity: " + batteryCapacity + " kWh");
        System.out.println("Charging Time: " + chargingTime + " hours");
    }
}

class GasolineCar extends Car {
    int tankCapacity;
    double fuelEfficiency;

    public GasolineCar(String brand, int year, String model, int tankCapacity, double fuelEfficiency) {
        super(brand, year, model, "Gasoline");
        this.tankCapacity = tankCapacity;
        this.fuelEfficiency = fuelEfficiency;
    }

    public void displayInfo() {
        super.displayInfo();
        System.out.println("Tank Capacity: " + tankCapacity + " liters");
        System.out.println("Fuel Efficiency: " + fuelEfficiency + " km/l");
    }
}
