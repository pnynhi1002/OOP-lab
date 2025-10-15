package Rectangle;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Input width: ");
        int width = sc.nextInt();

        System.out.print("Input height: ");
        int height = sc.nextInt();

        Rectangle rect = new Rectangle(width, height);
        rect.visualize();

        sc.close();
    }
}
