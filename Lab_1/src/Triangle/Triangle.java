package Triangle;

public class Triangle {
    private int x;
    private int y;
    private int z;

    public Triangle(int x, int y, int z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }

    public String verify() {
        if (x + y <= z || x + z <= y || y + z <= x) {
            return "Not Triangle";
        }

        if (x == y && y == z) {
            return "Equilateral Triangle";
        }

        if (x == y || y == z || x == z) {
            return "Isosceles Triangle";
        }

        return "Scalene Triangle";
    }
}
