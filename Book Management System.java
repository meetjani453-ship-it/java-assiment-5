class Book {

    int id;
    String name;

    void setBook(int i, String n) {
        id = i;
        name = n;
    }

    void display() {
        System.out.println("Book ID = " + id);
        System.out.println("Book Name = " + name);
    }

    public static void main(String[] args) {

        Book b1 = new Book();

        b1.setBook(1, "Java");

        b1.display();
    }
}