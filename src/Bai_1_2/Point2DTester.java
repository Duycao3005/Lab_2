package Bai_1_2;

public class Point2DTester {
    public static void main(String[] args) {
        
        Point2D p1 = new Point2D();
        System.out.println("Initial p1: " + p1);
        System.out.println("Is p1 at origin? " + p1.isOrigin());

        
        System.out.println("Enter new coordinates for p1:");
        java.util.Scanner sc = new java.util.Scanner(System.in);
        p1.input(sc);
        System.out.println("Updated p1: " + p1);
        sc.close();

        Point2D p2 = new Point2D(4, 7);
        System.out.println("p2: " + p2);

        
        Point2D p3 = new Point2D(p2);
        System.out.println("p3 (copy of p2): " + p3);

       
        p3.move(2, 0);
        System.out.println("p3 after move: " + p3);


        System.out.printf("Distance from p1 to p2: %.2f\n", p1.distance(p2));


        System.out.printf("Distance from p2 to p3: %.2f\n", Point2D.distance(p2, p3));


        Point2D origin = new Point2D();
        System.out.println("Origin point: " + origin);
        System.out.println("Is origin at origin? " + origin.isOrigin());
    }

}
