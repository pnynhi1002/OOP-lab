package Triangle;

import java.util.Scanner;

public class TestTriangle {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Please enter 3 numbers for the sides of a triangle:");
        int a = scanner.nextInt();
        int b = scanner.nextInt();
        int c = scanner.nextInt();

        Triangle triangle = new Triangle(a, b, c);
        System.out.println(triangle.verify());
    }
}
