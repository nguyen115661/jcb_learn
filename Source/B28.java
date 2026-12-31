import java.util.*;



public class B28{
    public static boolean isValidPassword(String Password){
        boolean count = false;
        boolean lower = false;
        boolean upper = false;
        boolean digit = false;
        int len = Password.length();
        if (len >= 6 && len <=12){
            count = true;
        }
        for (char ch : Password.toCharArray()){
            if(Character.isLowerCase(ch)){
                lower = true;
            }
            else if (Character.isUpperCase(ch)){
                upper = true;
            }
            else if (Character.isDigit(ch)){
                digit = true;
            }
        }
        if (count && lower && upper && digit){
            return true;
        }
        else{
            return false;
        }
    }
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        String password = sc.nextLine();
        if (isValidPassword(password)){
            System.out.printf(" '%s' là một mật khẩu hợp lệ.", password);
        }
        else{
            System.out.printf(" '%s' là một mật khẩu không hợp lệ.", password);
        }
    }
}