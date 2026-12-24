import java.util.*;

class Rectangle {
    protected int length;
    protected int width;

    public Rectangle() {
        length = 1;
        width = 1;
    }

    public Rectangle(int length, int width) {
        this.length = (length > 0 && length < 20) ? length : 1;
        this.width = (width > 0 && width < 20) ? width : 1;
    }

    public void Setlength(int length) {
        this.length = length;
    }

    public void Setwidth(int width) {
        this.width = width;
    }

    public double Getlength() {
        return length;
    }

    public double Getwidth() {
        return width;
    }

    public double getPerimeter() {
        return 2 * (width + length);
    }

    public double getArea() {
        return width * length;
    }

    @Override
    public String toString() {
        return "Rectangle(" + length + ", " + width + ")";
    }
}

class Square extends Rectangle {
    private double diagonal;

    public Square(int side) {
        super(side, side);
        this.diagonal = side * 1.4142;
    }

    public int getSide() {
        return length;
    }

    @Override
    public String toString() {
        return "Square(" + length + ")";
    }
}

public class B61 {
    public static void main(String[] args) {
        Rectangle r1 = new Rectangle(1, 3);
        System.out.println("Rectangle r1 = new Rectangle(1, 3);");
        System.out.println("  " + r1);
        System.out.println("  area = " + r1.getArea());
    }
}
