class Car {

    String brand;
    int price;

    void setCar(String b, int p) {
        brand = b;
        price = p;
    }

    void display() {
        System.out.println("Brand = " + brand);
        System.out.println("Price = " + price);
    }

    public static void main(String[] args) {

        Car c1 = new Car();

        c1.setCar("BMW", 5000000);

        c1.display();
    }
}