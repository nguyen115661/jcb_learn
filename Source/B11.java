import java.util.Scanner;

public class B11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        double[] diem = new double[n];
        double tong = 0, max = 0;
        int dat = 0;

        for (int i = 0; i < diem.length; i++) {
            diem[i] = sc.nextDouble();
            tong += diem[i];
            if (diem[i] > max) {
                max = diem[i];
            }
            if (diem[i] > 5.0) {
                dat++;
            }
        }
        double tb = tong / n;

        String xepLoai;
        if (tb >= 5.0 && tb < 6.5) {
            xepLoai = "Trung bình";
        } else if (tb >= 6.5 && tb < 8.0) {
            xepLoai = "Khá";
        } else if (tb >= 8.0 && tb <= 10) {
            xepLoai = "Giỏi";
        } else{
            xepLoai = "Yếu";
        }

        System.out.printf("Điểm trung bình: %.2f%n", tb);
        System.out.println("Số SV đạt: " + dat + "/" + n);
        System.out.println("Điểm cao nhất: " + max);
        System.out.println("Xếp loại lớp: " + xepLoai);
    }
}