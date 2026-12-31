import java.util.*;

public class B34 {
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] tk_diem = new int[11];
        for (int i = 0; i <n; i++){
            int diem = sc.nextInt();
            tk_diem[diem]++;
        }
        System.out.println("Diem    So SV   Ti le");
        for (int i = 0; i <= 10; i++){
            float tile = (float)tk_diem[i] / n * 100;
            System.out.printf("%d   %d  %.2f%% \n",i ,tk_diem[i], tile);
        }
    }
}