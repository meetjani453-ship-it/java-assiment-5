class Product {

    String name;
    int price;

    void setProduct(String n, int p) {
        name = n;
        price = p;
    }

    void display() {
        System.out.println("Product Name = " + name);
        System.out.println("Price = " + price);
    }

    public static void main(String[] args) {

        Product p1 = new Product();

        p1.setProduct("Laptop", 60000);

        p1.display();
    }
}