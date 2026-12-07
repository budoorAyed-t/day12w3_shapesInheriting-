import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Shape shape = new Shape();
        Shape shape1 = new Shape("White", true);
        System.out.println("Shape class default values: " + shape.toString() + "\n" + shape1);

        Circle circle = new Circle();
        Circle circle1 = new Circle(1.2);
        Circle circle2 = new Circle(1.3, "Blue", false);
        System.out.println("Circle class default values: " + circle.toString() + ". Circle area: " + circle.getArea() + ", perimeter: " + circle.getPerimeter() +
                "\n" );

    }
}
