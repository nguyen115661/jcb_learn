import java.util.*;

public class B21 {
    static boolean isPrime (int n){
        if (n < 2){
            return false;
        }
        for (int i = 2; i*i <= n; i++){
            if (n % i == 0){
                return false;
            }
        }
        return true;
    }

    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        System.out.println(isPrime(x));
    }
}