package week4;
class Shape {
    double getArea() { return 0; }
    double getPerimeter() { return 0; }
}

class Circle extends Shape {
    double r;

    Circle(double r) {
        this.r = r;
    }

    double getArea() {
        return Math.PI * r * r;
    }

    double getPerimeter() {
        return 2 * Math.PI * r;
    }
}

public class two  {
    public static void main(String[] args) {
        Circle c = new Circle(7);
        System.out.println("Area: " + c.getArea());
        System.out.println("Perimeter: " + c.getPerimeter());
    }
}