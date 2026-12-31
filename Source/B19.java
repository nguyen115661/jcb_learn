import java.util.Scanner;

public class B19 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int demChan = 0, tongChan = 0;
        int demLe = 0, tongLe = 0;
        int demAm = 0, tongAm = 0;
        for (int x : a) {   // foreach phai chay trong mang a
            if (x % 2 == 0) {
                demChan++;
                tongChan += x;  //tong chan la ten bien chua viet dung.
            } else if (x % 2 != 0) {    //Chia du cho 2 thi khac 0. la khong chan
                demLe++;
                tongLe += x;
            }
            if (x < 0) {    //nho hon khong thi moi la am (x < 0)
                demAm++;
                tongAm += x;
            }
        }

        System.out.println("Số chẵn: " + demChan + " (tổng " + tongChan + ")");
        System.out.println("Số lẻ: " + demLe + " (tổng " + tongLe + ")");
        System.out.println("Số âm: " + demAm + " (tổng " + tongAm + ")");
    }
}