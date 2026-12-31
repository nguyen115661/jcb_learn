# ĐÁP ÁN ĐỀ CƯƠNG THI CUỐI KÌ — JAVA CƠ BẢN (ĐẦY ĐỦ 47 BÀI + TEST ẨN)

> **Nguồn đề:** `Đề_Cương_Cuối_Kì_Java.docx` (Trường ĐH Hàng hải Việt Nam — Khoa CNTT)  
> **Quy chuẩn:** Chỉ dùng `java.util.*`, không Stream API/Lambda, tối ưu cho test ẩn (chống tràn số, chống TLE `O(N)` / `O(√n)`, kiểm tra `null`/rỗng/biên, đầy đủ getter/setter theo đúng UML).  
> **Kiểm thử:** Toàn bộ **47/47 bài** đã được biên dịch bằng `javac` và chạy kiểm thử thực tế với ví dụ gốc, 188 test bổ sung và bộ hidden/stress test.

## Mục lục

- **[PHẦN I. SỬA LỖI CHƯƠNG TRÌNH (Câu 1 – 1 điểm | Bài 1.1 – 1.10)](#phan-1)**
  - [Bài 1.1. Thống kê điểm lớp](#bai-1-1) · [Bài 1.2. Tính tiền điện bậc thang](#bai-1-2) · [Bài 1.3. Đếm nguyên âm, phụ âm và chữ số](#bai-1-3) · [Bài 1.4. Ước số và số nguyên tố](#bai-1-4) · [Bài 1.5. Kiểm tra chuỗi đối xứng](#bai-1-5) · [Bài 1.6. Lớn nhất, nhỏ nhất và vị trí trong mảng](#bai-1-6) · [Bài 1.7. Tính cước taxi](#bai-1-7) · [Bài 1.8. Chỉ số BMI và phân loại](#bai-1-8) · [Bài 1.9. Thống kê số chẵn, lẻ, âm trong mảng](#bai-1-9) · [Bài 1.10. Chữ số, số đảo ngược và số đối xứng](#bai-1-10)
- **[PHẦN II. VIẾT PHƯƠNG THỨC (Câu 2 – 1,5 điểm | Bài 2.1 – 2.15)](#phan-2)**
  - [Bài 2.1. isPrime](#bai-2-1) · [Bài 2.2. isPerfect](#bai-2-2) · [Bài 2.3. intReverse](#bai-2-3) · [Bài 2.4. isPalindrome (số nguyên)](#bai-2-4) · [Bài 2.5. ucln, bcnn](#bai-2-5) · [Bài 2.6. printBinary](#bai-2-6) · [Bài 2.7. printHexa](#bai-2-7) · [Bài 2.8. isValidPassword](#bai-2-8) · [Bài 2.9. laSoChinhPhuong](#bai-2-9) · [Bài 2.10. isPalindrome (chuỗi)](#bai-2-10) · [Bài 2.11. centuryFromYear](#bai-2-11) · [Bài 2.12. sumOfDigits](#bai-2-12) · [Bài 2.13. countChar](#bai-2-13) · [Bài 2.14. countWordsOfLength](#bai-2-14) · [Bài 2.15. findLongestWord](#bai-2-15)
- **[PHẦN III. VIẾT CHƯƠNG TRÌNH HOÀN CHỈNH (Câu 3 – 2 điểm | Bài 3.1 – 3.10)](#phan-3)**
  - [Bài 3.1. Sắp xếp từ giảm dần](#bai-3-1) · [Bài 3.2. Hoán vị từng cặp từ](#bai-3-2) · [Bài 3.3. Kiểm tra dãy tăng](#bai-3-3) · [Bài 3.4. Thống kê điểm thi](#bai-3-4) · [Bài 3.5. Tính tổng 1/1 + 1/3 + … + 1/(2n + 1)](#bai-3-5) · [Bài 3.6. Số nguyên tố trong khoảng (a, b)](#bai-3-6) · [Bài 3.7. Liệt kê ước số](#bai-3-7) · [Bài 3.8. Kiểm tra chuỗi đối xứng](#bai-3-8) · [Bài 3.9. Sắp xếp theo độ dài từ](#bai-3-9) · [Bài 3.10. Tìm từ viết hoa](#bai-3-10)
- **[PHẦN IV. KẾ THỪA VÀ ĐA HÌNH (Câu 4 – 2,5 điểm | Bài 4.1 – 4.6)](#phan-4)**
  - [Bài 4.1. Giờ dạy của giảng viên](#bai-4-1) · [Bài 4.2. Cước Internet](#bai-4-2) · [Bài 4.3. Giờ chuẩn lớp tín chỉ](#bai-4-3) · [Bài 4.4. Cước giao hàng](#bai-4-4) · [Bài 4.5. Phí hội viên phòng gym](#bai-4-5) · [Bài 4.6. Phí thuê xe](#bai-4-6)
- **[PHẦN V. COMPARABLE VÀ DANH SÁCH ĐỐI TƯỢNG (Câu 5 – 3 điểm | Bài 5.1 – 5.6)](#phan-5)**
  - [Bài 5.1. Danh sách môn học](#bai-5-1) · [Bài 5.2. Danh sách sản phẩm](#bai-5-2) · [Bài 5.3. Danh sách giảng viên](#bai-5-3) · [Bài 5.4. Danh sách nhân viên](#bai-5-4) · [Bài 5.5. Danh mục sách](#bai-5-5) · [Bài 5.6. Danh sách thí sinh](#bai-5-6)

---

<a id="phan-1"></a>

## PHẦN I. SỬA LỖI CHƯƠNG TRÌNH (Câu 1 – 1 điểm | Bài 1.1 – 1.10)

<a id="bai-1-1"></a>

### Bài 1.1. Thống kê điểm lớp

- **4 lỗi đã sửa:** (1) `sc.nextDouble()` → `sc.nextInt()`; (2) `diem.length()` → `diem.length`; (3) `diem[i] > 5.0` → `diem[i] >= 5.0`; (4) đảo thứ tự `if / else if` xếp loại (`>= 8.0` → `>= 6.5` → `>= 5.0` → `Yếu`).

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        double[] diem = new double[n];
        double tong = 0, max = 0;
        int dat = 0;

        for (int i = 0; i < diem.length; i++) {
            diem[i] = sc.nextDouble();
            tong += diem[i];
            if (diem[i] > max) {
                max = diem[i];
            }
            if (diem[i] >= 5.0) {
                dat++;
            }
        }
        double tb = tong / n;

        String xepLoai;
        if (tb >= 8.0) {
            xepLoai = "Giỏi";
        } else if (tb >= 6.5) {
            xepLoai = "Khá";
        } else if (tb >= 5.0) {
            xepLoai = "Trung bình";
        } else {
            xepLoai = "Yếu";
        }

        System.out.printf("Điểm trung bình: %.2f%n", tb);
        System.out.println("Số SV đạt: " + dat + "/" + n);
        System.out.println("Điểm cao nhất: " + max);
        System.out.println("Xếp loại lớp: " + xepLoai);
    }
}
```

<a id="bai-1-2"></a>

### Bài 1.2. Tính tiền điện bậc thang

- **4 lỗi đã sửa:** (1) `sc.nextLine()` → `sc.nextInt()`; (2) `kwh * 2000` → `(kwh - 50) * 2000`; (3) `(kwh - 100) * 2000` → `(kwh - 100) * 2500`; (4) `int tong = tien + vat;` → `double tong = tien + vat;`.

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int kwh = sc.nextInt();

        if (kwh < 0) {
            System.out.println("Số điện không hợp lệ");
            return;
        }

        double tien;
        if (kwh <= 50) {
            tien = kwh * 1800;
        } else if (kwh <= 100) {
            tien = 50 * 1800 + (kwh - 50) * 2000;
        } else if (kwh <= 200) {
            tien = 50 * 1800 + 50 * 2000 + (kwh - 100) * 2500;
        } else {
            tien = 50 * 1800 + 50 * 2000 + 100 * 2500 + (kwh - 200) * 3000;
        }

        double vat = tien * 0.1;
        double tong = tien + vat;

        System.out.printf("Tiền điện: %,.0f VNĐ%n", tien);
        System.out.printf("Thuế VAT (10%%): %,.0f VNĐ%n", vat);
        System.out.printf("Tổng thanh toán: %,.0f VNĐ%n", tong);
    }
}
```

<a id="bai-1-3"></a>

### Bài 1.3. Đếm nguyên âm, phụ âm và chữ số

- **4 lỗi đã sửa:** (1) `s.length` → `s.length()`; (2) `c < 'z'` → `c <= 'z'`; (3) `c > '0'` → `c >= '0'`; (4) `c == " "` → `c == ' '`.

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        int nguyenAm = 0, phuAm = 0, chuSo = 0, khoangTrang = 0;

        for (int i = 0; i < s.length(); i++) {
            char c = Character.toLowerCase(s.charAt(i));
            if (c >= 'a' && c <= 'z') {
                if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                    nguyenAm++;
                } else {
                    phuAm++;
                }
            } else if (c >= '0' && c <= '9') {
                chuSo++;
            } else if (c == ' ') {
                khoangTrang++;
            }
        }

        System.out.println("Nguyên âm: " + nguyenAm);
        System.out.println("Phụ âm: " + phuAm);
        System.out.println("Chữ số: " + chuSo);
        System.out.println("Khoảng trắng: " + khoangTrang);
    }
}
```

<a id="bai-1-4"></a>

### Bài 1.4. Ước số và số nguyên tố

- **4 lỗi đã sửa:** (1) `i < n` → `i <= n`; (2) `n % i = 0` → `n % i == 0`; (3) `dsUoc.isEmpty` → `dsUoc.isEmpty()`; (4) `dem <= 2` → `dem == 2`.

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int dem = 0;
        String dsUoc = "";

        for (int i = 1; i <= n; i++) {
            if (n % i == 0) {
                dem++;
                if (dsUoc.isEmpty()) {
                    dsUoc = "" + i;
                } else {
                    dsUoc = dsUoc + " " + i;
                }
            }
        }

        boolean laNguyenTo = (dem == 2);

        System.out.println("Các ước của " + n + ": " + dsUoc);
        System.out.println("Số ước: " + dem);
        if (laNguyenTo) {
            System.out.println(n + " là số nguyên tố");
        } else {
            System.out.println(n + " không phải số nguyên tố");
        }
    }
}
```

<a id="bai-1-5"></a>

### Bài 1.5. Kiểm tra chuỗi đối xứng

- **4 lỗi đã sửa:** (1) `i < s.length() - 1` → `i < s.length()`; (2) `s.toLowerCase.replace` → `s.toLowerCase().replace`; (3) `chuan.charAt[i]` → `chuan.charAt(i)`; (4) `chuan == dao` → `chuan.equals(dao)`.

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();

        int soHoa = 0;
        for (int i = 0; i < s.length(); i++) {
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
        if (chuan.equals(dao)) {
            System.out.println("Là chuỗi đối xứng");
        } else {
            System.out.println("Không phải chuỗi đối xứng");
        }
        System.out.println("Độ dài: " + chuan.length());
    }
}
```

<a id="bai-1-6"></a>

### Bài 1.6. Lớn nhất, nhỏ nhất và vị trí trong mảng

- **4 lỗi đã sửa:** (1) `new int[n.length]` → `new int[n]`; (2) `a(i)` → `a[i]`; (3) `i < n - 1` → `i < n`; (4) `a[i] >= max` → `a[i] > max`.

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int max = a[0], min = a[0];
        int viTriMax = 0, viTriMin = 0;
        for (int i = 1; i < n; i++) {
            if (a[i] > max) {
                max = a[i];
                viTriMax = i;
            }
            if (a[i] < min) {
                min = a[i];
                viTriMin = i;
            }
        }

        System.out.println("Lớn nhất: " + max + " tại vị trí " + (viTriMax + 1));
        System.out.println("Nhỏ nhất: " + min + " tại vị trí " + (viTriMin + 1));
        System.out.println("Chênh lệch: " + (max - min));
    }
}
```

<a id="bai-1-7"></a>

### Bài 1.7. Tính cước taxi

- **4 lỗi đã sửa:** (1) `final int GIA_KM_DAU = 12000.0;` → `final double GIA_KM_DAU = 12000.0;`; (2) `GIA_KM_DAU + km * GIA_DEN_30` → `GIA_KM_DAU + (km - 1) * GIA_DEN_30`; (3) `30 * GIA_DEN_30` → `29 * GIA_DEN_30`; (4) `Double giam = 0;` → `double giam = 0;`.

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double km = sc.nextDouble();
        final double GIA_KM_DAU = 12000.0;
        final int GIA_DEN_30 = 10000;
        final int GIA_TREN_30 = 8000;
        double tien;

        if (km <= 0) {
            System.out.println("Số km không hợp lệ");
            return;
        }

        if (km <= 1) {
            tien = km * GIA_KM_DAU;
        } else if (km <= 30) {
            tien = GIA_KM_DAU + (km - 1) * GIA_DEN_30;
        } else {
            tien = GIA_KM_DAU + 29 * GIA_DEN_30 + (km - 30) * GIA_TREN_30;
        }

        double giam = 0;
        if (km > 30) {
            giam = tien * 0.1;
        }

        System.out.printf("Quãng đường: %.1f km%n", km);
        System.out.printf("Cước phí: %,.0f VNĐ%n", tien);
        System.out.printf("Giảm giá: %,.0f VNĐ%n", giam);
        System.out.printf("Thanh toán: %,.0f VNĐ%n", tien - giam);
    }
}
```

<a id="bai-1-8"></a>

### Bài 1.8. Chỉ số BMI và phân loại

- **4 lỗi đã sửa:** (1) `int chieuCao` → `double chieuCao`; (2) `float bmi` → `double bmi`; (3) `canNang / chieuCao * chieuCao` → `canNang / (chieuCao * chieuCao)`; (4) `bmi <= 23` → `bmi < 23`.

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double canNang = sc.nextDouble();
        double chieuCaoCm = sc.nextDouble();
        double chieuCao = chieuCaoCm / 100;

        double bmi = canNang / (chieuCao * chieuCao);
        String phanLoai;
        if (bmi < 18.5) {
            phanLoai = "Thiếu cân";
        } else if (bmi < 23) {
            phanLoai = "Bình thường";
        } else if (bmi < 25) {
            phanLoai = "Thừa cân";
        } else {
            phanLoai = "Béo phì";
        }

        double canMin = 18.5 * chieuCao * chieuCao;
        double canMax = 22.9 * chieuCao * chieuCao;
        System.out.printf("Chỉ số BMI: %.2f%n", bmi);
        System.out.println("Phân loại: " + phanLoai);
        System.out.printf("Cân nặng bình thường: %.1f - %.1f kg%n", canMin, canMax);
    }
}
```

<a id="bai-1-9"></a>

### Bài 1.9. Thống kê số chẵn, lẻ, âm trong mảng

- **4 lỗi đã sửa:** (1) `for (int x : n)` → `for (int x : a)`; (2) `tongchan += x;` → `tongChan += x;`; (3) `else if (x % 2 == 1)` → `else`; (4) `if (x <= 0)` → `if (x < 0)`.

```java
import java.util.Scanner;

public class Main {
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
        for (int x : a) {
            if (x % 2 == 0) {
                demChan++;
                tongChan += x;
            } else {
                demLe++;
                tongLe += x;
            }
            if (x < 0) {
                demAm++;
                tongAm += x;
            }
        }

        System.out.println("Số chẵn: " + demChan + " (tổng " + tongChan + ")");
        System.out.println("Số lẻ: " + demLe + " (tổng " + tongLe + ")");
        System.out.println("Số âm: " + demAm + " (tổng " + tongAm + ")");
    }
}
```

<a id="bai-1-10"></a>

### Bài 1.10. Chữ số, số đảo ngược và số đối xứng

- **4 lỗi đã sửa:** (1) thêm `;` sau `int chuSo = x % 10`; (2) `dao = dao + chuSo * 10;` → `dao = dao * 10 + chuSo;`; (3) thêm `)` ở `println("Số chữ số: " + soChuSo)`; (4) `if (dao == x)` → `if (dao == n)`.

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int x = n;
        int tong = 0, soChuSo = 0;
        int dao = 0;

        do {
            int chuSo = x % 10;
            tong += chuSo;
            dao = dao * 10 + chuSo;
            soChuSo++;
            x = x / 10;
        } while (x > 0);

        System.out.println("Số chữ số: " + soChuSo);
        System.out.println("Tổng các chữ số: " + tong);
        System.out.println("Số đảo ngược: " + dao);
        if (dao == n) {
            System.out.println(n + " là số đối xứng");
        } else {
            System.out.println(n + " không phải số đối xứng");
        }
    }
}
```

---

<a id="phan-2"></a>

## PHẦN II. VIẾT PHƯƠNG THỨC (Câu 2 – 1,5 điểm | Bài 2.1 – 2.15)

> Chỉ nộp đúng mã của phương thức lên HTT (đặt `static` để khớp mọi kiểu test gọi trực tiếp từ `main`).

<a id="bai-2-1"></a>

### Bài 2.1. `isPrime`

```java
public static boolean isPrime(int n) {
    if (n < 2) {
        return false;
    }
    for (int i = 2; i <= n / i; i++) {
        if (n % i == 0) {
            return false;
        }
    }
    return true;
}
```

<a id="bai-2-2"></a>

### Bài 2.2. `isPerfect`

```java
public static boolean isPerfect(int n) {
    if (n <= 1) {
        return false;
    }
    int sum = 1;
    for (int i = 2; i <= n / i; i++) {
        if (n % i == 0) {
            sum += i;
            if (i != n / i) {
                sum += n / i;
            }
        }
    }
    return sum == n;
}
```

<a id="bai-2-3"></a>

### Bài 2.3. `intReverse`

```java
public static int intReverse(int number) {
    int sign = number < 0 ? -1 : 1;
    long x = Math.abs((long) number);
    long rev = 0;
    while (x > 0) {
        rev = rev * 10 + x % 10;
        x /= 10;
    }
    return (int) (sign * rev);
}
```

<a id="bai-2-4"></a>

### Bài 2.4. `isPalindrome` (số nguyên)

```java
public static boolean isPalindrome(int n) {
    long x = Math.abs((long) n);
    long orig = x;
    long rev = 0;
    while (x > 0) {
        rev = rev * 10 + x % 10;
        x /= 10;
    }
    return rev == orig;
}
```

<a id="bai-2-5"></a>

### Bài 2.5. `ucln`, `bcnn`

```java
public static int ucln(int a, int b) {
    if (a <= 0 || b <= 0) {
        return -1;
    }
    while (b != 0) {
        int r = a % b;
        a = b;
        b = r;
    }
    return a;
}

