class Mobile {

    String brand;
    String model;
    int price;

    void setMobile(String b, String m, int p) {
        brand = b;
        model = m;
        price = p;
    }

    void display() {
        System.out.println("Brand = " + brand);
        System.out.println("Model = " + model);
        System.out.println("Price = " + price);
    }

    public static void main(String[] args) {

        Mobile m1 = new Mobile();

        m1.setMobile("Samsung", "S24", 80000);

        m1.display();
    }
}