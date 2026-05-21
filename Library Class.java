class Library {

    String bookName;

    void setBook(String b) {
        bookName = b;
    }

    void display() {
        System.out.println("Book Name = " + bookName);
    }

    public static void main(String[] args) {

        Library l1 = new Library();

        l1.setBook("Python");

        l1.display();
    }
}