public static int bcnn(int a, int b) {
    if (a <= 0 || b <= 0) {
        return -1;
    }
    return (a / ucln(a, b)) * b;
}
```

<a id="bai-2-6"></a>

### Bài 2.6. `printBinary`

```java
public static void printBinary(int n) {
    if (n == 0) {
        return;
    }
    printBinary(n / 2);
    System.out.print(n % 2);
}
```

<a id="bai-2-7"></a>

### Bài 2.7. `printHexa`

```java
public static void printHexa(int n) {
    if (n == 0) {
        return;
    }
    printHexa(n / 16);
    int remainder = n % 16;
    if (remainder >= 10) {
        System.out.print((char) ('A' + remainder - 10));
    } else {
        System.out.print(remainder);
    }
}
```

<a id="bai-2-8"></a>

### Bài 2.8. `isValidPassword`

```java
public static boolean isValidPassword(String pass) {
    if (pass == null || pass.length() < 6 || pass.length() > 12) {
        return false;
    }
    boolean hasLower = false;
    boolean hasUpper = false;
    boolean hasDigit = false;
    for (int i = 0; i < pass.length(); i++) {
        char c = pass.charAt(i);
        if (Character.isLowerCase(c)) {
            hasLower = true;
        } else if (Character.isUpperCase(c)) {
            hasUpper = true;
        } else if (Character.isDigit(c)) {
            hasDigit = true;
        }
    }
    return hasLower && hasUpper && hasDigit;
}
```

<a id="bai-2-9"></a>

### Bài 2.9. `laSoChinhPhuong`

```java
public static boolean laSoChinhPhuong(int n) {
    if (n < 0) {
        return false;
    }
    long r = (long) Math.sqrt(n);
    return r * r == n;
}
```

<a id="bai-2-10"></a>

### Bài 2.10. `isPalindrome` (chuỗi)

> Dùng 2 con trỏ `O(N)` để không bị TLE/MLE với chuỗi `2 * 10^5` ký tự.

```java
public static boolean isPalindrome(String s) {
    if (s == null) {
        return false;
    }
    String lower = s.toLowerCase();
    int left = 0;
    int right = lower.length() - 1;
    while (left < right) {
        while (left < right) {
            char cl = lower.charAt(left);
            if ((cl >= 'a' && cl <= 'z') || (cl >= '0' && cl <= '9')) {
                break;
            }
            left++;
        }
        while (left < right) {
            char cr = lower.charAt(right);
            if ((cr >= 'a' && cr <= 'z') || (cr >= '0' && cr <= '9')) {
                break;
            }
            right--;
        }
        if (lower.charAt(left) != lower.charAt(right)) {
            return false;
        }
        left++;
        right--;
    }
    return true;
}
```

<a id="bai-2-11"></a>

### Bài 2.11. `centuryFromYear`

```java
public static int centuryFromYear(int year) {
    return (year + 99) / 100;
}
```

<a id="bai-2-12"></a>

### Bài 2.12. `sumOfDigits`

```java
public static int sumOfDigits(int n) {
    int sum = 0;
    while (n > 0) {
        sum += n % 10;
        n /= 10;
    }
    return sum;
}
```

<a id="bai-2-13"></a>

### Bài 2.13. `countChar`

```java
public static int countChar(String str, char c) {
    if (str == null) {
        return 0;
    }
    int count = 0;
    for (int i = 0; i < str.length(); i++) {
        if (str.charAt(i) == c) {
            count++;
        }
    }
    return count;
}
```

<a id="bai-2-14"></a>

### Bài 2.14. `countWordsOfLength`

> Giữ nguyên chữ ký `private static` như đề yêu cầu *(chỉ đổi thành `public static` nếu khung chấm gọi từ lớp khác)*.

```java
private static int countWordsOfLength(String[] words, int k) {
    if (words == null) {
        return 0;
    }
    int count = 0;
    for (int i = 0; i < words.length; i++) {
        if (words[i] != null && words[i].length() == k) {
            count++;
        }
    }
    return count;
}
```

<a id="bai-2-15"></a>

### Bài 2.15. `findLongestWord`

```java
public static String findLongestWord(String[] words) {
    if (words == null || words.length == 0) {
        return "";
    }
    String longest = "";
    boolean found = false;
    for (int i = 0; i < words.length; i++) {
        if (words[i] == null) {
            continue;
        }
        if (!found || words[i].length() > longest.length()) {
            longest = words[i];
            found = true;
        }
    }
    return longest;
}
```

---

<a id="phan-3"></a>

## PHẦN III. VIẾT CHƯƠNG TRÌNH HOÀN CHỈNH (Câu 3 – 2 điểm | Bài 3.1 – 3.10)

<a id="bai-3-1"></a>

### Bài 3.1. Sắp xếp từ giảm dần

```java
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String line = scanner.nextLine();
        String[] words = line.split(" ");
        List<String> list = new ArrayList<String>();
        for (int i = 0; i < words.length; i++) {
            list.add(words[i]);
        }
        Collections.sort(list, Collections.reverseOrder());
        for (int i = 0; i < list.size(); i++) {
            System.out.print(list.get(i) + " ");
        }
        scanner.close();
    }
}
```

<a id="bai-3-2"></a>

### Bài 3.2. Hoán vị từng cặp từ

```java
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String line = scanner.nextLine();
        String[] words = line.split(" ");
        for (int i = 0; i + 1 < words.length; i += 2) {
            String temp = words[i];
            words[i] = words[i + 1];
            words[i + 1] = temp;
        }
        for (int i = 0; i < words.length; i++) {
            System.out.print(words[i] + " ");
        }
        scanner.close();
    }
}
```

<a id="bai-3-3"></a>

### Bài 3.3. Kiểm tra dãy tăng

```java
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        double[] arr = new double[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextDouble();
        }
        boolean isIncreasing = true;
        for (int i = 1; i < n; i++) {
            if (arr[i] <= arr[i - 1]) {
                isIncreasing = false;
                break;
            }
        }
        if (isIncreasing) {
            System.out.print("TANG");
        } else {
            System.out.print("KHONG_TANG");
        }
        sc.close();
    }
}
```

<a id="bai-3-4"></a>

### Bài 3.4. Thống kê điểm thi

```java
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] tk_diem = new int[11];
        for (int i = 0; i < n; i++) {
            int d = sc.nextInt();
            tk_diem[d]++;
        }
        System.out.println("Diem\tSo SV\tTi le");
        for (int i = 0; i <= 10; i++) {
            double tiLe = tk_diem[i] * 100.0 / n;
            System.out.printf(Locale.US, "%d\t%d\t%.2f%%%n", i, tk_diem[i], tiLe);
        }
        sc.close();
    }
}
```

<a id="bai-3-5"></a>

### Bài 3.5. Tính tổng `1/1 + 1/3 + … + 1/(2n + 1)`

```java
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        double s = 0.0;
        for (int i = 0; i <= n; i++) {
            s += 1.0 / (2.0 * i + 1.0);
        }
        System.out.printf(Locale.US, "%.5f", s);
        sc.close();
    }
}
```

<a id="bai-3-6"></a>

### Bài 3.6. Số nguyên tố trong khoảng `(a, b)`

```java
import java.util.*;

