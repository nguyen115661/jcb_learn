import java.util.*;

public class B23 {
    public static int intReverse (int x){
        int xRev = 0;
        // 321 -> 123 | 321 % 10 = 1*100 = 100 | 321 % 100 = 21 / 10 * 10| 321 / 100
        while (true){
            xRev = xRev*10 + x % 10;    //nhan hien tai len 10 lan roi cong cai so moi lai
            x /= 10;
            if (x == 0){
                break;
            }
        }
        return xRev;
    }
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        System.out.println(intReverse(x));
    }
}