class Vehicle {

    String brand;

    void setVehicle(String b) {
        brand = b;
    }
}

class Car extends Vehicle {

    String fuelType;

    void setCar(String f) {
        fuelType = f;
    }

    void display() {
        System.out.println("Brand = " + brand);
        System.out.println("Fuel Type = " + fuelType);
    }

    public static void main(String[] args) {

        Car c1 = new Car();

        c1.setVehicle("BMW");
        c1.setCar("Petrol");

        c1.display();
    }
}