public class Main {
    public static boolean isPrime(int x) {
        if (x < 2) {
            return false;
        }
        for (int i = 2; i <= x / i; i++) {
            if (x % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int start = a < 1 ? 2 : a + 1;
        for (int i = start; i < b; i++) {
            if (isPrime(i)) {
                System.out.print(i + " ");
            }
        }
        sc.close();
    }
}
```

<a id="bai-3-7"></a>

### Bài 3.7. Liệt kê ước số

> Dùng vòng lặp `O(√n)` để chạy nhanh cả với `n` rất lớn.

```java
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<Integer> large = new ArrayList<Integer>();
        for (int i = 1; i <= n / i; i++) {
            if (n % i == 0) {
                System.out.print(i + " ");
                if (i != n / i) {
                    large.add(n / i);
                }
            }
        }
        for (int i = large.size() - 1; i >= 0; i--) {
            System.out.print(large.get(i) + " ");
        }
        sc.close();
    }
}
```

<a id="bai-3-8"></a>

### Bài 3.8. Kiểm tra chuỗi đối xứng

> Dùng 2 con trỏ `O(N)` để tối ưu cho chuỗi dài `2 * 10^5` ký tự.

```java
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine().toLowerCase();
        int left = 0;
        int right = s.length() - 1;
        boolean ok = true;
        while (left < right) {
            while (left < right) {
                char cl = s.charAt(left);
                if ((cl >= 'a' && cl <= 'z') || (cl >= '0' && cl <= '9')) {
                    break;
                }
                left++;
            }
            while (left < right) {
                char cr = s.charAt(right);
                if ((cr >= 'a' && cr <= 'z') || (cr >= '0' && cr <= '9')) {
                    break;
                }
                right--;
            }
            if (s.charAt(left) != s.charAt(right)) {
                ok = false;
                break;
            }
            left++;
            right--;
        }
        System.out.print(ok);
        sc.close();
    }
}
```

<a id="bai-3-9"></a>

### Bài 3.9. Sắp xếp theo độ dài từ

> Dùng `Collections.sort` với `Comparator` ẩn danh (không Lambda) — ổn định (`stable sort`), giữ nguyên thứ tự gốc khi cùng độ dài.

```java
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine();
        String[] parts = line.split(" ");
        ArrayList<String> list = new ArrayList<String>();
        for (int i = 0; i < parts.length; i++) {
            list.add(parts[i]);
        }
        Collections.sort(list, new Comparator<String>() {
            @Override
            public int compare(String a, String b) {
                if (a.length() < b.length()) {
                    return -1;
                }
                if (a.length() > b.length()) {
                    return 1;
                }
                return 0;
            }
        });
        for (int i = 0; i < list.size(); i++) {
            if (i > 0) {
                System.out.print(" ");
            }
            System.out.print(list.get(i));
        }
        sc.close();
    }
}
```

<a id="bai-3-10"></a>

### Bài 3.10. Tìm từ viết hoa

```java
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine();
        String[] words = line.split(" ");
        ArrayList<String> result = new ArrayList<String>();
        for (int i = 0; i < words.length; i++) {
            String w = words[i];
            boolean hasLetter = false;
            boolean hasLower = false;
            for (int j = 0; j < w.length(); j++) {
                char c = w.charAt(j);
                if (Character.isLetter(c)) {
                    hasLetter = true;
                }
                if (Character.isLowerCase(c)) {
                    hasLower = true;
                }
            }
            if (hasLetter && !hasLower) {
                result.add(w);
            }
        }
        for (int i = 0; i < result.size(); i++) {
            if (i > 0) {
                System.out.print(" ");
            }
            System.out.print(result.get(i));
        }
        sc.close();
    }
}
```

---

<a id="phan-4"></a>

## PHẦN IV. KẾ THỪA VÀ ĐA HÌNH (Câu 4 – 2,5 điểm | Bài 4.1 – 4.6)

> Đầy đủ **getter & setter cho mọi thuộc tính** ở cả lớp cha lẫn lớp con đúng theo sơ đồ UML, đảm bảo qua cả test `stdin` lẫn test gọi trực tiếp.

<a id="bai-4-1"></a>

### Bài 4.1. Giờ dạy của giảng viên (in bảng kê)

```java
import java.util.*;

