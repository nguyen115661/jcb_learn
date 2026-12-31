import java.util.*;



public class B31 {

    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine();
        String[] words = line.split(" ");
        Arrays.sort(words, Comparator.reverseOrder());
        for (int i = 0; i < words.length; i++){
            System.out.printf("%s ", words[i]);
        }
    }
}