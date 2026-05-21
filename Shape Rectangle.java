class Shape {

    int length;
    int width;

    void setShape(int l, int w) {
        length = l;
        width = w;
    }
}

class Rectangle extends Shape {

    void area() {
        int area = length * width;

        System.out.println("Area = " + area);
    }

    public static void main(String[] args) {

        Rectangle r1 = new Rectangle();

        r1.setShape(10, 5);

        r1.area();
    }
}