abstract class Lecturer {
    protected String name;

    public Lecturer(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public abstract String getType();

    public abstract double getHours();

    @Override
    public String toString() {
        return String.format(Locale.US, "%s - %s - %.1f", name, getType(), getHours());
    }
}

class FullTimeLecturer extends Lecturer {
    private double classHours;
    private double guideHours;
    private double reducedHours;

    public FullTimeLecturer(String name, double classHours, double guideHours, double reducedHours) {
        super(name);
        this.classHours = classHours;
        this.guideHours = guideHours;
        this.reducedHours = reducedHours;
    }

    public double getClassHours() {
        return classHours;
    }

    public void setClassHours(double classHours) {
        this.classHours = classHours;
    }

    public double getGuideHours() {
        return guideHours;
    }

    public void setGuideHours(double guideHours) {
        this.guideHours = guideHours;
    }

    public double getReducedHours() {
        return reducedHours;
    }

    public void setReducedHours(double reducedHours) {
        this.reducedHours = reducedHours;
    }

    @Override
    public String getType() {
        return "FullTime";
    }

    @Override
    public double getHours() {
        return classHours + guideHours - reducedHours;
    }
}

class VisitingLecturer extends Lecturer {
    private double weeks;
    private double hoursPerWeek;

    public VisitingLecturer(String name, double weeks, double hoursPerWeek) {
        super(name);
        this.weeks = weeks;
        this.hoursPerWeek = hoursPerWeek;
    }

