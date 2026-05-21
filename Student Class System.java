class Student {

    int id;
    String name;

    void addData(int i, String n) {
        id = i;
        name = n;
    }

    void display() {
        System.out.println("ID = " + id);
        System.out.println("Name = " + name);
    }

    public static void main(String[] args) {

        Student s1 = new Student();

        s1.addData(101, "Meet");

        s1.display();
    }
}