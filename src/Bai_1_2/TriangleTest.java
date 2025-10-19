package Bai_1_2;

import java.util.Scanner;

public class TriangleTest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Point2D p1 = new Point2D();
        Point2D p2 = new Point2D();
        Point2D p3 = new Point2D();

        System.out.println("Enter coordinates for Point 1:");
        p1.input(scanner);

        System.out.println("Enter coordinates for Point 2:");
        p2.input(scanner);

        System.out.println("Enter coordinates for Point 3:");
        p3.input(scanner);

        Triangle triangle = new Triangle(p1, p2, p3);
        System.out.printf("The perimeter is %.2f\n", triangle.perimeter());
        System.out.printf("The area is %.2f\n", triangle.area());

        scanner.close();
    }
}
