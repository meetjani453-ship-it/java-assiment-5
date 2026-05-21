class Employee {

    int id;
    String name;
    double salary;

    void setEmployee(int i, String n, double s) {
        id = i;
        name = n;
        salary = s;
    }

    void display() {
        System.out.println("ID = " + id);
        System.out.println("Name = " + name);
        System.out.println("Salary = " + salary);
    }

    public static void main(String[] args) {

        Employee e1 = new Employee();

        e1.setEmployee(1, "Meet", 50000);

        e1.display();
    }
}