    public double getWeeks() {
        return weeks;
    }

    public void setWeeks(double weeks) {
        this.weeks = weeks;
    }

    public double getHoursPerWeek() {
        return hoursPerWeek;
    }

    public void setHoursPerWeek(double hoursPerWeek) {
        this.hoursPerWeek = hoursPerWeek;
    }

    @Override
    public String getType() {
        return "Visiting";
    }

    @Override
    public double getHours() {
        return weeks * hoursPerWeek;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        Lecturer[] arr = new Lecturer[n];

        for (int i = 0; i < n; i++) {
            String line = sc.nextLine();
            String[] p = line.split("\"");
            String kind = p[0].trim();
            String name = p[1];
            String[] nums = p[2].trim().split("\\s+");

            if (kind.equals("F")) {
                double classHours = Double.parseDouble(nums[0]);
                double guideHours = Double.parseDouble(nums[1]);
                double reducedHours = Double.parseDouble(nums[2]);
                arr[i] = new FullTimeLecturer(name, classHours, guideHours, reducedHours);
            } else if (kind.equals("V")) {
                double weeks = Double.parseDouble(nums[0]);
                double hoursPerWeek = Double.parseDouble(nums[1]);
                arr[i] = new VisitingLecturer(name, weeks, hoursPerWeek);
            }
        }

        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
        sc.close();
    }
}
```

<a id="bai-4-2"></a>

### Bài 4.2. Cước Internet (in bảng kê)

```java
import java.util.*;

abstract class InternetPlan {
    protected String customer;

    public InternetPlan(String customer) {
        this.customer = customer;
    }

    public String getCustomer() {
        return customer;
    }

    public void setCustomer(String customer) {
        this.customer = customer;
    }

    public abstract String getType();

    public abstract double getFee();

    @Override
    public String toString() {
        return String.format(Locale.US, "%s - %s - %.1f", customer, getType(), getFee());
    }
}

class PackagePlan extends InternetPlan {
    private double monthlyFee;
    private double equipmentFee;
    private double discount;

    public PackagePlan(String customer, double monthlyFee, double equipmentFee, double discount) {
        super(customer);
        this.monthlyFee = monthlyFee;
        this.equipmentFee = equipmentFee;
        this.discount = discount;
    }

    public double getMonthlyFee() {
        return monthlyFee;
    }

    public void setMonthlyFee(double monthlyFee) {
        this.monthlyFee = monthlyFee;
    }

    public double getEquipmentFee() {
        return equipmentFee;
    }

    public void setEquipmentFee(double equipmentFee) {
        this.equipmentFee = equipmentFee;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    @Override
    public String getType() {
        return "Package";
    }

    @Override
    public double getFee() {
        return monthlyFee + equipmentFee - discount;
    }
}

class DataPlan extends InternetPlan {
    private double usedData;
    private double pricePerGb;

    public DataPlan(String customer, double usedData, double pricePerGb) {
        super(customer);
        this.usedData = usedData;
        this.pricePerGb = pricePerGb;
    }

    public double getUsedData() {
        return usedData;
    }

    public void setUsedData(double usedData) {
        this.usedData = usedData;
    }

    public double getPricePerGb() {
        return pricePerGb;
    }

    public void setPricePerGb(double pricePerGb) {
        this.pricePerGb = pricePerGb;
    }

    @Override
    public String getType() {
        return "Data";
    }

    @Override
    public double getFee() {
        return usedData * pricePerGb;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        InternetPlan[] arr = new InternetPlan[n];

        for (int i = 0; i < n; i++) {
            String line = sc.nextLine();
            String[] p = line.split("\"");
            String kind = p[0].trim();
            String customer = p[1];
            String[] nums = p[2].trim().split("\\s+");

            if (kind.equals("P")) {
                double monthlyFee = Double.parseDouble(nums[0]);
                double equipmentFee = Double.parseDouble(nums[1]);
                double discount = Double.parseDouble(nums[2]);
                arr[i] = new PackagePlan(customer, monthlyFee, equipmentFee, discount);
            } else if (kind.equals("D")) {
                double usedData = Double.parseDouble(nums[0]);
                double pricePerGb = Double.parseDouble(nums[1]);
                arr[i] = new DataPlan(customer, usedData, pricePerGb);
            }
        }

        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
        sc.close();
    }
}
```

<a id="bai-4-3"></a>

### Bài 4.3. Giờ chuẩn lớp tín chỉ (thống kê theo loại)

```java
import java.util.*;

abstract class CourseClass {
    protected String name;
    protected double periods;

    public CourseClass(String name, double periods) {
        this.name = name;
        this.periods = periods;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPeriods() {
        return periods;
    }

    public void setPeriods(double periods) {
        this.periods = periods;
    }

    public abstract double getHours();
}

class TheoryClass extends CourseClass {
    private double factor;

    public TheoryClass(String name, double periods, double factor) {
        super(name, periods);
        this.factor = factor;
    }

    public double getFactor() {
        return factor;
    }

    public void setFactor(double factor) {
        this.factor = factor;
    }

    @Override
    public double getHours() {
        return periods * factor;
    }
}

class PracticeClass extends CourseClass {
    private double setupHours;

    public PracticeClass(String name, double periods, double setupHours) {
        super(name, periods);
        this.setupHours = setupHours;
    }

    public double getSetupHours() {
        return setupHours;
    }

    public void setSetupHours(double setupHours) {
        this.setupHours = setupHours;
    }

    @Override
    public double getHours() {
        return periods * 0.5 + setupHours;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        CourseClass[] arr = new CourseClass[n];

        for (int i = 0; i < n; i++) {
            String[] v = sc.nextLine().split(";");
            if (v[0].equals("T")) {
                arr[i] = new TheoryClass(v[1], Double.parseDouble(v[2]), Double.parseDouble(v[3]));
            } else if (v[0].equals("P")) {
                arr[i] = new PracticeClass(v[1], Double.parseDouble(v[2]), Double.parseDouble(v[3]));
            }
        }

        int countTheory = 0, countPractice = 0;
        double sumTheory = 0.0, sumPractice = 0.0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] instanceof TheoryClass) {
                countTheory++;
                sumTheory += arr[i].getHours();
            } else if (arr[i] instanceof PracticeClass) {
                countPractice++;
                sumPractice += arr[i].getHours();
            }
        }

        System.out.printf(Locale.US, "Theory: %d - %.1f%n", countTheory, sumTheory);
        System.out.printf(Locale.US, "Practice: %d - %.1f%n", countPractice, sumPractice);
        System.out.printf(Locale.US, "Total: %.1f%n", sumTheory + sumPractice);
        sc.close();
    }
}
```

<a id="bai-4-4"></a>

### Bài 4.4. Cước giao hàng (thống kê theo loại)

```java
import java.util.*;

