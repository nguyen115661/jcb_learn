import java.util.*;

public class B25{
    public static int ucln(int a, int b){
        if (a <= 0 || b <= 0){
            return -1;
        }
        int uc = 0;
        int max = (a > b) ? a : b;
        for (int i = 1 ; i <= max; i++){
            if (a % i == 0 && b % i == 0){
                uc = i;
            }
        }
        return uc;
    }
    public static int bcnn (int a, int b){
        if (a <= 0 || b <= 0){
            return -1;
        }
        int bc = a * b / (ucln(a, b));
        return bc;
    }
    public static void main (){
        Scanner sc = new Scanner(System.in);
        int a, b;
        a = sc.nextInt();
        b = sc.nextInt();
        System.out.println(ucln(a, b));
        System.out.println(bcnn(a, b));
        
    }
}