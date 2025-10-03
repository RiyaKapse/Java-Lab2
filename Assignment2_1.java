
abstract class Shape {
    abstract void calculateArea();

    void display() {
        System.out.println("Displaying shape area...");
    }
}

// Circle class
class Circle extends Shape {
    double radius;
    double area;

    Circle(double radius) {
        this.radius = radius;
    }

    
    void calculateArea() {
        area = 3.14 * radius * radius; // πr²
    }

    void showArea() {
        System.out.println("Area of Circle: " + area);
    }
}

// Rectangle class
class Rectangle extends Shape {
    double length, width;
    double area;

    Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    
    void calculateArea() {
        area = length * width; // l × w
    }

    void showArea() {
        System.out.println("Area of Rectangle: " + area);
    }
}


public class Assignment2_1 {
    public static void main(String[] args) {
        
        Circle circle = new Circle(5);
        circle.display();       // inherited method
        circle.calculateArea(); // overridden method
        circle.showArea();

       
        Rectangle rectangle = new Rectangle(4, 5);
        rectangle.display();       // inherited method
        rectangle.calculateArea(); // overridden method
        rectangle.showArea();
    }
}
