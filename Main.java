import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Shape shape = new Shape();
        Shape shape1 = new Shape("White", true);
        System.out.println("SHAPES:");
        System.out.println("Shape class default values:\n\"" + shape.toString() + "\"");
        System.out.println("Shape 1:\n" + shape1.toString());

        Circle circle = new Circle();
        Circle circle1 = new Circle(1.2);
        Circle circle2 = new Circle(1.3, "Blue", false);
        System.out.println("\nCIRCLES:");
        System.out.println("Circle class default values:\n\"" + circle.toString() + ".\"");
        System.out.println("Circle 1:\n" + circle1.toString() + ". Circle area: " + circle1.getArea() + ", perimeter: " + circle1.getPerimeter());
        System.out.println("Circle 2:\n" + circle2.toString() + ". Circle area: " + circle2.getArea() + ", perimeter: " + circle2.getPerimeter());

        Rectangle rectangle = new Rectangle();
        Rectangle rectangle1 = new Rectangle(2, 3);
        Rectangle rectangle2 = new Rectangle(4, 6, "Red", true);
        System.out.println("\nRECTANGLES:");
        System.out.println("Rectangle class default values:\n\"" + rectangle.toString() + ".\"");
        System.out.println("Rectangle 1:\n" + rectangle1.toString() + ". Rectangle area: " + rectangle1.getArea() + ", perimeter: " + rectangle1.getPerimeter());
        System.out.println("Rectangle 2:\n" + rectangle2.toString() + ". Rectangle area: " + rectangle2.getArea() + ", perimeter: " + rectangle2.getPerimeter());

        Square square = new Square();
        Square square1 = new Square(4);
        Square square2 = new Square(4, "Black", false);
        System.out.println("\nSQUARES:");
        System.out.println("Square class default values:\n\"" + square.toString() + ".\"");
        System.out.println("Square 1:\n" + square1.toString() + ". Square area: " + square1.getArea() + ", perimeter: " + square1.getPerimeter());
        System.out.println("Square 2:\n" + square2.toString() + ". Square area: " + square2.getArea() + ", perimeter: " + square2.getPerimeter());

    }
}
