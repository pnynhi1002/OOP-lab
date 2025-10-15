package Distance;

import java.util.Scanner;

public class TestDistance {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Please enter Point A (x y):");
        double x1 = scanner.nextDouble();
        double y1 = scanner.nextDouble();

        System.out.println("Please enter Point B (x y):");
        double x2 = scanner.nextDouble();
        double y2 = scanner.nextDouble();

        Point p1 = new Point(x1, y1);
        Point p2 = new Point(x2, y2);

        double distance = Distance.calculate(p1, p2);
        System.out.println("Distance between the two points: " + distance);
    }
}
