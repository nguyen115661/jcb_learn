import java.util.*;




public class B27{
    
    public static void printHexa(int n){
        String ans = "";
        if (n == 0){
            return;
        }
        if (n > 0){
            printHexa(n/16);
            int remaider = n % 16;
            if (remaider < 16){

                if (remaider == 10){
                    ans += 'A';
                }

                else if (remaider == 11){
                    ans += 'B';
                }

                else if (remaider == 12){
                    ans += 'C';
                }

                else if (remaider == 13){
                    ans += 'D';
                }
                
                else if (remaider == 14){
                    ans += 'E';
                }

                else if (remaider == 15){
                    ans += 'F';
                }

                else{
                    ans += remaider;
                }
            }
        }
        System.out.print(ans);

    }
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        printHexa(n);

    }
}