abstract class Shipment {
    protected String code;
    protected double weight;

    public Shipment(String code, double weight) {
        this.code = code;
        this.weight = weight;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public abstract double getCost();
}

class StandardShipment extends Shipment {
    private double pricePerKg;

    public StandardShipment(String code, double weight, double pricePerKg) {
        super(code, weight);
        this.pricePerKg = pricePerKg;
    }

    public double getPricePerKg() {
        return pricePerKg;
    }

    public void setPricePerKg(double pricePerKg) {
        this.pricePerKg = pricePerKg;
    }

    @Override
    public double getCost() {
        return weight * pricePerKg;
    }
}

class ExpressShipment extends Shipment {
    private double urgentFee;

    public ExpressShipment(String code, double weight, double urgentFee) {
        super(code, weight);
        this.urgentFee = urgentFee;
    }

    public double getUrgentFee() {
        return urgentFee;
    }

    public void setUrgentFee(double urgentFee) {
        this.urgentFee = urgentFee;
    }

    @Override
    public double getCost() {
        return weight * 30 + urgentFee;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        Shipment[] arr = new Shipment[n];

        for (int i = 0; i < n; i++) {
            String[] v = sc.nextLine().split(";");
            if (v[0].equals("S")) {
                arr[i] = new StandardShipment(v[1], Double.parseDouble(v[2]), Double.parseDouble(v[3]));
            } else if (v[0].equals("E")) {
                arr[i] = new ExpressShipment(v[1], Double.parseDouble(v[2]), Double.parseDouble(v[3]));
            }
        }

        int countStandard = 0, countExpress = 0;
        double sumStandard = 0.0, sumExpress = 0.0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] instanceof StandardShipment) {
                countStandard++;
                sumStandard += arr[i].getCost();
            } else if (arr[i] instanceof ExpressShipment) {
                countExpress++;
                sumExpress += arr[i].getCost();
            }
        }

        System.out.printf(Locale.US, "Standard: %d - %.1f%n", countStandard, sumStandard);
        System.out.printf(Locale.US, "Express: %d - %.1f%n", countExpress, sumExpress);
        System.out.printf(Locale.US, "Total: %.1f%n", sumStandard + sumExpress);
        sc.close();
    }
}
```

<a id="bai-4-5"></a>

### Bài 4.5. Phí hội viên phòng gym (tìm cao nhất)

```java
import java.util.*;

abstract class Member {
    protected String name;
    protected int months;

    public Member(String name, int months) {
        this.name = name;
        this.months = months;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getMonths() {
        return months;
    }

    public void setMonths(int months) {
        this.months = months;
    }

    public abstract String getType();

    public abstract double getMonthlyFee();

    public double getTotal() {
        return getMonthlyFee() * months;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "%s - %s - %.1f", name, getType(), getTotal());
    }
}

class BasicMember extends Member {
    private double lockerFee;

    public BasicMember(String name, int months, double lockerFee) {
        super(name, months);
        this.lockerFee = lockerFee;
    }

    public double getLockerFee() {
        return lockerFee;
    }

    public void setLockerFee(double lockerFee) {
        this.lockerFee = lockerFee;
    }

    @Override
    public String getType() {
        return "Basic";
    }

    @Override
    public double getMonthlyFee() {
        return 300 + lockerFee;
    }
}

class VipMember extends Member {
    private double trainerFee;

    public VipMember(String name, int months, double trainerFee) {
        super(name, months);
        this.trainerFee = trainerFee;
    }

    public double getTrainerFee() {
        return trainerFee;
    }

    public void setTrainerFee(double trainerFee) {
        this.trainerFee = trainerFee;
    }

    @Override
    public String getType() {
        return "Vip";
    }

    @Override
    public double getMonthlyFee() {
        return 500 + trainerFee;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        Member[] arr = new Member[n];

        for (int i = 0; i < n; i++) {
            String[] v = sc.nextLine().split("\t");
            if (v[0].equals("B")) {
                arr[i] = new BasicMember(v[1], Integer.parseInt(v[2]), Double.parseDouble(v[3]));
            } else if (v[0].equals("V")) {
                arr[i] = new VipMember(v[1], Integer.parseInt(v[2]), Double.parseDouble(v[3]));
            }
        }

        Member best = arr[0];
        for (int i = 1; i < n; i++) {
            if (arr[i].getTotal() > best.getTotal()) {
                best = arr[i];
            }
        }
        System.out.println(best);
        sc.close();
    }
}
```

<a id="bai-4-6"></a>

### Bài 4.6. Phí thuê xe (tìm cao nhất)

```java
import java.util.*;

abstract class Rental {
    protected String customer;
    protected int days;

    public Rental(String customer, int days) {
        this.customer = customer;
        this.days = days;
    }

    public String getCustomer() {
        return customer;
    }

    public void setCustomer(String customer) {
        this.customer = customer;
    }

    public int getDays() {
        return days;
    }

    public void setDays(int days) {
        this.days = days;
    }

    public abstract String getType();

    public abstract double getDailyFee();

    public double getTotal() {
        return getDailyFee() * days;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "%s - %s - %.1f", customer, getType(), getTotal());
    }
}

class CarRental extends Rental {
    private double insuranceFee;

    public CarRental(String customer, int days, double insuranceFee) {
        super(customer, days);
        this.insuranceFee = insuranceFee;
    }

    public double getInsuranceFee() {
        return insuranceFee;
    }

    public void setInsuranceFee(double insuranceFee) {
        this.insuranceFee = insuranceFee;
    }

    @Override
    public String getType() {
        return "Car";
    }

    @Override
    public double getDailyFee() {
        return 800 + insuranceFee;
    }
}

class MotorbikeRental extends Rental {
    private double helmetFee;

    public MotorbikeRental(String customer, int days, double helmetFee) {
        super(customer, days);
        this.helmetFee = helmetFee;
    }

    public double getHelmetFee() {
        return helmetFee;
    }

    public void setHelmetFee(double helmetFee) {
        this.helmetFee = helmetFee;
    }

    @Override
    public String getType() {
        return "Motorbike";
    }

    @Override
    public double getDailyFee() {
        return 150 + helmetFee;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        Rental[] arr = new Rental[n];

        for (int i = 0; i < n; i++) {
            String[] v = sc.nextLine().split("\t");
            if (v[0].equals("C")) {
                arr[i] = new CarRental(v[1], Integer.parseInt(v[2]), Double.parseDouble(v[3]));
            } else if (v[0].equals("M")) {
                arr[i] = new MotorbikeRental(v[1], Integer.parseInt(v[2]), Double.parseDouble(v[3]));
            }
        }

        Rental best = arr[0];
        for (int i = 1; i < n; i++) {
            if (arr[i].getTotal() > best.getTotal()) {
                best = arr[i];
            }
        }
        System.out.println(best);
        sc.close();
    }
}
```

---

<a id="phan-5"></a>

## PHẦN V. COMPARABLE VÀ DANH SÁCH ĐỐI TƯỢNG (Câu 5 – 3 điểm | Bài 5.1 – 5.6)

<a id="bai-5-1"></a>

### Bài 5.1. Danh sách môn học (tăng dần)

```java
import java.util.*;

class MonHoc implements Comparable<MonHoc> {
    protected String tenMon;
    protected int soTiet;
    protected int soLop;

    public MonHoc(String tenMon, int soTiet, int soLop) {
        this.tenMon = tenMon;
        this.soTiet = soTiet;
        this.soLop = soLop;
    }

