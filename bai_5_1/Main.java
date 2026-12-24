// File: bai_5_1/Main.java
// Bản chạy thử đầy đủ: gồm class Rectangle và class Main để kiểm tra 5 Test Case trong đề cương

class Rectangle {
    // Hai thuộc tính kiểu double, giá trị mặc định là 1.0
    private double length = 1.0;
    private double width = 1.0;

    // Phương thức tính chu vi
    public double getPerimeter() {
        return 2 * (length + width);
    }

    // Phương thức tính diện tích
    public double getArea() {
        return length * width;
    }

    // Phương thức gán chiều dài (chỉ gán nếu 0.0 < myLength < 20.0)
    public void setLength(double myLength) {
        if (myLength > 0.0 && myLength < 20.0) {
            length = myLength;
        }
    }

    // Phương thức lấy chiều dài
    public double getLength() {
        return length;
    }

    // Phương thức gán chiều rộng (chỉ gán nếu 0.0 < myWidth < 20.0)
    public void setWidth(double myWidth) {
        if (myWidth > 0.0 && myWidth < 20.0) {
            width = myWidth;
        }
    }

    // Phương thức lấy chiều rộng
    public double getWidth() {
        return width;
    }
}

public class Main {
    public static void main(String[] args) {
        System.out.println("=== TEST 1 ===");
        Rectangle rec1 = new Rectangle();
        rec1.setLength(2.0);
        rec1.setWidth(3.0);
        System.out.printf("Hinh chu nhat voi kich thuoc (dai, rong): %.2f, %.2f%n", rec1.getLength(), rec1.getWidth());
        System.out.printf("Chu vi: %.2f%n", rec1.getPerimeter());
        System.out.printf("Dien tich: %.2f%n", rec1.getArea());

        System.out.println("=== TEST 2 ===");
        Rectangle rec2 = new Rectangle();
        System.out.printf("Hinh chu nhat voi kich thuoc (dai, rong): %.2f, %.2f%n", rec2.getLength(), rec2.getWidth());
        System.out.printf("Chu vi: %.2f%n", rec2.getPerimeter());
        System.out.printf("Dien tich: %.2f%n", rec2.getArea());

        System.out.println("=== TEST 3 ===");
        Rectangle rec3 = new Rectangle();
        rec3.setLength(0.0);
        rec3.setWidth(20.0);
        System.out.printf("Hinh chu nhat voi kich thuoc (dai, rong): %.2f, %.2f%n", rec3.getLength(), rec3.getWidth());
        System.out.printf("Chu vi: %.2f%n", rec3.getPerimeter());
        System.out.printf("Dien tich: %.2f%n", rec3.getArea());

        System.out.println("=== TEST 4 ===");
        Rectangle rec4 = new Rectangle();
        rec4.setLength(-1.0);
        rec4.setWidth(21.0);
        System.out.printf("Hinh chu nhat voi kich thuoc (dai, rong): %.2f, %.2f%n", rec4.getLength(), rec4.getWidth());
        System.out.printf("Chu vi: %.2f%n", rec4.getPerimeter());
        System.out.printf("Dien tich: %.2f%n", rec4.getArea());

        System.out.println("=== TEST 5 ===");
        Rectangle rec5 = new Rectangle();
        rec5.setLength(5.5);
        rec5.setWidth(-10.5);
        System.out.printf("Hinh chu nhat voi kich thuoc (dai, rong): %.2f, %.2f%n", rec5.getLength(), rec5.getWidth());
        System.out.printf("Chu vi: %.2f%n", rec5.getPerimeter());
        System.out.printf("Dien tich: %.2f%n", rec5.getArea());
    }
}
