class Course {

    int code;
    String name;
    int credits;

    void setCourse(int c, String n, int cr) {
        code = c;
        name = n;
        credits = cr;
    }

    void display() {
        System.out.println("Course Code = " + code);
        System.out.println("Course Name = " + name);
        System.out.println("Credits = " + credits);
    }

    public static void main(String[] args) {

        Course c1 = new Course();

        c1.setCourse(101, "Java", 4);

        c1.display();
    }
}