package Rectangle;

public class TestRectangle {
    public static void main(String[] args) {
        java.util.Scanner sc = new java.util.Scanner(System.in);
        for (int i = 1; i <= 5; i++) {
            System.out.println("Input width: ");
            int w = sc.nextInt();
            System.out.println("Input height: ");
            int h = sc.nextInt();
            Rectangle r = new Rectangle(w, h);
        }
    }
}