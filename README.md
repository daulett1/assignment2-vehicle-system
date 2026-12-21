# Assignment 2: Vehicle System

## Project Overview
This project is a vehicle management system written in Java using object-oriented programming concepts. It includes an abstract `Vehicle` base class, three subclasses (`Car`, `Motorcycle`, `Truck`), a `Driver` class linked to vehicles via composition, and a `Main` class to create objects, assign drivers, and demonstrate polymorphism using an array of `Vehicle` objects.

## Class Descriptions

### Vehicle
- Fields: `brand` (protected String), `year` (protected int), `driver` (private Driver).
- Constructor takes `brand` and `year`.
- Methods: `setDriver(Driver driver)` to assign a driver, `displayInfo()` to print basic vehicle details, and abstract methods `startEngine()` and `stopEngine()`.

### Car
- Extends `Vehicle`.
- Additional fields: `doors` (int), `fuelType` (String).
- Implements `startEngine()` and `stopEngine()` for a car.

### Motorcycle
- Extends `Vehicle`.
- Additional field: `hasSidecar` (boolean).
- Implements `startEngine()` and `stopEngine()` for a motorcycle.

### Truck
- Extends `Vehicle`.
- Additional fields: `capacity` (double), `numAxles` (int).
- Implements `startEngine()` and `stopEngine()` for a truck.

### Driver
- Private fields: `name` (String), `licenseNumber` (String).
- Constructor takes `name` and `licenseNumber`.
- Method: `displayDriverInfo()` to print the driver's name and license number.

### Main
- Creates `Driver`, `Car`, `Motorcycle`, and `Truck` objects.
- Assigns drivers to vehicles using `setDriver()`.
- Stores all vehicles in a `Vehicle[]` array and loops through them to call `displayInfo()`, `startEngine()`, and `stopEngine()`.
- Prints assigned driver information using `displayDriverInfo()`.

## How to Compile and Run
Open a terminal in the `src` folder and run:
```bash
javac *.java
java Main
```

## Screenshots
![Console Output](docs/screenshots/output.png)
The screenshot shows the console output from Main, including vehicle info, engine start/stop messages for each vehicle type, and assigned driver details.

## Reflection
In this assignment, inheritance made the code much easier to write because I didn't have to copy brand, year, and driver into Car, Motorcycle, and Truck. I just put them in Vehicle and used extends. Overriding startEngine() and stopEngine() let each vehicle print its own message, even when I put them all in the same Vehicle[] array.

The hardest part for me was choosing between protected, private, and default access modifiers. At first I wasn't sure which one to use, so I made brand and year protected so subclasses can see them, and kept driver private so it can only be set with setDriver().
