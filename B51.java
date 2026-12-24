    import java.util.*;

    class Rectangle {
        private double length;
        private double width;

        // Ham khoi tao khong tham so
        public Rectangle() {
            length = 1.0;
            width = 1.0;
        }

        // Ham khoi tao co tham so
        public Rectangle(double length, double width) {
            if (length > 0 && length < 20) {
                this.length = length;
            }
            if (width > 0 && width < 20) {
                this.width = width;
            }

        }

        public void Setlength(double length) {
            this.length = length;
        }

        public void Setwidth(double width) {
            this.width = width;
        }

        // Ham get length
        public double Getlength() {
            return length;
        }

        // Ham get width
        public double Getwidth() {
            return width;
        }

        // Ham tinh chu vi
        public double getPerimeter() {
            return 2 * (width + length);
        }

        // Ham tinh dientich
        public double getArea() {
            return width * length;
        }
    }

    public class B51 {
        public static void main(String[] agrs) {

            Rectangle rec = new Rectangle();
            rec.Setlength(2.0);
            rec.Setwidth(3.0);
            System.out.printf("Hinh chu nhat voi kich thuoc (dai, rong):  %.2f, %.2f%n", rec.Getlength(), rec.Getwidth());
            System.out.printf("Chu vi: %.2f%n", rec.getPerimeter());
            System.out.printf("Dien tich: %.2f%n", rec.getArea());
        }
    }
    //Meomeoo