class Person {

    String name;
    int age;

    void setPerson(String n, int a) {
        name = n;
        age = a;
    }
}

class Student extends Person {

    int marks;

    void setStudent(int m) {
        marks = m;
    }

    void display() {
        System.out.println("Name = " + name);
        System.out.println("Age = " + age);
        System.out.println("Marks = " + marks);
    }

    public static void main(String[] args) {

        Student s1 = new Student();

        s1.setPerson("Meet", 20);
        s1.setStudent(85);

        s1.display();
    }
}