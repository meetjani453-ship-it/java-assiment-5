class Employee {

    String name;
    double salary;

    void setEmployee(String n, double s) {
        name = n;
        salary = s;
    }
}

class Manager extends Employee {

    String department;

    void setManager(String d) {
        department = d;
    }

    void display() {
        System.out.println("Name = " + name);
        System.out.println("Salary = " + salary);
        System.out.println("Department = " + department);
    }

    public static void main(String[] args) {

        Manager m1 = new Manager();

        m1.setEmployee("Meet", 60000);
        m1.setManager("IT");

        m1.display();
    }
}