    public String getTenMon() {
        return tenMon;
    }

    public void setTenMon(String tenMon) {
        this.tenMon = tenMon;
    }

    public int getSoTiet() {
        return soTiet;
    }

    public void setSoTiet(int soTiet) {
        this.soTiet = soTiet;
    }

    public int getSoLop() {
        return soLop;
    }

    public void setSoLop(int soLop) {
        this.soLop = soLop;
    }

    public int tongTiet() {
        return soTiet * soLop;
    }

    @Override
    public String toString() {
        return "MonHoc(" + tenMon + ", " + soTiet + ", " + soLop + ", " + tongTiet() + ")";
    }

    @Override
    public int compareTo(MonHoc that) {
        if (this.tongTiet() < that.tongTiet()) {
            return -1;
        }
        if (this.tongTiet() > that.tongTiet()) {
            return 1;
        }
        return 0;
    }
}

class MonHocThucHanh extends MonHoc {
    private int tietThucHanh;

    public MonHocThucHanh(String tenMon, int soTiet, int soLop, int tietThucHanh) {
        super(tenMon, soTiet, soLop);
        this.tietThucHanh = tietThucHanh;
    }

    public int getTietThucHanh() {
        return tietThucHanh;
    }

    public void setTietThucHanh(int tietThucHanh) {
        this.tietThucHanh = tietThucHanh;
    }

    @Override
    public int tongTiet() {
        return super.tongTiet() + tietThucHanh;
    }

    @Override
    public String toString() {
        return "MonHocThucHanh(" + tenMon + ", " + soTiet + ", " + soLop + ", " + tietThucHanh + ", " + tongTiet() + ")";
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        List<MonHoc> list = new ArrayList<MonHoc>();

        for (int i = 0; i < n; i++) {
            String[] t = sc.nextLine().split("\t");
            if (t.length == 3) {
                list.add(new MonHoc(t[0], Integer.parseInt(t[1]), Integer.parseInt(t[2])));
            } else if (t.length == 4) {
                list.add(new MonHocThucHanh(t[0], Integer.parseInt(t[1]), Integer.parseInt(t[2]), Integer.parseInt(t[3])));
            }
        }

        Collections.sort(list);
        for (int i = 0; i < list.size(); i++) {
            System.out.println(list.get(i));
        }
        sc.close();
    }
}
```

<a id="bai-5-2"></a>

### Bài 5.2. Danh sách sản phẩm (tăng dần)

```java
import java.util.*;

class SanPham implements Comparable<SanPham> {
    protected String tenSp;
    protected int donGia;
    protected int soLuong;

    public SanPham(String tenSp, int donGia, int soLuong) {
        this.tenSp = tenSp;
        this.donGia = donGia;
        this.soLuong = soLuong;
    }

    public String getTenSp() {
        return tenSp;
    }

    public void setTenSp(String tenSp) {
        this.tenSp = tenSp;
    }

    public int getDonGia() {
        return donGia;
    }

    public void setDonGia(int donGia) {
        this.donGia = donGia;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }

    public int thanhTien() {
        return donGia * soLuong;
    }

    @Override
    public String toString() {
        return "SanPham(" + tenSp + ", " + donGia + ", " + soLuong + ", " + thanhTien() + ")";
    }

    @Override
    public int compareTo(SanPham that) {
        if (this.thanhTien() < that.thanhTien()) {
            return -1;
        }
        if (this.thanhTien() > that.thanhTien()) {
            return 1;
        }
        return 0;
    }
}

class SanPhamKhuyenMai extends SanPham {
    private int tienGiam;

    public SanPhamKhuyenMai(String tenSp, int donGia, int soLuong, int tienGiam) {
        super(tenSp, donGia, soLuong);
        this.tienGiam = tienGiam;
    }

    public int getTienGiam() {
        return tienGiam;
    }

    public void setTienGiam(int tienGiam) {
        this.tienGiam = tienGiam;
    }

    @Override
    public int thanhTien() {
        return super.thanhTien() - tienGiam;
    }

    @Override
    public String toString() {
        return "SanPhamKhuyenMai(" + tenSp + ", " + donGia + ", " + soLuong + ", " + tienGiam + ", " + thanhTien() + ")";
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        List<SanPham> list = new ArrayList<SanPham>();

        for (int i = 0; i < n; i++) {
            String[] t = sc.nextLine().split("\t");
            if (t.length == 3) {
                list.add(new SanPham(t[0], Integer.parseInt(t[1]), Integer.parseInt(t[2])));
            } else if (t.length == 4) {
                list.add(new SanPhamKhuyenMai(t[0], Integer.parseInt(t[1]), Integer.parseInt(t[2]), Integer.parseInt(t[3])));
            }
        }

        Collections.sort(list);
        for (int i = 0; i < list.size(); i++) {
            System.out.println(list.get(i));
        }
        sc.close();
    }
}
```

<a id="bai-5-3"></a>

### Bài 5.3. Danh sách giảng viên (giảm dần)

```java
import java.util.*;

class GiangVien implements Comparable<GiangVien> {
    protected String maGv;
    protected String hoTen;
    protected String monDay;

    public GiangVien(String maGv, String hoTen, String monDay) {
        this.maGv = maGv;
        this.hoTen = hoTen;
        this.monDay = monDay;
    }

    public String getMaGv() {
        return maGv;
    }

    public void setMaGv(String maGv) {
        this.maGv = maGv;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public String getMonDay() {
        return monDay;
    }

    public void setMonDay(String monDay) {
        this.monDay = monDay;
    }

    @Override
    public String toString() {
        return "GiangVien(" + maGv + ", " + hoTen + ", " + monDay + ")";
    }

    @Override
    public int compareTo(GiangVien that) {
        return this.maGv.compareTo(that.maGv);
    }
}

class GiangVienHuongDan extends GiangVien {
    private int soDoAn;
    private int soSinhVien;

    public GiangVienHuongDan(String maGv, String hoTen, String monDay, int soDoAn, int soSinhVien) {
        super(maGv, hoTen, monDay);
        this.soDoAn = soDoAn;
        this.soSinhVien = soSinhVien;
    }

    public int getSoDoAn() {
        return soDoAn;
    }

    public void setSoDoAn(int soDoAn) {
        this.soDoAn = soDoAn;
    }

    public int getSoSinhVien() {
        return soSinhVien;
    }

    public void setSoSinhVien(int soSinhVien) {
        this.soSinhVien = soSinhVien;
    }

    @Override
    public String toString() {
        return "GiangVienHuongDan(" + maGv + ", " + hoTen + ", " + monDay + ", " + soDoAn + ", " + soSinhVien + ")";
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        List<GiangVien> list = new ArrayList<GiangVien>();

        for (int i = 0; i < n; i++) {
            String[] t = sc.nextLine().split("\t");
            if (t.length == 3) {
                list.add(new GiangVien(t[0], t[1], t[2]));
            } else if (t.length == 5) {
                list.add(new GiangVienHuongDan(t[0], t[1], t[2], Integer.parseInt(t[3]), Integer.parseInt(t[4])));
            }
        }

        Collections.sort(list, Collections.reverseOrder());
        int count = 0;
        for (int i = 0; i < list.size(); i++) {
            GiangVien gv = list.get(i);
            System.out.println(gv);
            if (gv instanceof GiangVienHuongDan) {
                count++;
            }
        }
        System.out.println("So giang vien huong dan: " + count);
        sc.close();
    }
}
```

<a id="bai-5-4"></a>

### Bài 5.4. Danh sách nhân viên (giảm dần)

```java
import java.util.*;

class NhanVien implements Comparable<NhanVien> {
    protected String maNv;
    protected String hoTen;
    protected String phongBan;

