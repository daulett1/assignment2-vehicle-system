public class Main {
    public static void main(String[] args) {
        Driver driver1 = new Driver("Alihan", "KZ-102938");
        Driver driver2 = new Driver("Timur", "KZ-564738");

        Car car = new Car("Chevrolet Cobalt", 2023, 4, "Petrol");
        Motorcycle motorcycle = new Motorcycle("Minsk", 2020, false);
        Truck truck = new Truck("KamAZ", 2019, 15.0, 3);

        car.setDriver(driver1);
        motorcycle.setDriver(driver2);
        truck.setDriver(driver1);

        Vehicle[] vehicles = {car, motorcycle, truck};

        for (Vehicle v : vehicles) {
            System.out.println("---------------------------");
            v.displayInfo();
            v.startEngine();
            v.stopEngine();
        }

        System.out.println("---------------------------");
        System.out.println("Assigned Drivers:");
        driver1.displayDriverInfo();
        driver2.displayDriverInfo();
    }
}