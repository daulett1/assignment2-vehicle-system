public class Car extends Vehicle {
    private int doors;
    private String fuelType;

    public Car(String brand, int year, int doors, String fuelType){
        super(brand, year);
        this.fuelType = fuelType;
        this.doors = doors;
    }
    @Override public void startEngine(){
            System.out.println(brand + " Car engine started " + "fuel: " + fuelType);
}
    @Override public void stopEngine() {
        System.out.println(brand + " car engine stopped");
    }
}
