import java.util.*;

public class B215 {
    public static String findLongestWord(String[] words) {
        int lenmax = -1;
        String maxString = "";
        for (int i = 0; i < words.length; i++) {
            if (words[i].length() > lenmax) {
                lenmax = words[i].length();
                maxString = words[i];
            }
        }
        return maxString;
    }

    public static void main(String[] agrs) {
        String[] words = {"", "", ""};
System.out.printf("LongestWord=%s", findLongestWord(words));
    }
}