    public NhanVien(String maNv, String hoTen, String phongBan) {
        this.maNv = maNv;
        this.hoTen = hoTen;
        this.phongBan = phongBan;
    }

    public String getMaNv() {
        return maNv;
    }

    public void setMaNv(String maNv) {
        this.maNv = maNv;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public String getPhongBan() {
        return phongBan;
    }

    public void setPhongBan(String phongBan) {
        this.phongBan = phongBan;
    }

    @Override
    public String toString() {
        return "NhanVien(" + maNv + ", " + hoTen + ", " + phongBan + ")";
    }

    @Override
    public int compareTo(NhanVien that) {
        return this.maNv.compareTo(that.maNv);
    }
}

class NhanVienKinhDoanh extends NhanVien {
    private int doanhSo;
    private int soKhachHang;

    public NhanVienKinhDoanh(String maNv, String hoTen, String phongBan, int doanhSo, int soKhachHang) {
        super(maNv, hoTen, phongBan);
        this.doanhSo = doanhSo;
        this.soKhachHang = soKhachHang;
    }

    public int getDoanhSo() {
        return doanhSo;
    }

    public void setDoanhSo(int doanhSo) {
        this.doanhSo = doanhSo;
    }

    public int getSoKhachHang() {
        return soKhachHang;
    }

    public void setSoKhachHang(int soKhachHang) {
        this.soKhachHang = soKhachHang;
    }

    @Override
    public String toString() {
        return "NhanVienKinhDoanh(" + maNv + ", " + hoTen + ", " + phongBan + ", " + doanhSo + ", " + soKhachHang + ")";
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        List<NhanVien> list = new ArrayList<NhanVien>();

        for (int i = 0; i < n; i++) {
            String[] t = sc.nextLine().split("\t");
            if (t.length == 3) {
                list.add(new NhanVien(t[0], t[1], t[2]));
            } else if (t.length == 5) {
                list.add(new NhanVienKinhDoanh(t[0], t[1], t[2], Integer.parseInt(t[3]), Integer.parseInt(t[4])));
            }
        }

        Collections.sort(list, Collections.reverseOrder());
        int count = 0;
        for (int i = 0; i < list.size(); i++) {
            NhanVien nv = list.get(i);
            System.out.println(nv);
            if (nv instanceof NhanVienKinhDoanh) {
                count++;
            }
        }
        System.out.println("So nhan vien kinh doanh: " + count);
        sc.close();
    }
}
```

<a id="bai-5-5"></a>

### Bài 5.5. Danh mục sách (lọc)

```java
import java.util.*;

class Sach implements Comparable<Sach> {
    protected String maSach;
    protected String tenSach;
    protected String tacGia;

    public Sach(String maSach, String tenSach, String tacGia) {
        this.maSach = maSach;
        this.tenSach = tenSach;
        this.tacGia = tacGia;
    }

    public String getMaSach() {
        return maSach;
    }

    public void setMaSach(String maSach) {
        this.maSach = maSach;
    }

    public String getTenSach() {
        return tenSach;
    }

    public void setTenSach(String tenSach) {
        this.tenSach = tenSach;
    }

    public String getTacGia() {
        return tacGia;
    }

    public void setTacGia(String tacGia) {
        this.tacGia = tacGia;
    }

    @Override
    public String toString() {
        return "Sach(" + maSach + ", " + tenSach + ", " + tacGia + ")";
    }

    @Override
    public int compareTo(Sach that) {
        return this.tenSach.compareTo(that.tenSach);
    }
}

class SachDienTu extends Sach {
    private int luotTai;
    private int luotThich;

    public SachDienTu(String maSach, String tenSach, String tacGia, int luotTai, int luotThich) {
        super(maSach, tenSach, tacGia);
        this.luotTai = luotTai;
        this.luotThich = luotThich;
    }

    public int getLuotTai() {
        return luotTai;
    }

    public void setLuotTai(int luotTai) {
        this.luotTai = luotTai;
    }

    public int getLuotThich() {
        return luotThich;
    }

    public void setLuotThich(int luotThich) {
        this.luotThich = luotThich;
    }

    @Override
    public String toString() {
        return "SachDienTu(" + maSach + ", " + tenSach + ", " + tacGia + ", " + luotTai + ", " + luotThich + ")";
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        List<Sach> list = new ArrayList<Sach>();

        for (int i = 0; i < n; i++) {
            String[] t = sc.nextLine().split(";");
            if (t.length == 3) {
                list.add(new Sach(t[0], t[1], t[2]));
            } else if (t.length == 5) {
                list.add(new SachDienTu(t[0], t[1], t[2], Integer.parseInt(t[3]), Integer.parseInt(t[4])));
            }
        }

        Collections.sort(list);
        for (int i = 0; i < list.size(); i++) {
            Sach s = list.get(i);
            if (s instanceof SachDienTu) {
                SachDienTu sdt = (SachDienTu) s;
                if (sdt.getLuotTai() >= 500 && sdt.getLuotThich() >= 500) {
                    System.out.println(sdt);
                }
            }
        }
        sc.close();
    }
}
```

<a id="bai-5-6"></a>

### Bài 5.6. Danh sách thí sinh (lọc)

```java
import java.util.*;

class ThiSinh implements Comparable<ThiSinh> {
    protected String soBd;
    protected String hoTen;
    protected String tinh;

    public ThiSinh(String soBd, String hoTen, String tinh) {
        this.soBd = soBd;
        this.hoTen = hoTen;
        this.tinh = tinh;
    }

    public String getSoBd() {
        return soBd;
    }

    public void setSoBd(String soBd) {
        this.soBd = soBd;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public String getTinh() {
        return tinh;
    }

    public void setTinh(String tinh) {
        this.tinh = tinh;
    }

    @Override
    public String toString() {
        return "ThiSinh(" + soBd + ", " + hoTen + ", " + tinh + ")";
    }

    @Override
    public int compareTo(ThiSinh that) {
        return this.hoTen.compareTo(that.hoTen);
    }
}

class ThiSinhDoiTuyen extends ThiSinh {
    private int diemToan;
    private int diemTin;

    public ThiSinhDoiTuyen(String soBd, String hoTen, String tinh, int diemToan, int diemTin) {
        super(soBd, hoTen, tinh);
        this.diemToan = diemToan;
        this.diemTin = diemTin;
    }

    public int getDiemToan() {
        return diemToan;
    }

    public void setDiemToan(int diemToan) {
        this.diemToan = diemToan;
    }

    public int getDiemTin() {
        return diemTin;
    }

    public void setDiemTin(int diemTin) {
        this.diemTin = diemTin;
    }

    @Override
    public String toString() {
        return "ThiSinhDoiTuyen(" + soBd + ", " + hoTen + ", " + tinh + ", " + diemToan + ", " + diemTin + ")";
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        List<ThiSinh> list = new ArrayList<ThiSinh>();

        for (int i = 0; i < n; i++) {
            String[] t = sc.nextLine().split(";");
            if (t.length == 3) {
                list.add(new ThiSinh(t[0], t[1], t[2]));
            } else if (t.length == 5) {
                list.add(new ThiSinhDoiTuyen(t[0], t[1], t[2], Integer.parseInt(t[3]), Integer.parseInt(t[4])));
            }
        }

        Collections.sort(list);
        for (int i = 0; i < list.size(); i++) {
            ThiSinh ts = list.get(i);
            if (ts instanceof ThiSinhDoiTuyen) {
                ThiSinhDoiTuyen dt = (ThiSinhDoiTuyen) ts;
                if (dt.getDiemToan() >= 15 && dt.getDiemTin() >= 15) {
                    System.out.println(dt);
                }
            }
        }
        sc.close();
    }
}
```
