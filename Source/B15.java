import java.util.Scanner;

public class B15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();

        int soHoa = 0;
        for (int i = 0; i < s.length() - 1; i++) {
            if (Character.isUpperCase(s.charAt(i))) {
                soHoa++;
            }
        }

        String chuan = s.toLowerCase().replace(" ", "");
        String dao = "";
        for (int i = chuan.length() - 1; i >= 0; i--) {
            dao = dao + chuan.charAt(i);
        }

        System.out.println("Số chữ hoa: " + soHoa);
        System.out.println("Chuỗi chuẩn hoá: " + chuan);
        System.out.println("Chuỗi đảo ngược: " + dao);
        if (chuan.equals(dao)) {    //so sanh chuoi tuyet doi khong dung == ma dung chuoi1.equals(chuoi2)  -> dung : true | sai L false
            System.out.println("Là chuỗi đối xứng");
        } else {
            System.out.println("Không phải chuỗi đối xứng");
        }
        System.out.println("Độ dài: " + chuan.length());
    }
}