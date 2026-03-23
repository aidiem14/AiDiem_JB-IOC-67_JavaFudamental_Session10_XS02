package XuatSac02;

// --- Tầng 1: Lớp cha cao nhất ---
class Vehicle {
    protected String brand;
    protected int year;

    public Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }

    public void showInfo() {
        System.out.println("Brand: " + brand + ", Year: " + year);
    }

    public void startEngine() {
        System.out.println("Vehicle engine starts...");
    }

    // Overloading move()
    public void move() {
        System.out.println(brand + " is moving.");
    }

    public void move(int speed) {
        System.out.println(brand + " is moving at " + speed + " km/h.");
    }
}

// --- Tầng 2: Lớp trung gian ---
class MotorVehicle extends Vehicle {
    protected String fuelType;

    public MotorVehicle(String brand, int year, String fuelType) {
        super(brand, year);
        this.fuelType = fuelType;
    }

    @Override
    public void showInfo() {
        super.showInfo();
        System.out.println("Fuel Type: " + fuelType);
    }
}

// --- Tầng 3: Các lớp con cụ thể ---
class Car extends MotorVehicle {
    public Car(String brand, int year, String fuelType) { super(brand, year, fuelType); }
    @Override
    public void startEngine() { System.out.println(brand + " (Car) engine starts: Vroom Vroom!"); }
    public void openTrunk() { System.out.println(brand + " trunk is opening..."); }
}

class Motorcycle extends MotorVehicle {
    public Motorcycle(String brand, int year, String fuelType) { super(brand, year, fuelType); }
    @Override
    public void startEngine() { System.out.println(brand + " (Motorcycle) engine starts: Brum Brum!"); }
    public void doWheelie() { System.out.println(brand + " is doing a wheelie!"); }
}

class Truck extends MotorVehicle {
    public Truck(String brand, int year, String fuelType) { super(brand, year, fuelType); }
    @Override
    public void startEngine() { System.out.println(brand + " (Truck) engine starts: RRRRRR!"); }
    public void loadCargo() { System.out.println(brand + " is loading cargo..."); }
}
