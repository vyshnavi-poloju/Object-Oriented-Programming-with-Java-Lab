class Shape {

    double area() {
        return 0;
    }

    public String toString() {
        return "This is a Shape";
    }
}

// Circle subclass
class Circle extends Shape {

    double radius;

    Circle(double r) {
        radius = r;
    }

    @Override
    double area() {
        return 3.14 * radius * radius;
    }

    @Override
    public String toString() {
        return "Circle with radius: " + radius;
    }
}

// Rectangle subclass
class Rectangle extends Shape {

    double length, width;

    Rectangle(double l, double w) {
        length = l;
        width = w;
    }

    @Override
    double area() {
        return length * width;
    }

    @Override
    public String toString() {
        return "Rectangle with length: " + length +
            " and width: " + width;
    }
}

// Triangle subclass
class Triangle extends Shape {

    double base, height;

    Triangle(double b, double h) {
        base = b;
        height = h;
    }

    @Override
    double area() {
        return 0.5 * base * height;
    }

    @Override
    public String toString() {
        return "Triangle with base: " + base +
              " and height: " + height;
    }
}

// Main class
public class exp4 {

    public static void main(String[] args) {

        Shape[] shapes = {
             new Circle(5),
             new Rectangle(10, 5),
             new Triangle(8, 6)
        };

        for (Shape s : shapes) {

             System.out.println(s.toString());
             System.out.println("Area: " + s.area());
             System.out.println();
        }
    }
}