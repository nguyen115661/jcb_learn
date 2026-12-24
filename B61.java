import java.util.*;

    class Rectangle {
        protected  int length;
        protected  int width;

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
        @Override
        public String toString(){
            return "Rectangle(" + length +", " + width +")";
        }
    }

    class Square extends Rectangle {
        private double diagonal;
        
        public Square (int side){
            super (side, side);
            this.diagonal = side * 1.4142;
        }

        public int getSide(){
            return length;
        }
        
        @Override
        public String toString(){
            return "Square(" + length + ")";
        }
    }


public class B61{
    public static void main (String[] args){

    }
}