# ĐỀ BÀI & BỘ TEST ÔN THI CUỐI KÌ — JAVA CƠ BẢN

> **BỘ XÂY DỰNG — TRƯỜNG ĐH HÀNG HẢI VIỆT NAM — KHOA CÔNG NGHỆ THÔNG TIN**  
> Học phần: **Java cơ bản** | Tổng cộng: **5 phần · 47 bài · 188 test bổ sung** *(không kèm đáp án / lời giải)*

## Cấu trúc đề thi

| Câu | Nội dung | Bài trong đề cương | Điểm |
| :---: | :--- | :---: | :---: |
| 1 | Sửa lỗi chương trình (mỗi bài có đúng 4 lỗi) | 1.1 – 1.10 | 1 |
| 2 | Viết phương thức | 2.1 – 2.15 | 1,5 |
| 3 | Viết chương trình hoàn chỉnh | 3.1 – 3.10 | 2 |
| 4 | Kế thừa, lớp trừu tượng, đa hình: in bảng kê, thống kê theo loại, tìm cao nhất | 4.1 – 4.6 | 2,5 |
| 5 | Comparable, kế thừa, danh sách đối tượng: tăng dần, giảm dần, lọc | 5.1 – 5.6 | 3 |
|  | Tổng | 47 bài | 10 |

Đề thi gồm 5 câu, mỗi câu 1 bài, làm và chấm tự động trên hệ thống thi (HTT).

> **Cách tính điểm:** bấm Check để biên dịch và chấm toàn bộ test (kể cả test ẩn). Đúng ở lần Check thứ 1 được tối đa 100%, lần thứ 2 tối đa 95%, lần thứ 3 tối đa 90%… (mỗi lần Check chưa đúng mất 5%). Điểm câu là điểm cao nhất trong các lần Check.

## Mục lục

- **[PHẦN I. SỬA LỖI CHƯƠNG TRÌNH (Câu 1 – 1 điểm | Bài 1.1 – 1.10)](#phan-1)**
  - [ ] [Bài 1.1. Thống kê điểm lớp](#bai-1-1)
  - [ ] [Bài 1.2. Tính tiền điện bậc thang](#bai-1-2)
  - [ ] [Bài 1.3. Đếm nguyên âm, phụ âm và chữ số](#bai-1-3)
  - [ ] [Bài 1.4. Ước số và số nguyên tố](#bai-1-4)
  - [ ] [Bài 1.5. Kiểm tra chuỗi đối xứng](#bai-1-5)
  - [ ] [Bài 1.6. Lớn nhất, nhỏ nhất và vị trí trong mảng](#bai-1-6)
  - [ ] [Bài 1.7. Tính cước taxi](#bai-1-7)
  - [ ] [Bài 1.8. Chỉ số BMI và phân loại](#bai-1-8)
  - [ ] [Bài 1.9. Thống kê số chẵn, lẻ, âm trong mảng](#bai-1-9)
  - [ ] [Bài 1.10. Chữ số, số đảo ngược và số đối xứng](#bai-1-10)
- **[PHẦN II. VIẾT PHƯƠNG THỨC (Câu 2 – 1,5 điểm | Bài 2.1 – 2.15)](#phan-2)**
  - [ ] [Bài 2.1. isPrime](#bai-2-1)
  - [ ] [Bài 2.2. isPerfect](#bai-2-2)
  - [ ] [Bài 2.3. intReverse](#bai-2-3)
  - [ ] [Bài 2.4. isPalindrome (số nguyên)](#bai-2-4)
  - [ ] [Bài 2.5. ucln, bcnn](#bai-2-5)
  - [ ] [Bài 2.6. printBinary](#bai-2-6)
  - [ ] [Bài 2.7. printHexa](#bai-2-7)
  - [ ] [Bài 2.8. isValidPassword](#bai-2-8)
  - [ ] [Bài 2.9. laSoChinhPhuong](#bai-2-9)
  - [ ] [Bài 2.10. isPalindrome (chuỗi)](#bai-2-10)
  - [ ] [Bài 2.11. centuryFromYear](#bai-2-11)
  - [ ] [Bài 2.12. sumOfDigits](#bai-2-12)
  - [ ] [Bài 2.13. countChar](#bai-2-13)
  - [ ] [Bài 2.14. countWordsOfLength](#bai-2-14)
  - [ ] [Bài 2.15. findLongestWord](#bai-2-15)
- **[PHẦN III. VIẾT CHƯƠNG TRÌNH HOÀN CHỈNH (Câu 3 – 2 điểm | Bài 3.1 – 3.10)](#phan-3)**
  - [ ] [Bài 3.1. Sắp xếp từ giảm dần](#bai-3-1)
  - [ ] [Bài 3.2. Hoán vị từng cặp từ](#bai-3-2)
  - [ ] [Bài 3.3. Kiểm tra dãy tăng](#bai-3-3)
  - [ ] [Bài 3.4. Thống kê điểm thi](#bai-3-4)
  - [ ] [Bài 3.5. Tính tổng 1/1 + 1/3 + … + 1/(2n + 1)](#bai-3-5)
  - [ ] [Bài 3.6. Số nguyên tố trong khoảng (a, b)](#bai-3-6)
  - [ ] [Bài 3.7. Liệt kê ước số](#bai-3-7)
  - [ ] [Bài 3.8. Kiểm tra chuỗi đối xứng](#bai-3-8)
  - [ ] [Bài 3.9. Sắp xếp theo độ dài từ](#bai-3-9)
  - [ ] [Bài 3.10. Tìm từ viết hoa](#bai-3-10)
- **[PHẦN IV. KẾ THỪA VÀ ĐA HÌNH (Câu 4 – 2,5 điểm | Bài 4.1 – 4.6)](#phan-4)**
  - [ ] [Bài 4.1. Giờ dạy của giảng viên (in bảng kê)](#bai-4-1)
  - [ ] [Bài 4.2. Cước Internet (in bảng kê)](#bai-4-2)
  - [ ] [Bài 4.3. Giờ chuẩn lớp tín chỉ (thống kê theo loại)](#bai-4-3)
  - [ ] [Bài 4.4. Cước giao hàng (thống kê theo loại)](#bai-4-4)
  - [ ] [Bài 4.5. Phí hội viên phòng gym (tìm cao nhất)](#bai-4-5)
  - [ ] [Bài 4.6. Phí thuê xe (tìm cao nhất)](#bai-4-6)
- **[PHẦN V. COMPARABLE VÀ DANH SÁCH ĐỐI TƯỢNG (Câu 5 – 3 điểm | Bài 5.1 – 5.6)](#phan-5)**
  - [ ] [Bài 5.1. Danh sách môn học (tăng dần)](#bai-5-1)
  - [ ] [Bài 5.2. Danh sách sản phẩm (tăng dần)](#bai-5-2)
  - [ ] [Bài 5.3. Danh sách giảng viên (giảm dần)](#bai-5-3)
  - [ ] [Bài 5.4. Danh sách nhân viên (giảm dần)](#bai-5-4)
  - [ ] [Bài 5.5. Danh mục sách (lọc)](#bai-5-5)
  - [ ] [Bài 5.6. Danh sách thí sinh (lọc)](#bai-5-6)

---

<a id="phan-1"></a>

## PHẦN I. SỬA LỖI CHƯƠNG TRÌNH (Câu 1 – 1 điểm | Bài 1.1 – 1.10)

Mỗi chương trình có đúng 4 lỗi, gồm cả lỗi biên dịch và lỗi logic. Hãy sửa trực tiếp trong ô trả lời để chương trình chạy đúng yêu cầu, không viết lại chương trình.

> **Quy tắc:** 1 public class chứa main, không khai báo package; chỉ dùng 1 Scanner; không in câu nhắc nhập; chỉ in kết quả đúng định dạng ví dụ.

---

<a id="bai-1-1"></a>

### Bài 1.1. Thống kê điểm lớp

Chương trình dưới đây đọc số sinh viên n và n điểm (số thực, thang 10), sau đó in: điểm trung bình của lớp (2 chữ số thập phân); số sinh viên đạt (điểm ≥ 5.0) trên tổng số; điểm cao nhất; xếp loại lớp theo điểm trung bình: Giỏi (≥ 8.0), Khá (≥ 6.5), Trung bình (≥ 5.0), Yếu (< 5.0).

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextDouble();
        double[] diem = new double[n];
        double tong = 0, max = 0;
        int dat = 0;

        for (int i = 0; i < diem.length(); i++) {
            diem[i] = sc.nextDouble();
            tong += diem[i];
            if (diem[i] > max) {
                max = diem[i];
            }
            if (diem[i] > 5.0) {
                dat++;
            }
        }
        double tb = tong / n;

        String xepLoai;
        if (tb >= 5.0) {
            xepLoai = "Trung bình";
        } else if (tb >= 6.5) {
            xepLoai = "Khá";
        } else if (tb >= 8.0) {
            xepLoai = "Giỏi";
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

**For example:**

<table>
  <thead>
    <tr>
      <th>Input</th>
      <th>Result</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td><pre><code>4
3 4 6 2</code></pre></td>
      <td><pre><code>Điểm trung bình: 3.75
Số SV đạt: 1/4
Điểm cao nhất: 6.0
Xếp loại lớp: Yếu</code></pre></td>
    </tr>
    <tr>
      <td><pre><code>3
9 8 8.5</code></pre></td>
      <td><pre><code>Điểm trung bình: 8.50
Số SV đạt: 3/3
Điểm cao nhất: 9.0
Xếp loại lớp: Giỏi</code></pre></td>
    </tr>
  </tbody>
</table>

**Bộ test bổ sung (Tự kiểm thử):**

<table>
  <thead>
    <tr>
      <th>STT</th>
      <th>Input</th>
      <th>Expected Output</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td align="center"><strong>1</strong></td>
      <td><pre><code>5
5.0 5.0 5.0 5.0 5.0</code></pre></td>
      <td><pre><code>Điểm trung bình: 5.00
Số SV đạt: 5/5
Điểm cao nhất: 5.0
Xếp loại lớp: Trung bình</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>2</strong></td>
      <td><pre><code>4
6.5 6.5 6.5 6.5</code></pre></td>
      <td><pre><code>Điểm trung bình: 6.50
Số SV đạt: 4/4
Điểm cao nhất: 6.5
Xếp loại lớp: Khá</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>3</strong></td>
      <td><pre><code>3
8.0 8.0 8.0</code></pre></td>
      <td><pre><code>Điểm trung bình: 8.00
Số SV đạt: 3/3
Điểm cao nhất: 8.0
Xếp loại lớp: Giỏi</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>4</strong></td>
      <td><pre><code>5
0 4.9 5.0 7.5 10</code></pre></td>
      <td><pre><code>Điểm trung bình: 5.48
Số SV đạt: 3/5
Điểm cao nhất: 10.0
Xếp loại lớp: Trung bình</code></pre></td>
    </tr>
  </tbody>
</table>

- [ ] Đã hoàn thành **Bài 1.1**

---

<a id="bai-1-2"></a>

### Bài 1.2. Tính tiền điện bậc thang

Chương trình dưới đây đọc số điện tiêu thụ (kWh, số nguyên) và tính tiền theo bậc: 0–50 kWh: 1.800đ/kWh; 51–100: 2.000đ/kWh; 101–200: 2.500đ/kWh; trên 200: 3.000đ/kWh. Thuế VAT 10%. In tiền điện, thuế VAT và tổng thanh toán. Nếu số điện âm, in Số điện không hợp lệ.

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int kwh = sc.nextLine();

        if (kwh < 0) {
            System.out.println("Số điện không hợp lệ");
            return;
        }

        double tien;
        if (kwh <= 50) {
            tien = kwh * 1800;
        } else if (kwh <= 100) {
            tien = 50 * 1800 + kwh * 2000;
        } else if (kwh <= 200) {
            tien = 50 * 1800 + 50 * 2000 + (kwh - 100) * 2000;
        } else {
            tien = 50 * 1800 + 50 * 2000 + 100 * 2500 + (kwh - 200) * 3000;
        }

        double vat = tien * 0.1;
        int tong = tien + vat;

        System.out.printf("Tiền điện: %,.0f VNĐ%n", tien);
        System.out.printf("Thuế VAT (10%%): %,.0f VNĐ%n", vat);
        System.out.printf("Tổng thanh toán: %,.0f VNĐ%n", tong);
    }
}
```

**For example:**

<table>
  <thead>
    <tr>
      <th>Input</th>
      <th>Result</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td><pre><code>40</code></pre></td>
      <td><pre><code>Tiền điện: 72,000 VNĐ
Thuế VAT (10%): 7,200 VNĐ
Tổng thanh toán: 79,200 VNĐ</code></pre></td>
    </tr>
    <tr>
      <td><pre><code>120</code></pre></td>
      <td><pre><code>Tiền điện: 240,000 VNĐ
Thuế VAT (10%): 24,000 VNĐ
Tổng thanh toán: 264,000 VNĐ</code></pre></td>
    </tr>
  </tbody>
</table>

**Bộ test bổ sung (Tự kiểm thử):**

<table>
  <thead>
    <tr>
      <th>STT</th>
      <th>Input</th>
      <th>Expected Output</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td align="center"><strong>1</strong></td>
      <td><pre><code>-5</code></pre></td>
      <td><pre><code>Số điện không hợp lệ</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>2</strong></td>
      <td><pre><code>0</code></pre></td>
      <td><pre><code>Tiền điện: 0 VNĐ
Thuế VAT (10%): 0 VNĐ
Tổng thanh toán: 0 VNĐ</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>3</strong></td>
      <td><pre><code>100</code></pre></td>
      <td><pre><code>Tiền điện: 190,000 VNĐ
Thuế VAT (10%): 19,000 VNĐ
Tổng thanh toán: 209,000 VNĐ</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>4</strong></td>
      <td><pre><code>250</code></pre></td>
      <td><pre><code>Tiền điện: 590,000 VNĐ
Thuế VAT (10%): 59,000 VNĐ
Tổng thanh toán: 649,000 VNĐ</code></pre></td>
    </tr>
  </tbody>
</table>

- [ ] Đã hoàn thành **Bài 1.2**

---

<a id="bai-1-3"></a>

### Bài 1.3. Đếm nguyên âm, phụ âm và chữ số

Chương trình dưới đây đọc một dòng chuỗi và đếm: số nguyên âm (a, e, i, o, u — không phân biệt hoa/thường), số phụ âm (các chữ cái a–z còn lại), số chữ số (0–9) và số khoảng trắng. Chỉ xét chữ cái tiếng Anh a–z/A–Z.

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        int nguyenAm = 0, phuAm = 0, chuSo = 0, khoangTrang = 0;

        for (int i = 0; i < s.length; i++) {
            char c = Character.toLowerCase(s.charAt(i));
            if (c >= 'a' && c < 'z') {
                if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                    nguyenAm++;
                } else {
                    phuAm++;
                }
            } else if (c > '0' && c <= '9') {
                chuSo++;
            } else if (c == " ") {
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

**For example:**

<table>
  <thead>
    <tr>
      <th>Input</th>
      <th>Result</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td><pre><code>Hello World 2026</code></pre></td>
      <td><pre><code>Nguyên âm: 3
Phụ âm: 7
Chữ số: 4
Khoảng trắng: 2</code></pre></td>
    </tr>
    <tr>
      <td><pre><code>AEIOU aeiou</code></pre></td>
      <td><pre><code>Nguyên âm: 10
Phụ âm: 0
Chữ số: 0
Khoảng trắng: 1</code></pre></td>
    </tr>
  </tbody>
</table>

**Bộ test bổ sung (Tự kiểm thử):**

<table>
  <thead>
    <tr>
      <th>STT</th>
      <th>Input</th>
      <th>Expected Output</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td align="center"><strong>1</strong></td>
      <td><pre><code>Az09!@#</code></pre></td>
      <td><pre><code>Nguyên âm: 1
Phụ âm: 1
Chữ số: 2
Khoảng trắng: 0</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>2</strong></td>
      <td><pre><code>   </code></pre></td>
      <td><pre><code>Nguyên âm: 0
Phụ âm: 0
Chữ số: 0
Khoảng trắng: 3</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>3</strong></td>
      <td><pre><code>Programming 101: Zz!</code></pre></td>
      <td><pre><code>Nguyên âm: 3
Phụ âm: 10
Chữ số: 3
Khoảng trắng: 2</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>4</strong></td>
      <td><pre><code>bcd XYZ 1234567890</code></pre></td>
      <td><pre><code>Nguyên âm: 0
Phụ âm: 6
Chữ số: 10
Khoảng trắng: 2</code></pre></td>
    </tr>
  </tbody>
</table>

- [ ] Đã hoàn thành **Bài 1.3**

---

<a id="bai-1-4"></a>

### Bài 1.4. Ước số và số nguyên tố

Chương trình dưới đây đọc số nguyên dương n, in danh sách các ước của n theo thứ tự tăng dần (cách nhau 1 dấu cách), số lượng ước, và cho biết n có phải số nguyên tố không (số nguyên tố có đúng 2 ước).

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int dem = 0;
        String dsUoc = "";

        for (int i = 1; i < n; i++) {
            if (n % i = 0) {
                dem++;
                if (dsUoc.isEmpty) {
                    dsUoc = "" + i;
                } else {
                    dsUoc = dsUoc + " " + i;
                }
            }
        }

        boolean laNguyenTo = (dem <= 2);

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

**For example:**

<table>
  <thead>
    <tr>
      <th>Input</th>
      <th>Result</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td><pre><code>12</code></pre></td>
      <td><pre><code>Các ước của 12: 1 2 3 4 6 12
Số ước: 6
12 không phải số nguyên tố</code></pre></td>
    </tr>
    <tr>
      <td><pre><code>13</code></pre></td>
      <td><pre><code>Các ước của 13: 1 13
Số ước: 2
13 là số nguyên tố</code></pre></td>
    </tr>
  </tbody>
</table>

**Bộ test bổ sung (Tự kiểm thử):**

<table>
  <thead>
    <tr>
      <th>STT</th>
      <th>Input</th>
      <th>Expected Output</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td align="center"><strong>1</strong></td>
      <td><pre><code>1</code></pre></td>
      <td><pre><code>Các ước của 1: 1
Số ước: 1
1 không phải số nguyên tố</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>2</strong></td>
      <td><pre><code>2</code></pre></td>
      <td><pre><code>Các ước của 2: 1 2
Số ước: 2
2 là số nguyên tố</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>3</strong></td>
      <td><pre><code>9</code></pre></td>
      <td><pre><code>Các ước của 9: 1 3 9
Số ước: 3
9 không phải số nguyên tố</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>4</strong></td>
      <td><pre><code>25</code></pre></td>
      <td><pre><code>Các ước của 25: 1 5 25
Số ước: 3
25 không phải số nguyên tố</code></pre></td>
    </tr>
  </tbody>
</table>

- [ ] Đã hoàn thành **Bài 1.4**

---

<a id="bai-1-5"></a>

### Bài 1.5. Kiểm tra chuỗi đối xứng

Chương trình dưới đây đọc một dòng chuỗi, đếm số chữ cái viết hoa ban đầu, chuẩn hoá chuỗi (chuyển về chữ thường và bỏ mọi dấu cách), in chuỗi chuẩn hoá, chuỗi đảo ngược, cho biết có phải chuỗi đối xứng (palindrome) không và độ dài chuỗi chuẩn hoá.

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();

        int soHoa = 0;
        for (int i = 0; i < s.length() - 1; i++) {
            if (Character.isUpperCase(s.charAt(i))) {
                soHoa++;
            }
        }

        String chuan = s.toLowerCase.replace(" ", "");
        String dao = "";
        for (int i = chuan.length() - 1; i >= 0; i--) {
            dao = dao + chuan.charAt[i];
        }

        System.out.println("Số chữ hoa: " + soHoa);
        System.out.println("Chuỗi chuẩn hoá: " + chuan);
        System.out.println("Chuỗi đảo ngược: " + dao);
        if (chuan == dao) {
            System.out.println("Là chuỗi đối xứng");
        } else {
            System.out.println("Không phải chuỗi đối xứng");
        }
        System.out.println("Độ dài: " + chuan.length());
    }
}
```

**For example:**

<table>
  <thead>
    <tr>
      <th>Input</th>
      <th>Result</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td><pre><code>Never odd or even</code></pre></td>
      <td><pre><code>Số chữ hoa: 1
Chuỗi chuẩn hoá: neveroddoreven
Chuỗi đảo ngược: neveroddoreven
Là chuỗi đối xứng
Độ dài: 14</code></pre></td>
    </tr>
    <tr>
      <td><pre><code>Java</code></pre></td>
      <td><pre><code>Số chữ hoa: 1
Chuỗi chuẩn hoá: java
Chuỗi đảo ngược: avaj
Không phải chuỗi đối xứng
Độ dài: 4</code></pre></td>
    </tr>
  </tbody>
</table>

**Bộ test bổ sung (Tự kiểm thử):**

<table>
  <thead>
    <tr>
      <th>STT</th>
      <th>Input</th>
      <th>Expected Output</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td align="center"><strong>1</strong></td>
      <td><pre><code>A</code></pre></td>
      <td><pre><code>Số chữ hoa: 1
Chuỗi chuẩn hoá: a
Chuỗi đảo ngược: a
Là chuỗi đối xứng
Độ dài: 1</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>2</strong></td>
      <td><pre><code>abcCBA</code></pre></td>
      <td><pre><code>Số chữ hoa: 3
Chuỗi chuẩn hoá: abccba
Chuỗi đảo ngược: abccba
Là chuỗi đối xứng
Độ dài: 6</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>3</strong></td>
      <td><pre><code>Was it a car or a cat I saw</code></pre></td>
      <td><pre><code>Số chữ hoa: 2
Chuỗi chuẩn hoá: wasitacaroracatisaw
Chuỗi đảo ngược: wasitacaroracatisaw
Là chuỗi đối xứng
Độ dài: 19</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>4</strong></td>
      <td><pre><code>HelloZ</code></pre></td>
      <td><pre><code>Số chữ hoa: 2
Chuỗi chuẩn hoá: helloz
Chuỗi đảo ngược: zolleh
Không phải chuỗi đối xứng
Độ dài: 6</code></pre></td>
    </tr>
  </tbody>
</table>

- [ ] Đã hoàn thành **Bài 1.5**

---

<a id="bai-1-6"></a>

### Bài 1.6. Lớn nhất, nhỏ nhất và vị trí trong mảng

Chương trình dưới đây đọc số phần tử n và n số nguyên, in giá trị lớn nhất, nhỏ nhất cùng vị trí xuất hiện đầu tiên (đánh số từ 1), và chênh lệch giữa lớn nhất và nhỏ nhất.

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n.length];
        for (int i = 0; i < n; i++) {
            a(i) = sc.nextInt();
        }

        int max = a[0], min = a[0];
        int viTriMax = 0, viTriMin = 0;
        for (int i = 1; i < n - 1; i++) {
            if (a[i] >= max) {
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

**For example:**

<table>
  <thead>
    <tr>
      <th>Input</th>
      <th>Result</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td><pre><code>4
7 1 4 10</code></pre></td>
      <td><pre><code>Lớn nhất: 10 tại vị trí 4
Nhỏ nhất: 1 tại vị trí 2
Chênh lệch: 9</code></pre></td>
    </tr>
    <tr>
      <td><pre><code>1
42</code></pre></td>
      <td><pre><code>Lớn nhất: 42 tại vị trí 1
Nhỏ nhất: 42 tại vị trí 1
Chênh lệch: 0</code></pre></td>
    </tr>
  </tbody>
</table>

**Bộ test bổ sung (Tự kiểm thử):**

<table>
  <thead>
    <tr>
      <th>STT</th>
      <th>Input</th>
      <th>Expected Output</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td align="center"><strong>1</strong></td>
      <td><pre><code>5
-10 -3 -7 -10 -3</code></pre></td>
      <td><pre><code>Lớn nhất: -3 tại vị trí 2
Nhỏ nhất: -10 tại vị trí 1
Chênh lệch: 7</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>2</strong></td>
      <td><pre><code>5
5 5 5 5 5</code></pre></td>
      <td><pre><code>Lớn nhất: 5 tại vị trí 1
Nhỏ nhất: 5 tại vị trí 1
Chênh lệch: 0</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>3</strong></td>
      <td><pre><code>6
1 9 3 9 1 4</code></pre></td>
      <td><pre><code>Lớn nhất: 9 tại vị trí 2
Nhỏ nhất: 1 tại vị trí 1
Chênh lệch: 8</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>4</strong></td>
      <td><pre><code>3
10 2 30</code></pre></td>
      <td><pre><code>Lớn nhất: 30 tại vị trí 3
Nhỏ nhất: 2 tại vị trí 2
Chênh lệch: 28</code></pre></td>
    </tr>
  </tbody>
</table>

- [ ] Đã hoàn thành **Bài 1.6**

---

<a id="bai-1-7"></a>

### Bài 1.7. Tính cước taxi

Chương trình dưới đây đọc quãng đường (km, số thực) và tính cước: km đầu tiên 12.000đ/km; từ trên 1 km đến 30 km: 10.000đ/km; trên 30 km: 8.000đ/km. Chuyến đi trên 30 km được giảm 10% tổng cước. In quãng đường, cước phí, giảm giá và số tiền thanh toán. Nếu quãng đường ≤ 0, in Số km không hợp lệ.

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double km = sc.nextDouble();
        final int GIA_KM_DAU = 12000.0;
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
            tien = GIA_KM_DAU + km * GIA_DEN_30;
        } else {
            tien = GIA_KM_DAU + 30 * GIA_DEN_30 + (km - 30) * GIA_TREN_30;
        }

        Double giam = 0;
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

**For example:**

<table>
  <thead>
    <tr>
      <th>Input</th>
      <th>Result</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td><pre><code>5</code></pre></td>
      <td><pre><code>Quãng đường: 5.0 km
Cước phí: 52,000 VNĐ
Giảm giá: 0 VNĐ
Thanh toán: 52,000 VNĐ</code></pre></td>
    </tr>
    <tr>
      <td><pre><code>0.5</code></pre></td>
      <td><pre><code>Quãng đường: 0.5 km
Cước phí: 6,000 VNĐ
Giảm giá: 0 VNĐ
Thanh toán: 6,000 VNĐ</code></pre></td>
    </tr>
  </tbody>
</table>

**Bộ test bổ sung (Tự kiểm thử):**

<table>
  <thead>
    <tr>
      <th>STT</th>
      <th>Input</th>
      <th>Expected Output</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td align="center"><strong>1</strong></td>
      <td><pre><code>0</code></pre></td>
      <td><pre><code>Số km không hợp lệ</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>2</strong></td>
      <td><pre><code>1</code></pre></td>
      <td><pre><code>Quãng đường: 1.0 km
Cước phí: 12,000 VNĐ
Giảm giá: 0 VNĐ
Thanh toán: 12,000 VNĐ</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>3</strong></td>
      <td><pre><code>30</code></pre></td>
      <td><pre><code>Quãng đường: 30.0 km
Cước phí: 302,000 VNĐ
Giảm giá: 0 VNĐ
Thanh toán: 302,000 VNĐ</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>4</strong></td>
      <td><pre><code>40</code></pre></td>
      <td><pre><code>Quãng đường: 40.0 km
Cước phí: 382,000 VNĐ
Giảm giá: 38,200 VNĐ
Thanh toán: 343,800 VNĐ</code></pre></td>
    </tr>
  </tbody>
</table>

- [ ] Đã hoàn thành **Bài 1.7**

---

<a id="bai-1-8"></a>

### Bài 1.8. Chỉ số BMI và phân loại

Chương trình dưới đây đọc cân nặng (kg) và chiều cao (cm), tính BMI = cân nặng / (chiều cao tính bằng m)² (2 chữ số thập phân), phân loại theo chuẩn châu Á: dưới 18.5 Thiếu cân; 18.5 đến dưới 23 Bình thường; 23 đến dưới 25 Thừa cân; từ 25 Béo phì. Sau đó in khoảng cân nặng bình thường (BMI 18.5 – 22.9) theo chiều cao, 1 chữ số thập phân.

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double canNang = sc.nextDouble();
        double chieuCaoCm = sc.nextDouble();
        int chieuCao = chieuCaoCm / 100;

        float bmi = canNang / chieuCao * chieuCao;
        String phanLoai;
        if (bmi < 18.5) {
            phanLoai = "Thiếu cân";
        } else if (bmi <= 23) {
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

**For example:**

<table>
  <thead>
    <tr>
      <th>Input</th>
      <th>Result</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td><pre><code>65 170</code></pre></td>
      <td><pre><code>Chỉ số BMI: 22.49
Phân loại: Bình thường
Cân nặng bình thường: 53.5 - 66.2 kg</code></pre></td>
    </tr>
    <tr>
      <td><pre><code>50 175</code></pre></td>
      <td><pre><code>Chỉ số BMI: 16.33
Phân loại: Thiếu cân
Cân nặng bình thường: 56.7 - 70.1 kg</code></pre></td>
    </tr>
  </tbody>
</table>

**Bộ test bổ sung (Tự kiểm thử):**

<table>
  <thead>
    <tr>
      <th>STT</th>
      <th>Input</th>
      <th>Expected Output</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td align="center"><strong>1</strong></td>
      <td><pre><code>90 175</code></pre></td>
      <td><pre><code>Chỉ số BMI: 29.39
Phân loại: Béo phì
Cân nặng bình thường: 56.7 - 70.1 kg</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>2</strong></td>
      <td><pre><code>70 170</code></pre></td>
      <td><pre><code>Chỉ số BMI: 24.22
Phân loại: Thừa cân
Cân nặng bình thường: 53.5 - 66.2 kg</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>3</strong></td>
      <td><pre><code>52.9 169</code></pre></td>
      <td><pre><code>Chỉ số BMI: 18.52
Phân loại: Bình thường
Cân nặng bình thường: 52.8 - 65.4 kg</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>4</strong></td>
      <td><pre><code>45 160</code></pre></td>
      <td><pre><code>Chỉ số BMI: 17.58
Phân loại: Thiếu cân
Cân nặng bình thường: 47.4 - 58.6 kg</code></pre></td>
    </tr>
  </tbody>
</table>

- [ ] Đã hoàn thành **Bài 1.8**

---

<a id="bai-1-9"></a>

### Bài 1.9. Thống kê số chẵn, lẻ, âm trong mảng

Chương trình dưới đây đọc số phần tử n và n số nguyên, đếm và tính tổng các số chẵn, các số lẻ (kể cả số âm) và các số âm (số 0 không phải số âm).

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
        for (int x : n) {
            if (x % 2 == 0) {
                demChan++;
                tongchan += x;
            } else if (x % 2 == 1) {
                demLe++;
                tongLe += x;
            }
            if (x <= 0) {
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

**For example:**

<table>
  <thead>
    <tr>
      <th>Input</th>
      <th>Result</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td><pre><code>5
1 2 3 4 5</code></pre></td>
      <td><pre><code>Số chẵn: 2 (tổng 6)
Số lẻ: 3 (tổng 9)
Số âm: 0 (tổng 0)</code></pre></td>
    </tr>
    <tr>
      <td><pre><code>3
-1 -5 -7</code></pre></td>
      <td><pre><code>Số chẵn: 0 (tổng 0)
Số lẻ: 3 (tổng -13)
Số âm: 3 (tổng -13)</code></pre></td>
    </tr>
  </tbody>
</table>

**Bộ test bổ sung (Tự kiểm thử):**

<table>
  <thead>
    <tr>
      <th>STT</th>
      <th>Input</th>
      <th>Expected Output</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td align="center"><strong>1</strong></td>
      <td><pre><code>4
0 -2 -4 6</code></pre></td>
      <td><pre><code>Số chẵn: 4 (tổng 0)
Số lẻ: 0 (tổng 0)
Số âm: 2 (tổng -6)</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>2</strong></td>
      <td><pre><code>5
-3 -2 0 1 4</code></pre></td>
      <td><pre><code>Số chẵn: 3 (tổng 2)
Số lẻ: 2 (tổng -2)
Số âm: 2 (tổng -5)</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>3</strong></td>
      <td><pre><code>1
0</code></pre></td>
      <td><pre><code>Số chẵn: 1 (tổng 0)
Số lẻ: 0 (tổng 0)
Số âm: 0 (tổng 0)</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>4</strong></td>
      <td><pre><code>4
-1 -2 -3 -4</code></pre></td>
      <td><pre><code>Số chẵn: 2 (tổng -6)
Số lẻ: 2 (tổng -4)
Số âm: 4 (tổng -10)</code></pre></td>
    </tr>
  </tbody>
</table>

- [ ] Đã hoàn thành **Bài 1.9**

---

<a id="bai-1-10"></a>

### Bài 1.10. Chữ số, số đảo ngược và số đối xứng

Chương trình dưới đây đọc số nguyên không âm n, in số chữ số, tổng các chữ số, số đảo ngược của n và cho biết n có phải số đối xứng không (số đảo ngược bằng chính nó).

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
            int chuSo = x % 10
            tong += chuSo;
            dao = dao + chuSo * 10;
            soChuSo++;
            x = x / 10;
        } while (x > 0);

        System.out.println("Số chữ số: " + soChuSo;
        System.out.println("Tổng các chữ số: " + tong);
        System.out.println("Số đảo ngược: " + dao);
        if (dao == x) {
            System.out.println(n + " là số đối xứng");
        } else {
            System.out.println(n + " không phải số đối xứng");
        }
    }
}
```

**For example:**

<table>
  <thead>
    <tr>
      <th>Input</th>
      <th>Result</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td><pre><code>1234</code></pre></td>
      <td><pre><code>Số chữ số: 4
Tổng các chữ số: 10
Số đảo ngược: 4321
1234 không phải số đối xứng</code></pre></td>
    </tr>
    <tr>
      <td><pre><code>1200</code></pre></td>
      <td><pre><code>Số chữ số: 4
Tổng các chữ số: 3
Số đảo ngược: 21
1200 không phải số đối xứng</code></pre></td>
    </tr>
  </tbody>
</table>

**Bộ test bổ sung (Tự kiểm thử):**

<table>
  <thead>
    <tr>
      <th>STT</th>
      <th>Input</th>
      <th>Expected Output</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td align="center"><strong>1</strong></td>
      <td><pre><code>0</code></pre></td>
      <td><pre><code>Số chữ số: 1
Tổng các chữ số: 0
Số đảo ngược: 0
0 là số đối xứng</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>2</strong></td>
      <td><pre><code>7</code></pre></td>
      <td><pre><code>Số chữ số: 1
Tổng các chữ số: 7
Số đảo ngược: 7
7 là số đối xứng</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>3</strong></td>
      <td><pre><code>12321</code></pre></td>
      <td><pre><code>Số chữ số: 5
Tổng các chữ số: 9
Số đảo ngược: 12321
12321 là số đối xứng</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>4</strong></td>
      <td><pre><code>100</code></pre></td>
      <td><pre><code>Số chữ số: 3
Tổng các chữ số: 1
Số đảo ngược: 1
100 không phải số đối xứng</code></pre></td>
    </tr>
  </tbody>
</table>

- [ ] Đã hoàn thành **Bài 1.10**

---

<a id="phan-2"></a>

## PHẦN II. VIẾT PHƯƠNG THỨC (Câu 2 – 1,5 điểm | Bài 2.1 – 2.15)

---

<a id="bai-2-1"></a>

### Bài 2.1. isPrime

Viết phương thức isPrime kiểm tra xem 1 số nguyên n có là số nguyên tố không. Phương thức nhận vào 1 số nguyên và trả về 1 trong 2 giá trị đúng (true) / sai (false).

Lưu ý: Chỉ nộp mã của phương thức.

**For example:**

<table>
  <thead>
    <tr>
      <th>Test</th>
      <th>Result</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td><pre><code>System.out.printf("%b\n", isPrime(-1));
System.out.printf("%b\n", isPrime(0));
System.out.printf("%b\n", isPrime(1));
System.out.printf("%b\n", isPrime(2));
System.out.printf("%b", isPrime(3));</code></pre></td>
      <td><pre><code>false
false
false
true
true</code></pre></td>
    </tr>
  </tbody>
</table>

**Bộ test bổ sung (Tự kiểm thử):**

<table>
  <thead>
    <tr>
      <th>STT</th>
      <th>Test</th>
      <th>Expected Output</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td align="center"><strong>1</strong></td>
      <td><pre><code>System.out.printf("%b", isPrime(4));</code></pre></td>
      <td><pre><code>false</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>2</strong></td>
      <td><pre><code>System.out.printf("%b", isPrime(17));</code></pre></td>
      <td><pre><code>true</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>3</strong></td>
      <td><pre><code>System.out.printf("%b", isPrime(25));</code></pre></td>
      <td><pre><code>false</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>4</strong></td>
      <td><pre><code>System.out.printf("%b", isPrime(97));</code></pre></td>
      <td><pre><code>true</code></pre></td>
    </tr>
  </tbody>
</table>

- [ ] Đã hoàn thành **Bài 2.1**

---

<a id="bai-2-2"></a>

### Bài 2.2. isPerfect

Số hoàn hảo (SHH) là một số nguyên dương có tổng tất cả các ước của nó, ngoại trừ chính nó, bằng chính nó.

Viết phương thức isPerfect kiểm tra xem 1 số nguyên n có là SHH không.

Phương thức nhận vào 1 số nguyên dương và trả về 1 trong 2 giá trị đúng (true)/sai (false).

Lưu ý: Chỉ nộp mã phương thức.

**For example:**

<table>
  <thead>
    <tr>
      <th>Test</th>
      <th>Result</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td><pre><code>System.out.printf("%d\t%b\n", 5, isPerfect(5));
System.out.printf("%d\t%b\n", 6, isPerfect(6));</code></pre></td>
      <td><pre><code>5	false
6	true</code></pre></td>
    </tr>
  </tbody>
</table>

**Bộ test bổ sung (Tự kiểm thử):**

<table>
  <thead>
    <tr>
      <th>STT</th>
      <th>Test</th>
      <th>Expected Output</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td align="center"><strong>1</strong></td>
      <td><pre><code>System.out.printf("%d\t%b", 1, isPerfect(1));</code></pre></td>
      <td><pre><code>1	false</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>2</strong></td>
      <td><pre><code>System.out.printf("%d\t%b", 28, isPerfect(28));</code></pre></td>
      <td><pre><code>28	true</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>3</strong></td>
      <td><pre><code>System.out.printf("%d\t%b", 496, isPerfect(496));</code></pre></td>
      <td><pre><code>496	true</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>4</strong></td>
      <td><pre><code>System.out.printf("%d\t%b", 12, isPerfect(12));</code></pre></td>
      <td><pre><code>12	false</code></pre></td>
    </tr>
  </tbody>
</table>

- [ ] Đã hoàn thành **Bài 2.2**

---

<a id="bai-2-3"></a>

### Bài 2.3. intReverse

Viết phương thức intReverse đảo ngược một số nguyên.

Phương thức nhận vào 1 số nguyên (number) và trả về số nguyên với các chữ số bị đảo ngược.

Vd: với number = 123, thì phương thức sẽ trả về số nguyên 321. Với number = -123, thì giá trị trả về là số nguyên -321. Với number = 120, thì giá trị trả về là số nguyên 21.

Lưu ý: Chỉ nộp mã của phương thức.

**For example:**

<table>
  <thead>
    <tr>
      <th>Test</th>
      <th>Result</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td><pre><code>int i = 123;
System.out.printf("%d\t%d\n", i, intReverse(i));

i = -123;
System.out.printf("%d\t%d\n", i, intReverse(i));

i = 120;
System.out.printf("%d\t%d\n", i, intReverse(i));</code></pre></td>
      <td><pre><code>123	321
-123	-321
120	21</code></pre></td>
    </tr>
    <tr>
      <td><pre><code>int i = 98765;
System.out.printf("%d\t%d\n", i, intReverse(i));

i = -98765;
System.out.printf("%d\t%d\n", i, intReverse(i));

i = 98765000;
System.out.printf("%d\t%d\n", i, intReverse(i));</code></pre></td>
      <td><pre><code>98765	56789
-98765	-56789
98765000	56789</code></pre></td>
    </tr>
  </tbody>
</table>

**Bộ test bổ sung (Tự kiểm thử):**

<table>
  <thead>
    <tr>
      <th>STT</th>
      <th>Test</th>
      <th>Expected Output</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td align="center"><strong>1</strong></td>
      <td><pre><code>System.out.printf("%d\t%d", 0, intReverse(0));</code></pre></td>
      <td><pre><code>0	0</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>2</strong></td>
      <td><pre><code>System.out.printf("%d\t%d", 7, intReverse(7));</code></pre></td>
      <td><pre><code>7	7</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>3</strong></td>
      <td><pre><code>System.out.printf("%d\t%d", -1200, intReverse(-1200));</code></pre></td>
      <td><pre><code>-1200	-21</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>4</strong></td>
      <td><pre><code>System.out.printf("%d\t%d", 1002003, intReverse(1002003));</code></pre></td>
      <td><pre><code>1002003	3002001</code></pre></td>
    </tr>
  </tbody>
</table>

- [ ] Đã hoàn thành **Bài 2.3**

---

<a id="bai-2-4"></a>

### Bài 2.4. isPalindrome (số nguyên)

Viết phương thức isPalindrome xác định xem một số nguyên n có đối xứng hay không. Ví dụ, số 121, -5005 là các số đối xứng.

Phương thức nhận vào một số nguyên n.

Phương thức trả về true nếu n đối xứng, ngược lại trả về false.

Lưu ý: Chỉ nộp mã của phương thức.

**For example:**

<table>
  <thead>
    <tr>
      <th>Test</th>
      <th>Result</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td><pre><code>int i = 121;
System.out.printf("%d\t%b\n", i, isPalindrome(i));
i = 122;
System.out.printf("%d\t%b\n", i, isPalindrome(i));
i = -121;
System.out.printf("%d\t%b\n", i, isPalindrome(i));</code></pre></td>
      <td><pre><code>121	true
122	false
-121	true</code></pre></td>
    </tr>
  </tbody>
</table>

**Bộ test bổ sung (Tự kiểm thử):**

<table>
  <thead>
    <tr>
      <th>STT</th>
      <th>Test</th>
      <th>Expected Output</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td align="center"><strong>1</strong></td>
      <td><pre><code>System.out.printf("%d\t%b", 0, isPalindrome(0));</code></pre></td>
      <td><pre><code>0	true</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>2</strong></td>
      <td><pre><code>System.out.printf("%d\t%b", -5005, isPalindrome(-5005));</code></pre></td>
      <td><pre><code>-5005	true</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>3</strong></td>
      <td><pre><code>System.out.printf("%d\t%b", 120, isPalindrome(120));</code></pre></td>
      <td><pre><code>120	false</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>4</strong></td>
      <td><pre><code>System.out.printf("%d\t%b", 1234321, isPalindrome(1234321));</code></pre></td>
      <td><pre><code>1234321	true</code></pre></td>
    </tr>
  </tbody>
</table>

- [ ] Đã hoàn thành **Bài 2.4**

---

<a id="bai-2-5"></a>

### Bài 2.5. ucln, bcnn

Viết phương thức ucln tính ước chung lớn nhất của 2 số nguyên.

- Nhận vào 2 số nguyên (a và b).
- Trả về 1 số nguyên dương là ước chung lớn nhất của a và b. Nếu a hoặc b <= 0, thì trả về ‑1.

Viết tiếp phương thức bcnn tính bội chung nhỏ nhất của 2 số nguyên.

- Nhận vào 2 số nguyên (a và b).
- Trả về 1 số nguyên dương là bội chung nhỏ nhất của a và b. Nếu a hoặc b <= 0, thì trả về ‑1.

Lưu ý: Chỉ nộp mã hai phương thức lên HTT.

**For example:**

<table>
  <thead>
    <tr>
      <th>Test</th>
      <th>Result</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td><pre><code>System.out.println(ucln(6, 9));
System.out.println(bcnn(6, 9));</code></pre></td>
      <td><pre><code>3
18</code></pre></td>
    </tr>
  </tbody>
</table>

**Bộ test bổ sung (Tự kiểm thử):**

<table>
  <thead>
    <tr>
      <th>STT</th>
      <th>Test</th>
      <th>Expected Output</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td align="center"><strong>1</strong></td>
      <td><pre><code>System.out.println(ucln(0, 5));
System.out.println(bcnn(0, 5));</code></pre></td>
      <td><pre><code>-1
-1</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>2</strong></td>
      <td><pre><code>System.out.println(ucln(-4, 6));
System.out.println(bcnn(-4, 6));</code></pre></td>
      <td><pre><code>-1
-1</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>3</strong></td>
      <td><pre><code>System.out.println(ucln(12, 18));
System.out.println(bcnn(12, 18));</code></pre></td>
      <td><pre><code>6
36</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>4</strong></td>
      <td><pre><code>System.out.println(ucln(7, 13));
System.out.println(bcnn(7, 13));</code></pre></td>
      <td><pre><code>1
91</code></pre></td>
    </tr>
  </tbody>
</table>

- [ ] Đã hoàn thành **Bài 2.5**

---

<a id="bai-2-6"></a>

### Bài 2.6. printBinary

Định nghĩa phương thức đệ quy printBinary in ra giá trị nhị phân tương ứng với số nguyên dương n.

Phương thức nhận vào một số nguyên dương n.

Phương thức in ra giá trị nhị phân tương ứng.

**Gợi ý giải thuật đệ quy**

```java
public static void printBinary(int n ) {
    Trường hợp suy biến (n==0) {
        Thoát khỏi phương thức;
    }
    Trường hợp tổng quát {  // n>0
        Gọi lại printBinary với tham số n/2;
        In ra phần dư của phép chia n cho 2;
    }
}
```

Lưu ý: Chỉ nộp mã của phương thức sau khi test xong.

**For example:**

<table>
  <thead>
    <tr>
      <th>Test</th>
      <th>Result</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td><pre><code>for (int i=1; i&lt;=5; i++) {
    printBinary(i);
    System.out.println();
}</code></pre></td>
      <td><pre><code>1
10
11
100
101</code></pre></td>
    </tr>
  </tbody>
</table>

**Bộ test bổ sung (Tự kiểm thử):**

<table>
  <thead>
    <tr>
      <th>STT</th>
      <th>Test</th>
      <th>Expected Output</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td align="center"><strong>1</strong></td>
      <td><pre><code>printBinary(8);</code></pre></td>
      <td><pre><code>1000</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>2</strong></td>
      <td><pre><code>printBinary(13);</code></pre></td>
      <td><pre><code>1101</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>3</strong></td>
      <td><pre><code>printBinary(31);</code></pre></td>
      <td><pre><code>11111</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>4</strong></td>
      <td><pre><code>printBinary(64);</code></pre></td>
      <td><pre><code>1000000</code></pre></td>
    </tr>
  </tbody>
</table>

- [ ] Đã hoàn thành **Bài 2.6**

---

<a id="bai-2-7"></a>

### Bài 2.7. printHexa

Định nghĩa phương thức đệ quy printHexa in ra giá trị thập lục phân tương ứng với số nguyên dương n.

- Nhận vào một số nguyên dương n.
- In ra giá trị thập lục phân tương ứng.

**Gợi ý giải thuật đệ quy:**

```java
public static void printHexa( int n ) {
    Trường hợp suy biến (n==0) {
        Thoát khỏi phương thức;
    }
    Trường hợp tổng quát (n>0) {
        Gọi lại printHexa với tham số n/16;
        Tính remainder = n % 16;
        Nếu remainder = 10..15 thì in ra 'A'..'F';
        Ngược lại, in ra remainder;
    }
}
```

**For example:**

<table>
  <thead>
    <tr>
      <th>Test</th>
      <th>Result</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td><pre><code>for (int i=1; i&lt;=16; i++) {
    printHexa(i);
    System.out.println();
}</code></pre></td>
      <td><pre><code>1
2
3
4
5
...
10</code></pre></td>
    </tr>
  </tbody>
</table>

**Bộ test bổ sung (Tự kiểm thử):**

<table>
  <thead>
    <tr>
      <th>STT</th>
      <th>Test</th>
      <th>Expected Output</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td align="center"><strong>1</strong></td>
      <td><pre><code>printHexa(10);</code></pre></td>
      <td><pre><code>A</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>2</strong></td>
      <td><pre><code>printHexa(15);</code></pre></td>
      <td><pre><code>F</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>3</strong></td>
      <td><pre><code>printHexa(255);</code></pre></td>
      <td><pre><code>FF</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>4</strong></td>
      <td><pre><code>printHexa(4095);</code></pre></td>
      <td><pre><code>FFF</code></pre></td>
    </tr>
  </tbody>
</table>

- [ ] Đã hoàn thành **Bài 2.7**

---

<a id="bai-2-8"></a>

### Bài 2.8. isValidPassword

Viết phương thức isValidPassword kiểm tra xem 1 xâu kí tự pass có phù hợp để dùng làm mật khẩu không. Phương thức nhận vào 1 xâu kí tự (String) và trả về 1 trong 2 giá trị đúng (true) / sai (false).

Mật khẩu là hợp lệ nếu nó thỏa mãn hết các tiêu chí sau:

- Độ dài mật khẩu tối thiểu là 6 và tối đa là 12.
- Có cả kí tự thường lẫn kí tự hoa.
- Chứa ít nhất một chữ số.

Lưu ý: Chỉ nộp mã của phương thức.

**For example:**

<table>
  <thead>
    <tr>
      <th>Test</th>
      <th>Result</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td><pre><code>String pass = "hello";
if (isValidPassword(pass))
    System.out.printf("'%s' là mật khẩu hợp lệ.", pass);
else
    System.out.printf("'%s' là mật khẩu không hợp lệ.", pass);
</code></pre></td>
      <td><pre><code>'hello' là mật khẩu không hợp lệ.</code></pre></td>
    </tr>
    <tr>
      <td><pre><code>String pass = "hello1";
if (isValidPassword(pass))
    System.out.printf("'%s' là mật khẩu hợp lệ.", pass);
else
    System.out.printf("'%s' là mật khẩu không hợp lệ.", pass);</code></pre></td>
      <td><pre><code>'hello1' là mật khẩu không hợp lệ.</code></pre></td>
    </tr>
    <tr>
      <td><pre><code>String pass = "Hello1";
if (isValidPassword(pass))
    System.out.printf("'%s' là mật khẩu hợp lệ.", pass);
else
    System.out.printf("'%s' là mật khẩu không hợp lệ.", pass);</code></pre></td>
      <td><pre><code>'Hello1' là mật khẩu hợp lệ.</code></pre></td>
    </tr>
    <tr>
      <td><pre><code>String pass = "Hell1";
if (isValidPassword(pass))
    System.out.printf("'%s' là mật khẩu hợp lệ.", pass);
else
    System.out.printf("'%s' là mật khẩu không hợp lệ.", pass);</code></pre></td>
      <td><pre><code>'Hell1' là mật khẩu không hợp lệ.</code></pre></td>
    </tr>
  </tbody>
</table>

**Bộ test bổ sung (Tự kiểm thử):**

<table>
  <thead>
    <tr>
      <th>STT</th>
      <th>Test</th>
      <th>Expected Output</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td align="center"><strong>1</strong></td>
      <td><pre><code>System.out.print(isValidPassword("Abc123"));</code></pre></td>
      <td><pre><code>true</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>2</strong></td>
      <td><pre><code>System.out.print(isValidPassword("Abcdef123456"));</code></pre></td>
      <td><pre><code>true</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>3</strong></td>
      <td><pre><code>System.out.print(isValidPassword("Abcdef1234567"));</code></pre></td>
      <td><pre><code>false</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>4</strong></td>
      <td><pre><code>System.out.print(isValidPassword("ABCDEF12"));</code></pre></td>
      <td><pre><code>false</code></pre></td>
    </tr>
  </tbody>
</table>

- [ ] Đã hoàn thành **Bài 2.8**

---

<a id="bai-2-9"></a>

### Bài 2.9. laSoChinhPhuong

Viết phương thức laSoChinhPhuong để kiểm tra một số nguyên n có phải là số chính phương hay không. Phương thức nhận vào một số nguyên và trả về một trong hai giá trị true hoặc false.

Biết rằng số chính phương là số mà kết quả khai căn bậc 2 là một số nguyên.

Lưu ý: Chỉ nộp mã phương thức.

**For example:**

<table>
  <thead>
    <tr>
      <th>Test</th>
      <th>Result</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td><pre><code>int x = 4;
System.out.printf("%d\t%b\n", x, laSoChinhPhuong(x));
x = 5;
System.out.printf("%d\t%b\n", x, laSoChinhPhuong(x));</code></pre></td>
      <td><pre><code>4	true
5	false</code></pre></td>
    </tr>
    <tr>
      <td><pre><code>int x = 9;
System.out.printf("%d\t%b\n", x, laSoChinhPhuong(x));
x += 1;
System.out.printf("%d\t%b\n", x, laSoChinhPhuong(x));</code></pre></td>
      <td><pre><code>9	true
10	false</code></pre></td>
    </tr>
    <tr>
      <td><pre><code>for (int x=1; x&lt;10; x++) {
    System.out.printf("%d\t%b\n", x, laSoChinhPhuong(x));
}</code></pre></td>
      <td><pre><code>1	true
2	false
3	false
4	true
5	false
6	false
7	false
8	false
9	true</code></pre></td>
    </tr>
  </tbody>
</table>

**Bộ test bổ sung (Tự kiểm thử):**

<table>
  <thead>
    <tr>
      <th>STT</th>
      <th>Test</th>
      <th>Expected Output</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td align="center"><strong>1</strong></td>
      <td><pre><code>System.out.printf("%d\t%b", 0, laSoChinhPhuong(0));</code></pre></td>
      <td><pre><code>0	true</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>2</strong></td>
      <td><pre><code>System.out.printf("%d\t%b", -4, laSoChinhPhuong(-4));</code></pre></td>
      <td><pre><code>-4	false</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>3</strong></td>
      <td><pre><code>System.out.printf("%d\t%b", 100, laSoChinhPhuong(100));</code></pre></td>
      <td><pre><code>100	true</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>4</strong></td>
      <td><pre><code>System.out.printf("%d\t%b", 99, laSoChinhPhuong(99));</code></pre></td>
      <td><pre><code>99	false</code></pre></td>
    </tr>
  </tbody>
</table>

- [ ] Đã hoàn thành **Bài 2.9**

---

<a id="bai-2-10"></a>

### Bài 2.10. isPalindrome (chuỗi)

Một cụm từ được gọi là palindrome (chuỗi đối xứng) nếu, sau khi:

- Chuyển tất cả các chữ cái in hoa thành chữ thường
- Loại bỏ tất cả các ký tự không phải chữ cái hoặc chữ số

thì chuỗi đó đọc giống nhau từ trái sang phải và từ phải sang trái.

Các ký tự chữ và số được gọi chung là ký tự chữ-số (alphanumeric).

Viết phương thức isPalindrome: nhận vào một chuỗi s, trả về:

- true nếu chuỗi đó là palindrome
- false trong trường hợp ngược lại.

**Constraints:**

- 1 <= s.length <= 2 * 10^5
- s chỉ bao gồm các ký tự ASCII có thể in được.

**Gợi ý:**

- Giả sử s là một xâu, thì s.toLowerCase() sẽ trả về xâu sau khi chuyển hết sang chữ thường.
- Giả sử c là một kí tự thì có thể dùng biểu thức sau để kiểm tra nó là chữ-số ('a'<=c && c<='z') || ('A'<=c && c<='Z') || ('0'<=c && c<='9')

Lưu ý: Chỉ nộp mã của phương thức.

**For example:**

<table>
  <thead>
    <tr>
      <th>Test</th>
      <th>Result</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td><pre><code>String s = "A man, a plan, a canal: Panama";
System.out.print(isPalindrome(s));</code></pre></td>
      <td><pre><code>true</code></pre></td>
    </tr>
    <tr>
      <td><pre><code>String s = "race a car";
System.out.print(isPalindrome(s));</code></pre></td>
      <td><pre><code>false</code></pre></td>
    </tr>
    <tr>
      <td><pre><code>String s = " ";
System.out.print(isPalindrome(s));</code></pre></td>
      <td><pre><code>true</code></pre></td>
    </tr>
  </tbody>
</table>

**Bộ test bổ sung (Tự kiểm thử):**

<table>
  <thead>
    <tr>
      <th>STT</th>
      <th>Test</th>
      <th>Expected Output</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td align="center"><strong>1</strong></td>
      <td><pre><code>System.out.print(isPalindrome("0P"));</code></pre></td>
      <td><pre><code>false</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>2</strong></td>
      <td><pre><code>System.out.print(isPalindrome("No lemon, no melon!"));</code></pre></td>
      <td><pre><code>true</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>3</strong></td>
      <td><pre><code>System.out.print(isPalindrome("12@32#1"));</code></pre></td>
      <td><pre><code>true</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>4</strong></td>
      <td><pre><code>System.out.print(isPalindrome("Java"));</code></pre></td>
      <td><pre><code>false</code></pre></td>
    </tr>
  </tbody>
</table>

- [ ] Đã hoàn thành **Bài 2.10**

---

<a id="bai-2-11"></a>

### Bài 2.11. centuryFromYear

Định nghĩa phương thức centuryFromYear nhận vào năm (số nguyên dương), trả về thế kỉ (số nguyên dương) tương ứng. Thế kỉ đầu tiên được tính từ năm 1 đến năm 100, thế kỉ thứ 2 từ năm 101 đến năm 200, v.v.

Lưu ý: Chỉ nộp mã của phương thức yêu cầu.

**For example:**

<table>
  <thead>
    <tr>
      <th>Test</th>
      <th>Input</th>
      <th>Result</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td><pre><code>java.util.Scanner scanner = new java.util.Scanner(System.in);
int y = scanner.nextInt();
System.out.printf("year=%d, century=%d", y, centuryFromYear(y));</code></pre></td>
      <td><pre><code>1</code></pre></td>
      <td><pre><code>year=1, century=1</code></pre></td>
    </tr>
    <tr>
      <td><pre><code>java.util.Scanner scanner = new java.util.Scanner(System.in);
int y = scanner.nextInt();
System.out.printf("year=%d, century=%d", y, centuryFromYear(y));</code></pre></td>
      <td><pre><code>101</code></pre></td>
      <td><pre><code>year=101, century=2</code></pre></td>
    </tr>
    <tr>
      <td><pre><code>java.util.Scanner scanner = new java.util.Scanner(System.in);
int y = scanner.nextInt();
System.out.printf("year=%d, century=%d", y, centuryFromYear(y));</code></pre></td>
      <td><pre><code>2026</code></pre></td>
      <td><pre><code>year=2026, century=21</code></pre></td>
    </tr>
  </tbody>
</table>

**Bộ test bổ sung (Tự kiểm thử):**

<table>
  <thead>
    <tr>
      <th>STT</th>
      <th>Test</th>
      <th>Input</th>
      <th>Expected Output</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td align="center"><strong>1</strong></td>
      <td><pre><code>java.util.Scanner scanner = new java.util.Scanner(System.in);
int y = scanner.nextInt();
System.out.printf("year=%d, century=%d", y, centuryFromYear(y));</code></pre></td>
      <td><pre><code>100</code></pre></td>
      <td><pre><code>year=100, century=1</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>2</strong></td>
      <td><pre><code>java.util.Scanner scanner = new java.util.Scanner(System.in);
int y = scanner.nextInt();
System.out.printf("year=%d, century=%d", y, centuryFromYear(y));</code></pre></td>
      <td><pre><code>1900</code></pre></td>
      <td><pre><code>year=1900, century=19</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>3</strong></td>
      <td><pre><code>java.util.Scanner scanner = new java.util.Scanner(System.in);
int y = scanner.nextInt();
System.out.printf("year=%d, century=%d", y, centuryFromYear(y));</code></pre></td>
      <td><pre><code>2000</code></pre></td>
      <td><pre><code>year=2000, century=20</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>4</strong></td>
      <td><pre><code>java.util.Scanner scanner = new java.util.Scanner(System.in);
int y = scanner.nextInt();
System.out.printf("year=%d, century=%d", y, centuryFromYear(y));</code></pre></td>
      <td><pre><code>2001</code></pre></td>
      <td><pre><code>year=2001, century=21</code></pre></td>
    </tr>
  </tbody>
</table>

- [ ] Đã hoàn thành **Bài 2.11**

---

<a id="bai-2-12"></a>

### Bài 2.12. sumOfDigits

Viết phương thức sumOfDigits nhận vào một số nguyên không âm n (ví dụ: n = 1234) và trả về tổng các chữ số của nó (ví dụ: 1 + 2 + 3 + 4 = 10).

(Gợi ý: Sử dụng phép toán % 10 để lấy chữ số cuối và / 10 để loại bỏ chữ số đó).

Lưu ý: Chỉ nộp mã của phương thức.

**For example:**

<table>
  <thead>
    <tr>
      <th>Test</th>
      <th>Input</th>
      <th>Result</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td><pre><code>java.util.Scanner scanner = new java.util.Scanner(System.in);
int n = scanner.nextInt();
System.out.printf("n=%d, sumOfDigits(n)=%d", n, sumOfDigits(n));</code></pre></td>
      <td><pre><code>1</code></pre></td>
      <td><pre><code>n=1, sumOfDigits(n)=1</code></pre></td>
    </tr>
    <tr>
      <td><pre><code>java.util.Scanner scanner = new java.util.Scanner(System.in);
int n = scanner.nextInt();
System.out.printf("n=%d, sumOfDigits(n)=%d", n, sumOfDigits(n));</code></pre></td>
      <td><pre><code>10</code></pre></td>
      <td><pre><code>n=10, sumOfDigits(n)=1</code></pre></td>
    </tr>
    <tr>
      <td><pre><code>java.util.Scanner scanner = new java.util.Scanner(System.in);
int n = scanner.nextInt();
System.out.printf("n=%d, sumOfDigits(n)=%d", n, sumOfDigits(n));</code></pre></td>
      <td><pre><code>1234</code></pre></td>
      <td><pre><code>n=1234, sumOfDigits(n)=10</code></pre></td>
    </tr>
  </tbody>
</table>

**Bộ test bổ sung (Tự kiểm thử):**

<table>
  <thead>
    <tr>
      <th>STT</th>
      <th>Test</th>
      <th>Input</th>
      <th>Expected Output</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td align="center"><strong>1</strong></td>
      <td><pre><code>java.util.Scanner scanner = new java.util.Scanner(System.in);
int n = scanner.nextInt();
System.out.printf("n=%d, sumOfDigits(n)=%d", n, sumOfDigits(n));</code></pre></td>
      <td><pre><code>0</code></pre></td>
      <td><pre><code>n=0, sumOfDigits(n)=0</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>2</strong></td>
      <td><pre><code>java.util.Scanner scanner = new java.util.Scanner(System.in);
int n = scanner.nextInt();
System.out.printf("n=%d, sumOfDigits(n)=%d", n, sumOfDigits(n));</code></pre></td>
      <td><pre><code>999</code></pre></td>
      <td><pre><code>n=999, sumOfDigits(n)=27</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>3</strong></td>
      <td><pre><code>java.util.Scanner scanner = new java.util.Scanner(System.in);
int n = scanner.nextInt();
System.out.printf("n=%d, sumOfDigits(n)=%d", n, sumOfDigits(n));</code></pre></td>
      <td><pre><code>5005</code></pre></td>
      <td><pre><code>n=5005, sumOfDigits(n)=10</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>4</strong></td>
      <td><pre><code>java.util.Scanner scanner = new java.util.Scanner(System.in);
int n = scanner.nextInt();
System.out.printf("n=%d, sumOfDigits(n)=%d", n, sumOfDigits(n));</code></pre></td>
      <td><pre><code>100000</code></pre></td>
      <td><pre><code>n=100000, sumOfDigits(n)=1</code></pre></td>
    </tr>
  </tbody>
</table>

- [ ] Đã hoàn thành **Bài 2.12**

---

<a id="bai-2-13"></a>

### Bài 2.13. countChar

Viết phương thức public static int countChar(String str, char c) nhận vào một chuỗi và một ký tự, sau đó trả về số lần ký tự đó xuất hiện trong chuỗi (phân biệt chữ hoa, chữ thường). Nếu chuỗi là null thì trả về 0.

(Gợi ý: Có thể dùng vòng lặp để duyệt qua từng ký tự của chuỗi sử dụng phương thức charAt()).

Lưu ý: Chỉ nộp mã của phương thức.

**For example:**

<table>
  <thead>
    <tr>
      <th>Test</th>
      <th>Input</th>
      <th>Result</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td><pre><code>java.util.Scanner scanner = new java.util.Scanner(System.in);
String str = scanner.next();
char c = scanner.next().charAt(0);

System.out.printf("str=%s, c=%c, countChar(str,c)=%d", str, c, countChar(str,c));</code></pre></td>
      <td><pre><code>hello l</code></pre></td>
      <td><pre><code>str=hello, c=l, countChar(str,c)=2</code></pre></td>
    </tr>
    <tr>
      <td><pre><code>java.util.Scanner scanner = new java.util.Scanner(System.in);
String str = scanner.next();
char c = scanner.next().charAt(0);

System.out.printf("str=%s, c=%c, countChar(str,c)=%d", str, c, countChar(str,c));</code></pre></td>
      <td><pre><code>java x</code></pre></td>
      <td><pre><code>str=java, c=x, countChar(str,c)=0</code></pre></td>
    </tr>
    <tr>
      <td><pre><code>String str = "a b c d";
char c = ' ';
System.out.printf("str=%s, c=%c, countChar(str,c)=%d", str, c, countChar(str,c));</code></pre></td>
      <td><em>(trống)</em></td>
      <td><pre><code>str=a b c d, c= , countChar(str,c)=3</code></pre></td>
    </tr>
    <tr>
      <td><pre><code>String str = "aaaaa";
char c = 'a';
System.out.printf("str=%s, c=%c, countChar(str,c)=%d", str, c, countChar(str,c));</code></pre></td>
      <td><em>(trống)</em></td>
      <td><pre><code>str=aaaaa, c=a, countChar(str,c)=5</code></pre></td>
    </tr>
    <tr>
      <td><pre><code>String str = "code12311";
char c = '1';
System.out.printf("str=%s, c=%c, countChar(str,c)=%d", str, c, countChar(str,c));</code></pre></td>
      <td><em>(trống)</em></td>
      <td><pre><code>str=code12311, c=1, countChar(str,c)=3</code></pre></td>
    </tr>
  </tbody>
</table>

**Bộ test bổ sung (Tự kiểm thử):**

<table>
  <thead>
    <tr>
      <th>STT</th>
      <th>Test</th>
      <th>Expected Output</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td align="center"><strong>1</strong></td>
      <td><pre><code>String str = null;
char c = 'a';
System.out.printf("str=%s, c=%c, countChar(str,c)=%d", str, c, countChar(str, c));</code></pre></td>
      <td><pre><code>str=null, c=a, countChar(str,c)=0</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>2</strong></td>
      <td><pre><code>String str = "AaAaA";
char c = 'a';
System.out.printf("str=%s, c=%c, countChar(str,c)=%d", str, c, countChar(str, c));</code></pre></td>
      <td><pre><code>str=AaAaA, c=a, countChar(str,c)=2</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>3</strong></td>
      <td><pre><code>String str = "";
char c = 'a';
System.out.printf("str=%s, c=%c, countChar(str,c)=%d", str, c, countChar(str, c));</code></pre></td>
      <td><pre><code>str=, c=a, countChar(str,c)=0</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>4</strong></td>
      <td><pre><code>String str = "Hello, Java!";
char c = '!';
System.out.printf("str=%s, c=%c, countChar(str,c)=%d", str, c, countChar(str, c));</code></pre></td>
      <td><pre><code>str=Hello, Java!, c=!, countChar(str,c)=1</code></pre></td>
    </tr>
  </tbody>
</table>

- [ ] Đã hoàn thành **Bài 2.13**

---

<a id="bai-2-14"></a>

### Bài 2.14. countWordsOfLength

- Viết phương thức private static int countWordsOfLength(String[] words, int k), nhận vào một mảng các từ và một số nguyên k. Hãy đếm xem có bao nhiêu từ trong mảng có độ dài đúng bằng k.
- Ví dụ: words=["apple", "banana", "pear", "kiwi"], k = 4 → Kết quả: 2 (là "pear" và "kiwi").

Lưu ý: Chỉ nộp mã của phương thức.

**For example:**

<table>
  <thead>
    <tr>
      <th>Test</th>
      <th>Result</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td><pre><code>String[] words = {"apple", "banana", "pear", "kiwi"};
int k = 4;
System.out.printf("countWordsOfLength(words,k)=%d", countWordsOfLength(words, k));</code></pre></td>
      <td><pre><code>countWordsOfLength(words,k)=2</code></pre></td>
    </tr>
    <tr>
      <td><pre><code>String[] words = {"a", "bb", "ccc"};
int k = 5;
System.out.printf("countWordsOfLength(words,k)=%d", countWordsOfLength(words, k));</code></pre></td>
      <td><pre><code>countWordsOfLength(words,k)=0</code></pre></td>
    </tr>
  </tbody>
</table>

**Bộ test bổ sung (Tự kiểm thử):**

<table>
  <thead>
    <tr>
      <th>STT</th>
      <th>Test</th>
      <th>Expected Output</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td align="center"><strong>1</strong></td>
      <td><pre><code>String[] words = {};
int k = 3;
System.out.printf("countWordsOfLength(words,k)=%d", countWordsOfLength(words, k));</code></pre></td>
      <td><pre><code>countWordsOfLength(words,k)=0</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>2</strong></td>
      <td><pre><code>String[] words = {"", "a", "", "bb"};
int k = 0;
System.out.printf("countWordsOfLength(words,k)=%d", countWordsOfLength(words, k));</code></pre></td>
      <td><pre><code>countWordsOfLength(words,k)=2</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>3</strong></td>
      <td><pre><code>String[] words = {"one", "two", "six", "four"};
int k = 3;
System.out.printf("countWordsOfLength(words,k)=%d", countWordsOfLength(words, k));</code></pre></td>
      <td><pre><code>countWordsOfLength(words,k)=3</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>4</strong></td>
      <td><pre><code>String[] words = {"java", "code", "test"};
int k = 4;
System.out.printf("countWordsOfLength(words,k)=%d", countWordsOfLength(words, k));</code></pre></td>
      <td><pre><code>countWordsOfLength(words,k)=3</code></pre></td>
    </tr>
  </tbody>
</table>

- [ ] Đã hoàn thành **Bài 2.14**

---

<a id="bai-2-15"></a>

### Bài 2.15. findLongestWord

- Viết phương thức public static String findLongestWord(String[] words), nhận vào một mảng các từ và trả về từ có độ dài lớn nhất. Nếu có nhiều từ cùng độ dài lớn nhất, trả về từ đầu tiên tìm thấy. Nếu mảng rỗng, trả về chuỗi rỗng.
- Ví dụ: ["cat", "elephant", "dog", "giraffe"] → Kết quả: "elephant".

Lưu ý: Chỉ nộp mã của phương thức.

**For example:**

<table>
  <thead>
    <tr>
      <th>Test</th>
      <th>Result</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td><pre><code>String[] words = {"cat", "elephant", "dog", "giraffe"};
System.out.printf("LongestWord=%s", findLongestWord(words));</code></pre></td>
      <td><pre><code>LongestWord=elephant</code></pre></td>
    </tr>
    <tr>
      <td><pre><code>String[] words = {"go", "run", "beautiful"};
System.out.printf("LongestWord=%s", findLongestWord(words));</code></pre></td>
      <td><pre><code>LongestWord=beautiful</code></pre></td>
    </tr>
    <tr>
      <td><pre><code>String[] words = {"cat", "dog", "bird", "fish"};
System.out.printf("LongestWord=%s", findLongestWord(words));</code></pre></td>
      <td><pre><code>LongestWord=bird</code></pre></td>
    </tr>
    <tr>
      <td><pre><code>String[] words = {"same", "same", "same"};
System.out.printf("LongestWord=%s", findLongestWord(words));</code></pre></td>
      <td><pre><code>LongestWord=same</code></pre></td>
    </tr>
    <tr>
      <td><pre><code>String[] words = {};
System.out.printf("LongestWord=%s", findLongestWord(words));</code></pre></td>
      <td><pre><code>LongestWord=</code></pre></td>
    </tr>
  </tbody>
</table>

**Bộ test bổ sung (Tự kiểm thử):**

<table>
  <thead>
    <tr>
      <th>STT</th>
      <th>Test</th>
      <th>Expected Output</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td align="center"><strong>1</strong></td>
      <td><pre><code>String[] words = {"solo"};
System.out.printf("LongestWord=%s", findLongestWord(words));</code></pre></td>
      <td><pre><code>LongestWord=solo</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>2</strong></td>
      <td><pre><code>String[] words = {"first", "sec", "third", "apple"};
System.out.printf("LongestWord=%s", findLongestWord(words));</code></pre></td>
      <td><pre><code>LongestWord=first</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>3</strong></td>
      <td><pre><code>String[] words = {"", "", ""};
System.out.printf("LongestWord=%s", findLongestWord(words));</code></pre></td>
      <td><pre><code>LongestWord=</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>4</strong></td>
      <td><pre><code>String[] words = {"a", "bb", "ccc", "dddd"};
System.out.printf("LongestWord=%s", findLongestWord(words));</code></pre></td>
      <td><pre><code>LongestWord=dddd</code></pre></td>
    </tr>
  </tbody>
</table>

- [ ] Đã hoàn thành **Bài 2.15**

---

<a id="phan-3"></a>

## PHẦN III. VIẾT CHƯƠNG TRÌNH HOÀN CHỈNH (Câu 3 – 2 điểm | Bài 3.1 – 3.10)

---

<a id="bai-3-1"></a>

### Bài 3.1. Sắp xếp từ giảm dần

Viết chương trình dùng mảng hoặc List và ArrayList để nhập vào danh sách các từ trong một đoạn văn. Sắp xếp chúng ngược với thứ tự từ điển rồi in ra màn hình. So sánh có phân biệt chữ hoa, chữ thường như phương thức compareTo() của String.

**Input Format**

- Danh sách các từ nằm trên 1 dòng, cách nhau bởi 1 dấu cách.

**Constraints**

- Danh sách phải có ít nhất 1 từ.

**Output Format**

- Danh sách các từ ngược với thứ tự từ điển, các từ cách nhau bởi 1 dấu cách.
- Sau từ cuối cùng có thêm 1 dấu cách.

**Gợi ý cho xử lý nhập một dòng rồi tách thành các phần tử mảng**

```java
String line = scanner.nextLine();
// tách dòng dữ liệu vào thành các phần tử mảng
String[] words = line.split(" ");
```

**For example:**

<table>
  <thead>
    <tr>
      <th>Input</th>
      <th>Result</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td><pre><code>Cong Hoa Xa Hoi Chu Nghia Viet Nam</code></pre></td>
      <td><pre><code>Xa Viet Nghia Nam Hoi Hoa Cong Chu </code></pre></td>
    </tr>
    <tr>
      <td><pre><code>Video provides a powerful way to help you prove your point When you click Online Video you can paste in the embed code for the video you want to add You can also type a keyword to search online for the video that best fits your document</code></pre></td>
      <td><pre><code>your your you you you you way want video video type to to to the the the that search provides prove powerful point paste online keyword in help for for fits embed document code click can can best also add a a You When Video Video Online </code></pre></td>
    </tr>
  </tbody>
</table>

**Bộ test bổ sung (Tự kiểm thử):**

<table>
  <thead>
    <tr>
      <th>STT</th>
      <th>Input</th>
      <th>Expected Output</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td align="center"><strong>1</strong></td>
      <td><pre><code>Single</code></pre></td>
      <td><pre><code>Single </code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>2</strong></td>
      <td><pre><code>apple Banana cherry Date</code></pre></td>
      <td><pre><code>cherry apple Date Banana </code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>3</strong></td>
      <td><pre><code>z a b Z A B</code></pre></td>
      <td><pre><code>z b a Z B A </code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>4</strong></td>
      <td><pre><code>one two one three two</code></pre></td>
      <td><pre><code>two two three one one </code></pre></td>
    </tr>
  </tbody>
</table>

- [ ] Đã hoàn thành **Bài 3.1**

---

<a id="bai-3-2"></a>

### Bài 3.2. Hoán vị từng cặp từ

Viết chương trình dùng mảng hoặc List và ArrayList để nhập vào danh sách các từ trong một đoạn văn. Hoán vị từng cặp từ rồi in ra màn hình. Nếu danh sách chứa một số lẻ từ, thì từ cuối cùng trong danh sách sẽ không bị đổi vị trí.

**Input Format**

- Danh sách các từ nằm trên 1 dòng, cách nhau bởi dấu cách.

**Constraints**

- Danh sách phải có ít nhất 1 từ.

**Output Format**

- Danh sách các từ được hoán vị theo từng cặp một, từ đầu đến cuối, các từ cách nhau bởi 1 dấu cách.
- Sau từ cuối cùng có một dấu cách.

**Gợi ý cho xử lý nhập một dòng rồi tách thành các phần tử mảng**

```java
// đọc vào cả dòng dữ liệu
String line = scanner.nextLine();
// tách dòng dữ liệu vào thành các phần tử mảng
String[] words = line.split(" ");
```

**For example:**

<table>
  <thead>
    <tr>
      <th>Input</th>
      <th>Result</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td><pre><code>Cong Hoa Xa Hoi Chu Nghia Viet Nam</code></pre></td>
      <td><pre><code>Hoa Cong Hoi Xa Nghia Chu Nam Viet </code></pre></td>
    </tr>
    <tr>
      <td><pre><code>Doc Lap Tu Do Hanh Phuc 1</code></pre></td>
      <td><pre><code>Lap Doc Do Tu Phuc Hanh 1 </code></pre></td>
    </tr>
  </tbody>
</table>

**Bộ test bổ sung (Tự kiểm thử):**

<table>
  <thead>
    <tr>
      <th>STT</th>
      <th>Input</th>
      <th>Expected Output</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td align="center"><strong>1</strong></td>
      <td><pre><code>OnlyOne</code></pre></td>
      <td><pre><code>OnlyOne </code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>2</strong></td>
      <td><pre><code>A B</code></pre></td>
      <td><pre><code>B A </code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>3</strong></td>
      <td><pre><code>one two three</code></pre></td>
      <td><pre><code>two one three </code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>4</strong></td>
      <td><pre><code>Java is fun to learn now</code></pre></td>
      <td><pre><code>is Java to fun now learn </code></pre></td>
    </tr>
  </tbody>
</table>

- [ ] Đã hoàn thành **Bài 3.2**

---

<a id="bai-3-3"></a>

### Bài 3.3. Kiểm tra dãy tăng

Viết ứng dụng thực hiện:

- Nhập mảng arr gồm n số thực, với n là một số nguyên dương nhập từ bàn phím.
- Kiểm tra các phần tử mảng có phải là một dãy số tăng hay không?
- Dãy số tăng là dãy số mà trong đó mọi số đứng sau đều lớn hơn số đứng trước.

**Input Format**

Dữ liệu vào nằm trên 2 dòng

- Dòng 1: một số nguyên dương chỉ số phần tử mảng.
- Dòng 2: các phần tử mảng, số thực, cách nhau bởi dấu cách.

**Constraints**

- Mảng nhập vào có ít nhất 1 phần tử và nhiều nhất là 500 phần tử. (1<=n<=500)
- Kiểu các phần tử mảng là số thực

**Output Format**

- Nếu dãy số tăng, in ra TANG
- Ngược lại, in ra KHONG_TANG

**For example:**

<table>
  <thead>
    <tr>
      <th>Input</th>
      <th>Result</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td><pre><code>5
2.00 4.50 6.12 8.30 10.99</code></pre></td>
      <td><pre><code>TANG</code></pre></td>
    </tr>
    <tr>
      <td><pre><code>5
2.00 4.50 6.15 10.95 8.00</code></pre></td>
      <td><pre><code>KHONG_TANG</code></pre></td>
    </tr>
  </tbody>
</table>

**Bộ test bổ sung (Tự kiểm thử):**

<table>
  <thead>
    <tr>
      <th>STT</th>
      <th>Input</th>
      <th>Expected Output</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td align="center"><strong>1</strong></td>
      <td><pre><code>1
7.5</code></pre></td>
      <td><pre><code>TANG</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>2</strong></td>
      <td><pre><code>4
1.0 2.0 2.0 3.0</code></pre></td>
      <td><pre><code>KHONG_TANG</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>3</strong></td>
      <td><pre><code>4
-10.5 -5.2 0.0 3.7</code></pre></td>
      <td><pre><code>TANG</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>4</strong></td>
      <td><pre><code>3
9.9 5.5 1.1</code></pre></td>
      <td><pre><code>KHONG_TANG</code></pre></td>
    </tr>
  </tbody>
</table>

- [ ] Đã hoàn thành **Bài 3.3**

---

<a id="bai-3-4"></a>

### Bài 3.4. Thống kê điểm thi

Viết chương trình thực hiện:

- Nhận vào điểm thi (theo thang 10) của một lớp
- In ra bảng thống kê số sinh viên (sv), tỉ lệ sv theo từng điểm.

Dùng 1 mảng tk_diem[11] để lưu các con số thống kê điểm. Trong đó, tk_diem[i] lưu số sv đạt điểm i, với i=0..10.

**Input Format**

Dữ liệu vào nằm trên 2 dòng:

- Dòng 1: Số lượng sv trong lớp, n.
- Dòng 2: Điểm của các sv, diem[i], cách nhau bởi dấu cách.

**Constraints**

- n,diem[i]: số nguyên
- 1 <=n <= 100
- 0 <= diem[i] <= 10

**Output Format**

Bảng thống kê gồm 12 dòng và 3 cột, các cột cách nhau bởi 1 Tab:

- Cột 1: in tiêu đề “Diem” và các điểm số 0, 1, 2, …10
- Cột 2: in tiêu đề “So SV” và số lượng sinh viên đạt điểm tương ứng.
- Cột 3: in tiêu đề “Ti le” và tỉ lệ sinh viên đạt điểm tương ứng, in tỉ lệ với 2 chữ số thập phân và dấu % ở cuối, vd 14.29%

**For example:**

<table>
  <thead>
    <tr>
      <th>Input</th>
      <th>Result</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td><pre><code>1
10</code></pre></td>
      <td><pre><code>Diem	So SV	Ti le
0	0	0.00%
1	0	0.00%
2	0	0.00%
3	0	0.00%
4	0	0.00%
5	0	0.00%
6	0	0.00%
7	0	0.00%
8	0	0.00%
9	0	0.00%
10	1	100.00%</code></pre></td>
    </tr>
    <tr>
      <td><pre><code>42
4 2 3 10 8 8 5 3 6 1 5 4 2 4 0 6 5 4 2 5 3 7 10 9 6 1 1 0 8 9 9 8 8 9 6 10 5 7 2 1 5 2</code></pre></td>
      <td><pre><code>Diem	So SV	Ti le
0	2	4.76%
1	4	9.52%
2	5	11.90%
3	3	7.14%
4	4	9.52%
5	6	14.29%
6	4	9.52%
7	2	4.76%
8	5	11.90%
9	4	9.52%
10	3	7.14%</code></pre></td>
    </tr>
  </tbody>
</table>

**Bộ test bổ sung (Tự kiểm thử):**

<table>
  <thead>
    <tr>
      <th>STT</th>
      <th>Input</th>
      <th>Expected Output</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td align="center"><strong>1</strong></td>
      <td><pre><code>5
0 0 0 0 0</code></pre></td>
      <td><pre><code>Diem	So SV	Ti le
0	5	100.00%
1	0	0.00%
2	0	0.00%
3	0	0.00%
4	0	0.00%
5	0	0.00%
6	0	0.00%
7	0	0.00%
8	0	0.00%
9	0	0.00%
10	0	0.00%</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>2</strong></td>
      <td><pre><code>4
1 3 5 7</code></pre></td>
      <td><pre><code>Diem	So SV	Ti le
0	0	0.00%
1	1	25.00%
2	0	0.00%
3	1	25.00%
4	0	0.00%
5	1	25.00%
6	0	0.00%
7	1	25.00%
8	0	0.00%
9	0	0.00%
10	0	0.00%</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>3</strong></td>
      <td><pre><code>10
0 1 2 3 4 5 6 7 8 9</code></pre></td>
      <td><pre><code>Diem	So SV	Ti le
0	1	10.00%
1	1	10.00%
2	1	10.00%
3	1	10.00%
4	1	10.00%
5	1	10.00%
6	1	10.00%
7	1	10.00%
8	1	10.00%
9	1	10.00%
10	0	0.00%</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>4</strong></td>
      <td><pre><code>8
5 5 5 5 10 10 0 10</code></pre></td>
      <td><pre><code>Diem	So SV	Ti le
0	1	12.50%
1	0	0.00%
2	0	0.00%
3	0	0.00%
4	0	0.00%
5	4	50.00%
6	0	0.00%
7	0	0.00%
8	0	0.00%
9	0	0.00%
10	3	37.50%</code></pre></td>
    </tr>
  </tbody>
</table>

- [ ] Đã hoàn thành **Bài 3.4**

---

<a id="bai-3-5"></a>

### Bài 3.5. Tính tổng 1/1 + 1/3 + … + 1/(2n + 1)

Viết một chương trình nhập vào một số nguyên n. Tính tổng dãy số sau và in kết quả ra màn hình.

s = 1/1 + 1/3 + 1/5 + … + 1/(2n + 1)

**Input Format**

- một số nguyên n.

**Constraints**

- n >= 0.

**Output Format**

- In ra s với 5 chữ số sau dấu chấm thập phân.

**For example:**

<table>
  <thead>
    <tr>
      <th>Input</th>
      <th>Result</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td><pre><code>0</code></pre></td>
      <td><pre><code>1.00000</code></pre></td>
    </tr>
    <tr>
      <td><pre><code>1</code></pre></td>
      <td><pre><code>1.33333</code></pre></td>
    </tr>
    <tr>
      <td><pre><code>100000000</code></pre></td>
      <td><pre><code>10.19210</code></pre></td>
    </tr>
  </tbody>
</table>

**Bộ test bổ sung (Tự kiểm thử):**

<table>
  <thead>
    <tr>
      <th>STT</th>
      <th>Input</th>
      <th>Expected Output</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td align="center"><strong>1</strong></td>
      <td><pre><code>2</code></pre></td>
      <td><pre><code>1.53333</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>2</strong></td>
      <td><pre><code>5</code></pre></td>
      <td><pre><code>1.87821</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>3</strong></td>
      <td><pre><code>10</code></pre></td>
      <td><pre><code>2.18087</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>4</strong></td>
      <td><pre><code>100</code></pre></td>
      <td><pre><code>3.28932</code></pre></td>
    </tr>
  </tbody>
</table>

- [ ] Đã hoàn thành **Bài 3.5**

---

<a id="bai-3-6"></a>

### Bài 3.6. Số nguyên tố trong khoảng (a, b)

Viết chương trình thực hiện: nhập hai số a và b, hiển thị các số nguyên tố nằm trong khoảng a và b.

**Input Format**

- a và b cách nhau 1 dấu cách.

**Constraints**

- a, b: số nguyên

**Output Format**

- Danh sách các số nguyên tố lớn hơn a và nhỏ hơn b
- In từ nhỏ tới lớn, sau mỗi số là 1 dấu cách.
- Nếu không có số nguyên tố nào thì không in gì.

**For example:**

<table>
  <thead>
    <tr>
      <th>Input</th>
      <th>Result</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td><pre><code>1 10</code></pre></td>
      <td><pre><code>2 3 5 7 </code></pre></td>
    </tr>
    <tr>
      <td><pre><code>7 20</code></pre></td>
      <td><pre><code>11 13 17 19 </code></pre></td>
    </tr>
    <tr>
      <td><pre><code>1000 1</code></pre></td>
      <td><em>(trống)</em></td>
    </tr>
  </tbody>
</table>

**Bộ test bổ sung (Tự kiểm thử):**

<table>
  <thead>
    <tr>
      <th>STT</th>
      <th>Input</th>
      <th>Expected Output</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td align="center"><strong>1</strong></td>
      <td><pre><code>2 3</code></pre></td>
      <td><em>(không in gì)</em></td>
    </tr>
    <tr>
      <td align="center"><strong>2</strong></td>
      <td><pre><code>10 10</code></pre></td>
      <td><em>(không in gì)</em></td>
    </tr>
    <tr>
      <td align="center"><strong>3</strong></td>
      <td><pre><code>-5 10</code></pre></td>
      <td><pre><code>2 3 5 7 </code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>4</strong></td>
      <td><pre><code>20 35</code></pre></td>
      <td><pre><code>23 29 31 </code></pre></td>
    </tr>
  </tbody>
</table>

- [ ] Đã hoàn thành **Bài 3.6**

---

<a id="bai-3-7"></a>

### Bài 3.7. Liệt kê ước số

Viết chương trình thực hiện: Liệt kê tất cả các ước số của số nguyên dương n.

**Input Format**

- Một số nguyên dương n.

**Constraints**

- n: số nguyên dương

**Output Format**

- Danh sách các ước số của n.
- In từ nhỏ tới lớn, sau mỗi số là 1 dấu cách.

**For example:**

<table>
  <thead>
    <tr>
      <th>Input</th>
      <th>Result</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td><pre><code>1</code></pre></td>
      <td><pre><code>1 </code></pre></td>
    </tr>
    <tr>
      <td><pre><code>10</code></pre></td>
      <td><pre><code>1 2 5 10 </code></pre></td>
    </tr>
    <tr>
      <td><pre><code>50</code></pre></td>
      <td><pre><code>1 2 5 10 25 50 </code></pre></td>
    </tr>
  </tbody>
</table>

**Bộ test bổ sung (Tự kiểm thử):**

<table>
  <thead>
    <tr>
      <th>STT</th>
      <th>Input</th>
      <th>Expected Output</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td align="center"><strong>1</strong></td>
      <td><pre><code>2</code></pre></td>
      <td><pre><code>1 2 </code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>2</strong></td>
      <td><pre><code>12</code></pre></td>
      <td><pre><code>1 2 3 4 6 12 </code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>3</strong></td>
      <td><pre><code>16</code></pre></td>
      <td><pre><code>1 2 4 8 16 </code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>4</strong></td>
      <td><pre><code>17</code></pre></td>
      <td><pre><code>1 17 </code></pre></td>
    </tr>
  </tbody>
</table>

- [ ] Đã hoàn thành **Bài 3.7**

---

<a id="bai-3-8"></a>

### Bài 3.8. Kiểm tra chuỗi đối xứng

Một cụm từ được gọi là palindrome (chuỗi đối xứng) nếu, sau khi:

- Chuyển tất cả các chữ cái in hoa thành chữ thường
- Loại bỏ tất cả các ký tự không phải chữ cái hoặc chữ số

thì chuỗi đó đọc giống nhau từ trái sang phải và từ phải sang trái.

Các ký tự chữ và số được gọi chung là ký tự chữ-số (alphanumeric).

Viết chương trình nhận vào một dòng chữ, lưu vào s, in ra:

- true nếu chuỗi đó là palindrome
- false trong trường hợp ngược lại.

**Constraints:**

- 1 <= s.length <= 2 * 10^5
- s chỉ bao gồm các ký tự ASCII có thể in được.

**Gợi ý:**

- Giả sử s là một xâu, thì s.toLowerCase() sẽ trả về xâu sau khi chuyển hết sang chữ thường.
- Giả sử c là một kí tự thì có thể dùng biểu thức sau để kiểm tra nó là chữ-số ('a'<=c && c<='z') || ('A'<=c && c<='Z') || ('0'<=c && c<='9')

**For example:**

<table>
  <thead>
    <tr>
      <th>Input</th>
      <th>Result</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td><pre><code>A man, a plan, a canal: Panama</code></pre></td>
      <td><pre><code>true</code></pre></td>
    </tr>
    <tr>
      <td><pre><code>race a car</code></pre></td>
      <td><pre><code>false</code></pre></td>
    </tr>
    <tr>
      <td><pre><code>0P</code></pre></td>
      <td><pre><code>false</code></pre></td>
    </tr>
  </tbody>
</table>

**Bộ test bổ sung (Tự kiểm thử):**

<table>
  <thead>
    <tr>
      <th>STT</th>
      <th>Input</th>
      <th>Expected Output</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td align="center"><strong>1</strong></td>
      <td><pre><code>!!!</code></pre></td>
      <td><pre><code>true</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>2</strong></td>
      <td><pre><code>12321</code></pre></td>
      <td><pre><code>true</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>3</strong></td>
      <td><pre><code>No 'x' in Nixon</code></pre></td>
      <td><pre><code>true</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>4</strong></td>
      <td><pre><code>ab_a</code></pre></td>
      <td><pre><code>true</code></pre></td>
    </tr>
  </tbody>
</table>

- [ ] Đã hoàn thành **Bài 3.8**

---

<a id="bai-3-9"></a>

### Bài 3.9. Sắp xếp theo độ dài từ

- Viết chương trình nhận vào một ArrayList&lt;String&gt; và sắp xếp các từ trong danh sách đó theo thứ tự độ dài tăng dần. Nếu hai từ có cùng độ dài, giữ nguyên thứ tự ban đầu của chúng.
- Ví dụ: ["banana", "cat", "apple"] → Kết quả: ["cat", "apple", "banana"].

**Input Format**

- Danh sách các từ nằm trên một dòng, cách nhau 1 dấu cách.

**Constraints**

- Danh sách không rỗng

**Output Format**

- In ra danh sách các từ đã được sắp xếp, nằm trên một dòng, cách nhau 1 dấu cách.

**For example:**

<table>
  <thead>
    <tr>
      <th>Input</th>
      <th>Result</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td><pre><code>banana cat apple</code></pre></td>
      <td><pre><code>cat apple banana</code></pre></td>
    </tr>
    <tr>
      <td><pre><code>elephant tiger dog i</code></pre></td>
      <td><pre><code>i dog tiger elephant</code></pre></td>
    </tr>
    <tr>
      <td><pre><code>cat bat rat</code></pre></td>
      <td><pre><code>cat bat rat</code></pre></td>
    </tr>
  </tbody>
</table>

**Bộ test bổ sung (Tự kiểm thử):**

<table>
  <thead>
    <tr>
      <th>STT</th>
      <th>Input</th>
      <th>Expected Output</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td align="center"><strong>1</strong></td>
      <td><pre><code>single</code></pre></td>
      <td><pre><code>single</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>2</strong></td>
      <td><pre><code>bb a ccc dd eee f</code></pre></td>
      <td><pre><code>a f bb dd ccc eee</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>3</strong></td>
      <td><pre><code>zzzz yyyy xx w</code></pre></td>
      <td><pre><code>w xx zzzz yyyy</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>4</strong></td>
      <td><pre><code>java c python go rust</code></pre></td>
      <td><pre><code>c go java rust python</code></pre></td>
    </tr>
  </tbody>
</table>

- [ ] Đã hoàn thành **Bài 3.9**

---

<a id="bai-3-10"></a>

### Bài 3.10. Tìm từ viết hoa

- Viết chương trình nhận vào một mảng String[] hoặc ArrayList&lt;String&gt; và in ra các từ được viết hoa toàn bộ (All caps).
- Ví dụ: ["JAVA", "Python", "C++", "HTML", "css"] → Kết quả: ["JAVA", "C++", "HTML"].

Từ được viết hoa toàn bộ là từ có ít nhất 1 chữ cái và không có chữ cái thường nào, ví dụ JAVA, C++, WIFI6.

**Input Format**

- Các từ nằm trên 1 dòng, cách nhau bởi 1 dấu cách.

**Output Format**

- Các từ viết hoa toàn bộ, theo thứ tự nhập, nằm trên 1 dòng, cách nhau bởi 1 dấu cách.
- Nếu không có từ nào thì không in gì.

**For example:**

<table>
  <thead>
    <tr>
      <th>Input</th>
      <th>Result</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td><pre><code>JAVA Python C++ HTML css</code></pre></td>
      <td><pre><code>JAVA C++ HTML</code></pre></td>
    </tr>
    <tr>
      <td><pre><code>java python javascript</code></pre></td>
      <td><em>(trống)</em></td>
    </tr>
    <tr>
      <td><pre><code>I am A student</code></pre></td>
      <td><pre><code>I A</code></pre></td>
    </tr>
    <tr>
      <td><pre><code>4G 5G WIFI6</code></pre></td>
      <td><pre><code>4G 5G WIFI6</code></pre></td>
    </tr>
  </tbody>
</table>

**Bộ test bổ sung (Tự kiểm thử):**

<table>
  <thead>
    <tr>
      <th>STT</th>
      <th>Input</th>
      <th>Expected Output</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td align="center"><strong>1</strong></td>
      <td><pre><code>12345 67890</code></pre></td>
      <td><em>(không in gì)</em></td>
    </tr>
    <tr>
      <td align="center"><strong>2</strong></td>
      <td><pre><code>A1 b2 C3 d4E</code></pre></td>
      <td><pre><code>A1 C3</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>3</strong></td>
      <td><pre><code>HELLO_WORLD IT-2026 Ok</code></pre></td>
      <td><pre><code>HELLO_WORLD IT-2026</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>4</strong></td>
      <td><pre><code>ONLY CAPS HERE</code></pre></td>
      <td><pre><code>ONLY CAPS HERE</code></pre></td>
    </tr>
  </tbody>
</table>

- [ ] Đã hoàn thành **Bài 3.10**

---

<a id="phan-4"></a>

## PHẦN IV. KẾ THỪA VÀ ĐA HÌNH (Câu 4 – 2,5 điểm | Bài 4.1 – 4.6)

Tên lớp, tên phương thức phải đúng như sơ đồ vì có test gọi trực tiếp các lớp. Nộp tất cả các lớp trong 1 lần, lớp chính tên là Main.

### Dạng 1: In bảng kê

---

<a id="bai-4-1"></a>

### Bài 4.1. Giờ dạy của giảng viên (in bảng kê)

Khoa Công nghệ thông tin quản lý giờ dạy của giảng viên. Có 2 loại Lecturer:

- FullTimeLecturer (giảng viên cơ hữu): giờ dạy = classHours + guideHours - reducedHours
- VisitingLecturer (giảng viên thỉnh giảng): giờ dạy = weeks × hoursPerWeek

Cài đặt các lớp theo sơ đồ dưới đây (lớp cha trừu tượng + đa hình), mọi thuộc tính đều có phương thức get/set, và viết ứng dụng Main.

![Sơ đồ lớp Bài 4.1](./assets/uml/uml01.png)

Lớp trừu tượng Lecturer: biểu diễn một giảng viên

+ 1 thuộc tính protected: name (họ tên).

+ phương thức khởi tạo Lecturer(String name): khởi tạo thuộc tính theo tham số.

+ 2 phương thức trừu tượng: getType() trả về loại giảng viên, getHours() trả về giờ dạy.

+ phương thức toString(): trả về chuỗi dạng &lt;name&gt; - &lt;getType()&gt; - &lt;getHours()&gt;, giờ dạy lấy 1 chữ số thập phân, vd, "Tran Trong Khanh - FullTime - 285.0".

Lớp FullTimeLecturer: kế thừa lớp Lecturer, biểu diễn giảng viên cơ hữu

+ 3 thuộc tính riêng kiểu double (private): classHours (giờ lên lớp), guideHours (giờ hướng dẫn đồ án), reducedHours (giờ được giảm).

+ phương thức khởi tạo 4 tham số: gọi super(name), khởi tạo 3 thuộc tính riêng.

+ ghi đè getType(): trả về "FullTime"; ghi đè getHours(): trả về classHours + guideHours - reducedHours.

Lớp VisitingLecturer: kế thừa lớp Lecturer, biểu diễn giảng viên thỉnh giảng

+ 2 thuộc tính riêng kiểu double (private): weeks (số tuần dạy), hoursPerWeek (số giờ mỗi tuần).

+ phương thức khởi tạo 3 tham số: gọi super(name), khởi tạo 2 thuộc tính riêng.

+ ghi đè getType(): trả về "Visiting"; ghi đè getHours(): trả về weeks × hoursPerWeek.

Viết ứng dụng Main thực hiện:

- Nhập n giảng viên (Gợi ý: Có thể dùng mảng Lecturer[]).
- In ra bảng giờ dạy theo đúng thứ tự nhập, mỗi giảng viên trên 1 dòng theo toString().

**Input Format**

- Dòng 1: số nguyên n là số lượng giảng viên.
- n dòng còn lại, mỗi dòng là 1 giảng viên:
  - Bắt đầu bằng F — cơ hữu: F "Họ tên" classHours guideHours reducedHours
  - Bắt đầu bằng V — thỉnh giảng: V "Họ tên" weeks hoursPerWeek

Họ tên luôn nằm trong cặp dấu nháy kép và có thể chứa dấu cách. Các trường cách nhau bởi 1 dấu cách.

**Constraints**

- 0 < n ≤ 100; các số là số thực ≥ 0

**Output Format**

- n dòng, mỗi dòng theo định dạng — Họ tên - Loại giảng viên - Giờ dạy.
- Loại giảng viên là FullTime hoặc Visiting, giờ dạy lấy 1 chữ số thập phân (ví dụ: 285.0).

Gợi ý: tách 1 dòng bằng String[] p = line.split("\""); p[1] là tên, p[2].trim().split(" ") là các số.

**For example:**

<table>
  <thead>
    <tr>
      <th>Input</th>
      <th>Result</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td><pre><code>2
F "Tran Trong Khanh" 270.0 45.0 30.0
V "Nguyen Van An" 15.0 4.5</code></pre></td>
      <td><pre><code>Tran Trong Khanh - FullTime - 285.0
Nguyen Van An - Visiting - 67.5</code></pre></td>
    </tr>
    <tr>
      <td><pre><code>3
V "Tran Thi Binh" 10.0 3.0
F "Ho Thi Huong Thom" 240.0 30.0 22.5
F "Vo Van Thuong" 300.0 15.0 0.0</code></pre></td>
      <td><pre><code>Tran Thi Binh - Visiting - 30.0
Ho Thi Huong Thom - FullTime - 247.5
Vo Van Thuong - FullTime - 315.0</code></pre></td>
    </tr>
  </tbody>
</table>

**Test gọi trực tiếp các lớp:**

<table>
  <thead>
    <tr>
      <th>Test</th>
      <th>Result</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td><pre><code>Lecturer x = new FullTimeLecturer("Dang Van Nam", 345, 15, 45);
Lecturer y = new VisitingLecturer("Hoang Van Long", 16, 2.5);
System.out.println(x.getType() + " " + y.getType());
System.out.println(x);
System.out.println(y);</code></pre></td>
      <td><pre><code>FullTime Visiting
Dang Van Nam - FullTime - 315.0
Hoang Van Long - Visiting - 40.0</code></pre></td>
    </tr>
  </tbody>
</table>

**Bộ test bổ sung (Tự kiểm thử):**

<table>
  <thead>
    <tr>
      <th>STT</th>
      <th>Input / Test gọi trực tiếp</th>
      <th>Expected Output</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td align="center"><strong>1</strong></td>
      <td><pre><code>1
F "Pham Minh" 100.0 0.0 0.0</code></pre></td>
      <td><pre><code>Pham Minh - FullTime - 100.0</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>2</strong></td>
      <td><pre><code>3
F "Le Van A" 200.5 30.0 40.5
V "Bui Thi B" 0.0 5.0
V "Do Duc C" 12.5 3.5</code></pre></td>
      <td><pre><code>Le Van A - FullTime - 190.0
Bui Thi B - Visiting - 0.0
Do Duc C - Visiting - 43.8</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>3</strong></td>
      <td><pre><code>2
F "Nguyen Thi Hoa" 150.0 50.0 200.0
V "Tran Van Nam" 8.0 2.25</code></pre></td>
      <td><pre><code>Nguyen Thi Hoa - FullTime - 0.0
Tran Van Nam - Visiting - 18.0</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>4</strong></td>
      <td><strong><em>[Test gọi trực tiếp]</em></strong><pre><code>Lecturer a = new FullTimeLecturer("Ngo Minh", 200, 20, 15.5);
Lecturer b = new VisitingLecturer("Vu Lan", 10, 3.25);
System.out.println(a.getHours());
System.out.println(b);</code></pre></td>
      <td><pre><code>204.5
Vu Lan - Visiting - 32.5</code></pre></td>
    </tr>
  </tbody>
</table>

- [ ] Đã hoàn thành **Bài 4.1**

---

<a id="bai-4-2"></a>

### Bài 4.2. Cước Internet (in bảng kê)

Nhà mạng quản lý cước Internet của khách hàng, tiền tính bằng nghìn đồng. Có 2 loại InternetPlan:

- PackagePlan (gói cước trọn gói): cước = monthlyFee + equipmentFee - discount
- DataPlan (gói cước theo dung lượng): cước = usedData × pricePerGb

Cài đặt các lớp theo sơ đồ dưới đây (lớp cha trừu tượng + đa hình), mọi thuộc tính đều có phương thức get/set, và viết ứng dụng Main.

![Sơ đồ lớp Bài 4.2](./assets/uml/uml02.png)

Lớp trừu tượng InternetPlan: biểu diễn gói cước của một khách hàng

+ 1 thuộc tính protected: customer (tên khách hàng).

+ phương thức khởi tạo InternetPlan(String customer): khởi tạo thuộc tính theo tham số.

+ 2 phương thức trừu tượng: getType() trả về loại gói cước, getFee() trả về cước.

+ phương thức toString(): trả về chuỗi dạng &lt;customer&gt; - &lt;getType()&gt; - &lt;getFee()&gt;, cước lấy 1 chữ số thập phân, vd, "Nguyen Van An - Package - 250.0".

Lớp PackagePlan: kế thừa lớp InternetPlan, biểu diễn gói cước trọn gói

+ 3 thuộc tính riêng kiểu double (private): monthlyFee (cước tháng), equipmentFee (phí thuê thiết bị), discount (tiền giảm giá).

+ phương thức khởi tạo 4 tham số: gọi super(customer), khởi tạo 3 thuộc tính riêng.

+ ghi đè getType(): trả về "Package"; ghi đè getFee(): trả về monthlyFee + equipmentFee - discount.

Lớp DataPlan: kế thừa lớp InternetPlan, biểu diễn gói cước theo dung lượng

+ 2 thuộc tính riêng kiểu double (private): usedData (dung lượng đã dùng, GB), pricePerGb (đơn giá mỗi GB).

+ phương thức khởi tạo 3 tham số: gọi super(customer), khởi tạo 2 thuộc tính riêng.

+ ghi đè getType(): trả về "Data"; ghi đè getFee(): trả về usedData × pricePerGb.

Viết ứng dụng Main thực hiện:

- Nhập n khách hàng (Gợi ý: Có thể dùng mảng InternetPlan[]).
- In ra bảng cước theo đúng thứ tự nhập, mỗi khách hàng trên 1 dòng theo toString().

**Input Format**

- Dòng 1: số nguyên n là số lượng khách hàng.
- n dòng còn lại, mỗi dòng là 1 khách hàng:
  - Bắt đầu bằng P — trọn gói: P "Tên khách hàng" monthlyFee equipmentFee discount
  - Bắt đầu bằng D — theo dung lượng: D "Tên khách hàng" usedData pricePerGb

Tên khách hàng luôn nằm trong cặp dấu nháy kép và có thể chứa dấu cách. Các trường cách nhau bởi 1 dấu cách.

**Constraints**

- 0 < n ≤ 100; các số là số thực ≥ 0

**Output Format**

- n dòng, mỗi dòng theo định dạng — Tên khách hàng - Loại gói cước - Cước.
- Loại gói cước là Package hoặc Data, cước lấy 1 chữ số thập phân (ví dụ: 250.0).

Gợi ý: tách 1 dòng bằng String[] p = line.split("\""); p[1] là tên, p[2].trim().split(" ") là các số.

**For example:**

<table>
  <thead>
    <tr>
      <th>Input</th>
      <th>Result</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td><pre><code>2
P "Nguyen Van An" 220.0 50.0 20.0
D "Quan ca phe Bien Xanh" 35.5 4.0</code></pre></td>
      <td><pre><code>Nguyen Van An - Package - 250.0
Quan ca phe Bien Xanh - Data - 142.0</code></pre></td>
    </tr>
    <tr>
      <td><pre><code>3
D "Le Van Cuong" 120.0 3.5
P "Cong ty Hai Dang" 650.0 100.0 75.5
D "Vu Duc Hai" 64.0 4.5</code></pre></td>
      <td><pre><code>Le Van Cuong - Data - 420.0
Cong ty Hai Dang - Package - 674.5
Vu Duc Hai - Data - 288.0</code></pre></td>
    </tr>
  </tbody>
</table>

**Test gọi trực tiếp các lớp:**

<table>
  <thead>
    <tr>
      <th>Test</th>
      <th>Result</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td><pre><code>InternetPlan x = new PackagePlan("Vu Duc Hai", 520, 110, 16.5);
InternetPlan y = new DataPlan("Hoang Van Long", 92, 4.5);
System.out.println(x.getType() + " " + y.getType());
System.out.println(x);
System.out.println(y);</code></pre></td>
      <td><pre><code>Package Data
Vu Duc Hai - Package - 613.5
Hoang Van Long - Data - 414.0</code></pre></td>
    </tr>
  </tbody>
</table>

**Bộ test bổ sung (Tự kiểm thử):**

<table>
  <thead>
    <tr>
      <th>STT</th>
      <th>Input / Test gọi trực tiếp</th>
      <th>Expected Output</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td align="center"><strong>1</strong></td>
      <td><pre><code>1
D "Ho Gia Dinh" 0.0 5.0</code></pre></td>
      <td><pre><code>Ho Gia Dinh - Data - 0.0</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>2</strong></td>
      <td><pre><code>3
P "Cong ty A" 500.0 0.0 500.0
D "Cua hang B" 10.5 3.5
P "Nha tro C" 180.0 30.5 10.0</code></pre></td>
      <td><pre><code>Cong ty A - Package - 0.0
Cua hang B - Data - 36.8
Nha tro C - Package - 200.5</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>3</strong></td>
      <td><pre><code>2
D "Khach san Bien" 250.0 2.75
P "Van phong X" 1200.0 150.0 100.5</code></pre></td>
      <td><pre><code>Khach san Bien - Data - 687.5
Van phong X - Package - 1249.5</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>4</strong></td>
      <td><strong><em>[Test gọi trực tiếp]</em></strong><pre><code>InternetPlan p = new PackagePlan("Tran Anh", 300, 40, 25.5);
InternetPlan d = new DataPlan("Le Mai", 15, 2.5);
System.out.println(p);
System.out.println(d.getType() + ": " + d.getFee());</code></pre></td>
      <td><pre><code>Tran Anh - Package - 314.5
Data: 37.5</code></pre></td>
    </tr>
  </tbody>
</table>

- [ ] Đã hoàn thành **Bài 4.2**

### Dạng 2: Thống kê theo loại

---

<a id="bai-4-3"></a>

### Bài 4.3. Giờ chuẩn lớp tín chỉ (thống kê theo loại)

Khoa Công nghệ thông tin quy đổi giờ chuẩn cho các lớp tín chỉ. Có 2 loại CourseClass:

- TheoryClass (lớp lý thuyết): giờ chuẩn = periods × factor
- PracticeClass (lớp thực hành): giờ chuẩn = periods × 0.5 + setupHours

Cài đặt các lớp theo sơ đồ dưới đây (lớp cha trừu tượng + đa hình), mọi thuộc tính đều có phương thức get/set, và viết ứng dụng Main.

![Sơ đồ lớp Bài 4.3](./assets/uml/uml03.png)

Lớp trừu tượng CourseClass: biểu diễn một lớp tín chỉ

+ 2 thuộc tính protected: name (tên lớp), periods (số tiết).

+ phương thức khởi tạo CourseClass(String name, double periods): khởi tạo các thuộc tính theo tham số.

+ phương thức trừu tượng getHours(): trả về giờ chuẩn của lớp (kiểu double).

Lớp TheoryClass: kế thừa lớp CourseClass, biểu diễn lớp lý thuyết

+ 1 thuộc tính riêng kiểu double (private): factor (hệ số lớp).

+ phương thức khởi tạo 3 tham số: gọi super(name, periods), khởi tạo thuộc tính riêng.

+ ghi đè getHours(): trả về periods × factor.

Lớp PracticeClass: kế thừa lớp CourseClass, biểu diễn lớp thực hành

+ 1 thuộc tính riêng kiểu double (private): setupHours (giờ chuẩn bị phòng máy).

+ phương thức khởi tạo 3 tham số: gọi super(name, periods), khởi tạo thuộc tính riêng.

+ ghi đè getHours(): trả về periods × 0.5 + setupHours.

Viết ứng dụng Main thực hiện:

- Nhập n lớp (Gợi ý: Có thể dùng mảng CourseClass[]).
- In số lớp và tổng giờ chuẩn của từng loại.
- In tổng giờ chuẩn của tất cả các lớp.

**Input Format**

- Dòng 1: số nguyên n là số lượng lớp.
- n dòng còn lại, mỗi dòng là 1 lớp:
  - Bắt đầu bằng T — lý thuyết: T;name;periods;factor
  - Bắt đầu bằng P — thực hành: P;name;periods;setupHours

Các trường cách nhau bởi dấu chấm phẩy (;), không có dấu cách thừa.

**Constraints**

- 0 < n ≤ 100; name là xâu không rỗng, không chứa dấu chấm phẩy; các số là số thực ≥ 0

**Output Format**

Gồm 3 dòng, giờ chuẩn lấy 1 chữ số thập phân:

- Theory: &lt;số lớp&gt; - &lt;tổng giờ chuẩn&gt;
- Practice: &lt;số lớp&gt; - &lt;tổng giờ chuẩn&gt;
- Total: &lt;tổng giờ chuẩn của tất cả các lớp&gt;

Gợi ý: tách 1 dòng bằng String[] v = line.split(";"); dùng instanceof để biết lớp thuộc loại nào.

**For example:**

<table>
  <thead>
    <tr>
      <th>Input</th>
      <th>Result</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td><pre><code>4
T;An ninh mang (N01);45.0;1.2
P;An ninh mang (N01.TH1);30.0;5.0
T;Java co ban (N03);45.0;1.0
P;Mang may tinh (N02.TH1);30.0;7.5</code></pre></td>
      <td><pre><code>Theory: 2 - 99.0
Practice: 2 - 42.5
Total: 141.5</code></pre></td>
    </tr>
    <tr>
      <td><pre><code>2
P;Thiet ke va quan tri mang (N03.TH1);30.0;6.0
P;An ninh mang (N02.TH1);15.0;4.5</code></pre></td>
      <td><pre><code>Theory: 0 - 0.0
Practice: 2 - 33.0
Total: 33.0</code></pre></td>
    </tr>
  </tbody>
</table>

**Test gọi trực tiếp các lớp:**

<table>
  <thead>
    <tr>
      <th>Test</th>
      <th>Result</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td><pre><code>CourseClass x = new TheoryClass("Java co ban (N06)", 60, 1.2);
CourseClass y = new PracticeClass("Thuong mai dien tu (N06)", 15, 1.5);
System.out.println(String.format("%.1f", x.getHours()));
System.out.println(String.format("%.1f", y.getHours()));</code></pre></td>
      <td><pre><code>72.0
9.0</code></pre></td>
    </tr>
  </tbody>
</table>

**Bộ test bổ sung (Tự kiểm thử):**

<table>
  <thead>
    <tr>
      <th>STT</th>
      <th>Input / Test gọi trực tiếp</th>
      <th>Expected Output</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td align="center"><strong>1</strong></td>
      <td><pre><code>2
T;Co so du lieu (N01);45.0;1.5
T;Mang may tinh (N02);30.0;1.0</code></pre></td>
      <td><pre><code>Theory: 2 - 97.5
Practice: 0 - 0.0
Total: 97.5</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>2</strong></td>
      <td><pre><code>1
P;Lap trinh Java (N01.TH1);0.0;4.5</code></pre></td>
      <td><pre><code>Theory: 0 - 0.0
Practice: 1 - 4.5
Total: 4.5</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>3</strong></td>
      <td><pre><code>3
T;Toan roi rac;60.0;1.1
P;CSDL (TH1);30.0;0.0
P;Mang (TH2);45.0;6.5</code></pre></td>
      <td><pre><code>Theory: 1 - 66.0
Practice: 2 - 44.0
Total: 110.0</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>4</strong></td>
      <td><strong><em>[Test gọi trực tiếp]</em></strong><pre><code>CourseClass t = new TheoryClass("CTDL", 45, 1.4);
CourseClass p = new PracticeClass("CTDL TH", 30, 2.5);
System.out.printf("%.1f %.1f", t.getHours(), p.getHours());</code></pre></td>
      <td><pre><code>63.0 17.5</code></pre></td>
    </tr>
  </tbody>
</table>

- [ ] Đã hoàn thành **Bài 4.3**

---

<a id="bai-4-4"></a>

### Bài 4.4. Cước giao hàng (thống kê theo loại)

Công ty giao hàng quản lý cước các đơn hàng, tiền tính bằng nghìn đồng. Có 2 loại Shipment:

- StandardShipment (đơn giao thường): cước = weight × pricePerKg
- ExpressShipment (đơn giao nhanh): cước = weight × 30 + urgentFee

Cài đặt các lớp theo sơ đồ dưới đây (lớp cha trừu tượng + đa hình), mọi thuộc tính đều có phương thức get/set, và viết ứng dụng Main.

![Sơ đồ lớp Bài 4.4](./assets/uml/uml04.png)

Lớp trừu tượng Shipment: biểu diễn một đơn hàng

+ 2 thuộc tính protected: code (mã đơn), weight (khối lượng, kg).

+ phương thức khởi tạo Shipment(String code, double weight): khởi tạo các thuộc tính theo tham số.

+ phương thức trừu tượng getCost(): trả về cước của đơn (kiểu double).

Lớp StandardShipment: kế thừa lớp Shipment, biểu diễn đơn giao thường

+ 1 thuộc tính riêng kiểu double (private): pricePerKg (đơn giá mỗi kg).

+ phương thức khởi tạo 3 tham số: gọi super(code, weight), khởi tạo thuộc tính riêng.

+ ghi đè getCost(): trả về weight × pricePerKg.

Lớp ExpressShipment: kế thừa lớp Shipment, biểu diễn đơn giao nhanh

+ 1 thuộc tính riêng kiểu double (private): urgentFee (phí giao gấp).

+ phương thức khởi tạo 3 tham số: gọi super(code, weight), khởi tạo thuộc tính riêng.

+ ghi đè getCost(): trả về weight × 30 + urgentFee.

Viết ứng dụng Main thực hiện:

- Nhập n đơn (Gợi ý: Có thể dùng mảng Shipment[]).
- In số đơn và tổng cước của từng loại.
- In tổng cước của tất cả các đơn.

**Input Format**

- Dòng 1: số nguyên n là số lượng đơn.
- n dòng còn lại, mỗi dòng là 1 đơn:
  - Bắt đầu bằng S — giao thường: S;code;weight;pricePerKg
  - Bắt đầu bằng E — giao nhanh: E;code;weight;urgentFee

Các trường cách nhau bởi dấu chấm phẩy (;), không có dấu cách thừa.

**Constraints**

- 0 < n ≤ 100; code là xâu không rỗng, không chứa dấu chấm phẩy; các số là số thực ≥ 0

**Output Format**

Gồm 3 dòng, cước lấy 1 chữ số thập phân:

- Standard: &lt;số đơn&gt; - &lt;tổng cước&gt;
- Express: &lt;số đơn&gt; - &lt;tổng cước&gt;
- Total: &lt;tổng cước của tất cả các đơn&gt;

Gợi ý: tách 1 dòng bằng String[] v = line.split(";"); dùng instanceof để biết đơn thuộc loại nào.

**For example:**

<table>
  <thead>
    <tr>
      <th>Input</th>
      <th>Result</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td><pre><code>4
S;DH01;12.5;8.0
E;DH02;3.0;25.0
S;DH03;4.0;9.5
E;DH04;1.5;40.0</code></pre></td>
      <td><pre><code>Standard: 2 - 138.0
Express: 2 - 200.0
Total: 338.0</code></pre></td>
    </tr>
    <tr>
      <td><pre><code>2
E;DH11;2.0;35.5
E;DH12;5.0;20.0</code></pre></td>
      <td><pre><code>Standard: 0 - 0.0
Express: 2 - 265.5
Total: 265.5</code></pre></td>
    </tr>
  </tbody>
</table>

**Test gọi trực tiếp các lớp:**

<table>
  <thead>
    <tr>
      <th>Test</th>
      <th>Result</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td><pre><code>Shipment x = new StandardShipment("DH36", 10, 8.5);
Shipment y = new ExpressShipment("DH38", 16, 2.5);
System.out.println(String.format("%.1f", x.getCost()));
System.out.println(String.format("%.1f", y.getCost()));</code></pre></td>
      <td><pre><code>85.0
482.5</code></pre></td>
    </tr>
  </tbody>
</table>

**Bộ test bổ sung (Tự kiểm thử):**

<table>
  <thead>
    <tr>
      <th>STT</th>
      <th>Input / Test gọi trực tiếp</th>
      <th>Expected Output</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td align="center"><strong>1</strong></td>
      <td><pre><code>2
S;DH100;10.0;12.5
S;DH101;5.0;8.0</code></pre></td>
      <td><pre><code>Standard: 2 - 165.0
Express: 0 - 0.0
Total: 165.0</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>2</strong></td>
      <td><pre><code>1
E;DH200;0.0;50.0</code></pre></td>
      <td><pre><code>Standard: 0 - 0.0
Express: 1 - 50.0
Total: 50.0</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>3</strong></td>
      <td><pre><code>3
S;DH301;2.5;15.0
E;DH302;4.0;0.0
E;DH303;1.5;20.5</code></pre></td>
      <td><pre><code>Standard: 1 - 37.5
Express: 2 - 185.5
Total: 223.0</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>4</strong></td>
      <td><strong><em>[Test gọi trực tiếp]</em></strong><pre><code>Shipment s = new StandardShipment("DH99", 8.5, 6.0);
Shipment e = new ExpressShipment("DH88", 2.0, 15.5);
System.out.printf("%.1f %.1f", s.getCost(), e.getCost());</code></pre></td>
      <td><pre><code>51.0 75.5</code></pre></td>
    </tr>
  </tbody>
</table>

- [ ] Đã hoàn thành **Bài 4.4**

### Dạng 3: Tìm cao nhất

---

<a id="bai-4-5"></a>

### Bài 4.5. Phí hội viên phòng gym (tìm cao nhất)

Phòng gym quản lý phí của hội viên, tiền tính bằng nghìn đồng. Có 2 loại Member:

- BasicMember (hội viên thường): phí 1 tháng = 300 + lockerFee
- VipMember (hội viên VIP): phí 1 tháng = 500 + trainerFee

Cài đặt các lớp theo sơ đồ dưới đây (lớp cha trừu tượng + đa hình), mọi thuộc tính đều có phương thức get/set, và viết ứng dụng Main.

![Sơ đồ lớp Bài 4.5](./assets/uml/uml05.png)

Lớp trừu tượng Member: biểu diễn một hội viên

+ 2 thuộc tính protected: name (họ tên), months (số tháng đăng ký).

+ phương thức khởi tạo Member(String name, int months): khởi tạo các thuộc tính theo tham số.

+ 2 phương thức trừu tượng: getType() trả về loại hội viên, getMonthlyFee() trả về phí 1 tháng.

+ phương thức getTotal(): trả về tổng phí = getMonthlyFee() × months (viết ở lớp cha, dùng chung cho 2 lớp con).

+ phương thức toString(): trả về chuỗi dạng &lt;name&gt; - &lt;getType()&gt; - &lt;getTotal()&gt;, tổng phí lấy 1 chữ số thập phân, vd, "Nguyen Van An - Basic - 3500.0".

Lớp BasicMember: kế thừa lớp Member, biểu diễn hội viên thường

+ 1 thuộc tính riêng kiểu double (private): lockerFee (phí thuê tủ đồ mỗi tháng).

+ phương thức khởi tạo 3 tham số: gọi super(name, months), khởi tạo thuộc tính riêng.

+ ghi đè getType(): trả về "Basic"; ghi đè getMonthlyFee(): trả về 300 + lockerFee.

Lớp VipMember: kế thừa lớp Member, biểu diễn hội viên VIP

+ 1 thuộc tính riêng kiểu double (private): trainerFee (phí huấn luyện viên mỗi tháng).

+ phương thức khởi tạo 3 tham số: gọi super(name, months), khởi tạo thuộc tính riêng.

+ ghi đè getType(): trả về "Vip"; ghi đè getMonthlyFee(): trả về 500 + trainerFee.

Viết ứng dụng Main thực hiện:

- Nhập n hội viên (Gợi ý: Có thể dùng mảng Member[]).
- In ra hội viên có getTotal() cao nhất theo toString(). Nếu có nhiều hội viên cùng cao nhất, lấy hội viên nhập trước.

**Input Format**

- Dòng 1: số nguyên n là số lượng hội viên.
- n dòng còn lại, mỗi dòng là 1 hội viên:
  - Bắt đầu bằng B — hội viên thường: B[Tab]name[Tab]months[Tab]lockerFee
  - Bắt đầu bằng V — hội viên VIP: V[Tab]name[Tab]months[Tab]trainerFee

[Tab] là 1 dấu Tab ngăn cách các trường.

**Constraints**

- 0 < n ≤ 100; months là số nguyên > 0; lockerFee, trainerFee là số thực ≥ 0

**Output Format**

- 1 dòng: hội viên có tổng phí cao nhất, in theo toString().

Gợi ý: tách 1 dòng bằng String[] v = line.split("\t");

**For example:**

<table>
  <thead>
    <tr>
      <th>Input</th>
      <th>Result</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td><pre><code>3
B	Nguyen Van An	10	50.0
V	Tran Thi Binh	3	400.0
B	Le Van Cuong	2	0.0</code></pre></td>
      <td><pre><code>Nguyen Van An - Basic - 3500.0</code></pre></td>
    </tr>
    <tr>
      <td><pre><code>3
V	Pham Thu Dung	4	250.0
B	Vu Duc Hai	10	0.0
B	Do Minh Khoa	5	80.5</code></pre></td>
      <td><pre><code>Pham Thu Dung - Vip - 3000.0</code></pre></td>
    </tr>
  </tbody>
</table>

**Test gọi trực tiếp các lớp:**

<table>
  <thead>
    <tr>
      <th>Test</th>
      <th>Result</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td><pre><code>Member x = new BasicMember("Bui Thi Mai", 6, 44);
Member y = new VipMember("Le Thi Hoa", 1, 80);
System.out.println(x.getType() + " " + y.getType());
System.out.println(x);
System.out.println(y);</code></pre></td>
      <td><pre><code>Basic Vip
Bui Thi Mai - Basic - 2064.0
Le Thi Hoa - Vip - 580.0</code></pre></td>
    </tr>
  </tbody>
</table>

**Bộ test bổ sung (Tự kiểm thử):**

<table>
  <thead>
    <tr>
      <th>STT</th>
      <th>Input / Test gọi trực tiếp</th>
      <th>Expected Output</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td align="center"><strong>1</strong></td>
      <td><pre><code>1
B	Tran An	1	0.0</code></pre></td>
      <td><pre><code>Tran An - Basic - 300.0</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>2</strong></td>
      <td><pre><code>3
B	Le Binh	2	200.0
V	Nguyen Cuong	2	0.0
B	Pham Dung	1	700.0</code></pre></td>
      <td><pre><code>Le Binh - Basic - 1000.0</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>3</strong></td>
      <td><pre><code>3
V	Vu Em	6	100.0
B	Do Giang	12	0.0
V	Dang Hoa	5	220.0</code></pre></td>
      <td><pre><code>Vu Em - Vip - 3600.0</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>4</strong></td>
      <td><strong><em>[Test gọi trực tiếp]</em></strong><pre><code>Member a = new BasicMember("Minh", 4, 25.5);
Member b = new VipMember("Lan", 3, 100.0);
System.out.println(a.getMonthlyFee() + " " + a.getTotal());
System.out.println(b);</code></pre></td>
      <td><pre><code>325.5 1302.0
Lan - Vip - 1800.0</code></pre></td>
    </tr>
  </tbody>
</table>

- [ ] Đã hoàn thành **Bài 4.5**

---

<a id="bai-4-6"></a>

### Bài 4.6. Phí thuê xe (tìm cao nhất)

Cửa hàng cho thuê xe quản lý phí của các hợp đồng, tiền tính bằng nghìn đồng. Có 2 loại Rental:

- CarRental (hợp đồng thuê ô tô): phí 1 ngày = 800 + insuranceFee
- MotorbikeRental (hợp đồng thuê xe máy): phí 1 ngày = 150 + helmetFee

Cài đặt các lớp theo sơ đồ dưới đây (lớp cha trừu tượng + đa hình), mọi thuộc tính đều có phương thức get/set, và viết ứng dụng Main.

![Sơ đồ lớp Bài 4.6](./assets/uml/uml06.png)

Lớp trừu tượng Rental: biểu diễn một hợp đồng thuê xe

+ 2 thuộc tính protected: customer (tên khách hàng), days (số ngày thuê).

+ phương thức khởi tạo Rental(String customer, int days): khởi tạo các thuộc tính theo tham số.

+ 2 phương thức trừu tượng: getType() trả về loại hợp đồng, getDailyFee() trả về phí 1 ngày.

+ phương thức getTotal(): trả về tổng phí = getDailyFee() × days (viết ở lớp cha, dùng chung cho 2 lớp con).

+ phương thức toString(): trả về chuỗi dạng &lt;customer&gt; - &lt;getType()&gt; - &lt;getTotal()&gt;, tổng phí lấy 1 chữ số thập phân, vd, "Tran Thi Binh - Motorbike - 2040.0".

Lớp CarRental: kế thừa lớp Rental, biểu diễn hợp đồng thuê ô tô

+ 1 thuộc tính riêng kiểu double (private): insuranceFee (phí bảo hiểm mỗi ngày).

+ phương thức khởi tạo 3 tham số: gọi super(customer, days), khởi tạo thuộc tính riêng.

+ ghi đè getType(): trả về "Car"; ghi đè getDailyFee(): trả về 800 + insuranceFee.

Lớp MotorbikeRental: kế thừa lớp Rental, biểu diễn hợp đồng thuê xe máy

+ 1 thuộc tính riêng kiểu double (private): helmetFee (phí thuê mũ bảo hiểm mỗi ngày).

+ phương thức khởi tạo 3 tham số: gọi super(customer, days), khởi tạo thuộc tính riêng.

+ ghi đè getType(): trả về "Motorbike"; ghi đè getDailyFee(): trả về 150 + helmetFee.

Viết ứng dụng Main thực hiện:

- Nhập n hợp đồng (Gợi ý: Có thể dùng mảng Rental[]).
- In ra hợp đồng có getTotal() cao nhất theo toString(). Nếu có nhiều hợp đồng cùng cao nhất, lấy hợp đồng nhập trước.

**Input Format**

- Dòng 1: số nguyên n là số lượng hợp đồng.
- n dòng còn lại, mỗi dòng là 1 hợp đồng:
  - Bắt đầu bằng C — thuê ô tô: C[Tab]customer[Tab]days[Tab]insuranceFee
  - Bắt đầu bằng M — thuê xe máy: M[Tab]customer[Tab]days[Tab]helmetFee

[Tab] là 1 dấu Tab ngăn cách các trường.

**Constraints**

- 0 < n ≤ 100; days là số nguyên > 0; insuranceFee, helmetFee là số thực ≥ 0

**Output Format**

- 1 dòng: hợp đồng có tổng phí cao nhất, in theo toString().

Gợi ý: tách 1 dòng bằng String[] v = line.split("\t");

**For example:**

<table>
  <thead>
    <tr>
      <th>Input</th>
      <th>Result</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td><pre><code>3
C	Nguyen Van An	2	100.0
M	Tran Thi Binh	12	20.0
M	Le Van Cuong	5	0.0</code></pre></td>
      <td><pre><code>Tran Thi Binh - Motorbike - 2040.0</code></pre></td>
    </tr>
    <tr>
      <td><pre><code>3
C	Pham Thu Dung	2	50.0
M	Vu Duc Hai	10	20.0
M	Do Minh Khoa	4	15.5</code></pre></td>
      <td><pre><code>Pham Thu Dung - Car - 1700.0</code></pre></td>
    </tr>
  </tbody>
</table>

**Test gọi trực tiếp các lớp:**

<table>
  <thead>
    <tr>
      <th>Test</th>
      <th>Result</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td><pre><code>Rental x = new CarRental("Do Minh Khoa", 9, 190);
Rental y = new MotorbikeRental("Tran Van Hai", 10, 5);
System.out.println(x.getType() + " " + y.getType());
System.out.println(x);
System.out.println(y);</code></pre></td>
      <td><pre><code>Car Motorbike
Do Minh Khoa - Car - 8910.0
Tran Van Hai - Motorbike - 1550.0</code></pre></td>
    </tr>
  </tbody>
</table>

**Bộ test bổ sung (Tự kiểm thử):**

<table>
  <thead>
    <tr>
      <th>STT</th>
      <th>Input / Test gọi trực tiếp</th>
      <th>Expected Output</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td align="center"><strong>1</strong></td>
      <td><pre><code>1
M	Hoang Nam	1	0.0</code></pre></td>
      <td><pre><code>Hoang Nam - Motorbike - 150.0</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>2</strong></td>
      <td><pre><code>3
C	Tran Anh	1	100.0
M	Le Binh	5	30.0
C	Pham Cuong	1	100.0</code></pre></td>
      <td><pre><code>Tran Anh - Car - 900.0</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>3</strong></td>
      <td><pre><code>3
M	Vu Dung	10	50.0
C	Do Giang	2	200.0
M	Bui Hoa	20	0.0</code></pre></td>
      <td><pre><code>Bui Hoa - Motorbike - 3000.0</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>4</strong></td>
      <td><strong><em>[Test gọi trực tiếp]</em></strong><pre><code>Rental a = new CarRental("Khoa", 3, 150.0);
Rental b = new MotorbikeRental("Mai", 5, 25.5);
System.out.println(a.getDailyFee() + " " + a.getTotal());
System.out.println(b);</code></pre></td>
      <td><pre><code>950.0 2850.0
Mai - Motorbike - 877.5</code></pre></td>
    </tr>
  </tbody>
</table>

- [ ] Đã hoàn thành **Bài 4.6**

---

<a id="phan-5"></a>

## PHẦN V. COMPARABLE VÀ DANH SÁCH ĐỐI TƯỢNG (Câu 5 – 3 điểm | Bài 5.1 – 5.6)

Tên lớp, tên phương thức phải đúng như sơ đồ vì có test gọi trực tiếp các lớp. Nộp tất cả các lớp trong 1 lần, lớp chính tên là Main.

### Dạng 1: Sắp xếp tăng dần

---

<a id="bai-5-1"></a>

### Bài 5.1. Danh sách môn học (tăng dần)

Khoa Công nghệ thông tin quản lý tổng số tiết của các môn học. Cài đặt các lớp theo sơ đồ dưới đây, mọi thuộc tính đều có phương thức get/set, và viết ứng dụng Main.

![Sơ đồ lớp Bài 5.1](./assets/uml/uml07.png)

Lớp MonHoc (implements Comparable&lt;MonHoc&gt;): biểu diễn một môn học chỉ có lý thuyết

+ 3 thuộc tính protected: tenMon (tên môn), soTiet (số tiết của 1 lớp), soLop (số lớp).

+ phương thức khởi tạo 3 tham số: khởi tạo các thuộc tính theo tham số.

+ phương thức tongTiet(): trả về tổng số tiết = soTiet * soLop.

+ phương thức toString(): trả về chuỗi dạng MonHoc(&lt;tenMon&gt;, &lt;soTiet&gt;, &lt;soLop&gt;, &lt;tongTiet()&gt;).

+ phương thức compareTo(MonHoc that): so sánh theo tongTiet(), trả về -1 nếu this nhỏ hơn that, 1 nếu this lớn hơn that, 0 nếu bằng nhau.

Lớp MonHocThucHanh: kế thừa lớp MonHoc, biểu diễn môn học có thêm thực hành

+ 1 thuộc tính riêng kiểu int (private): tietThucHanh (tổng số tiết thực hành).

+ phương thức khởi tạo 4 tham số: gọi super(...), khởi tạo thuộc tính riêng.

+ ghi đè tongTiet(): trả về tổng số tiết tính theo lớp cha cộng tietThucHanh.

+ ghi đè toString(): trả về chuỗi dạng MonHocThucHanh(&lt;tenMon&gt;, &lt;soTiet&gt;, &lt;soLop&gt;, &lt;tietThucHanh&gt;, &lt;tongTiet()&gt;).

Viết ứng dụng Main thực hiện:

- Nhập mảng/List gồm n MonHoc/MonHocThucHanh.
- Sắp xếp mảng/List tăng dần theo tongTiet().
- In mảng/List đã sắp xếp, mỗi môn học trên 1 dòng theo toString().

**Input Format**

- Dòng 1: số nguyên n là số lượng môn học.
- n dòng còn lại: mỗi dòng là 1 môn học, các trường cách nhau bởi 1 dấu Tab:
  - Nếu dòng gồm 3 trường (tenMon, soTiet, soLop) thì đây là 1 MonHoc.
  - Nếu dòng gồm 4 trường (thêm tietThucHanh) thì đây là 1 MonHocThucHanh.

**Constraints**

- 0 < n ≤ 100; các số là số nguyên dương
- Tổng số tiết của các môn học khác nhau

**Output Format**

- n dòng: mỗi môn học trên 1 dòng, in theo toString() của lớp tương ứng.

Gợi ý: tách 1 dòng bằng String[] t = line.split("\t"); t.length cho biết dòng thuộc lớp nào. Sắp xếp: Collections.sort(list);

**For example:**

<table>
  <thead>
    <tr>
      <th>Input</th>
      <th>Result</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td><pre><code>4
Java co ban	45	6
An ninh mang	30	3	90
Thuong mai dien tu	45	2
Mang may tinh	30	5	75</code></pre></td>
      <td><pre><code>MonHoc(Thuong mai dien tu, 45, 2, 90)
MonHocThucHanh(An ninh mang, 30, 3, 90, 180)
MonHocThucHanh(Mang may tinh, 30, 5, 75, 225)
MonHoc(Java co ban, 45, 6, 270)</code></pre></td>
    </tr>
    <tr>
      <td><pre><code>3
Thiet ke va quan tri mang	30	3	60
An ninh mang	30	2	15
Java co ban	45	3</code></pre></td>
      <td><pre><code>MonHocThucHanh(An ninh mang, 30, 2, 15, 75)
MonHoc(Java co ban, 45, 3, 135)
MonHocThucHanh(Thiet ke va quan tri mang, 30, 3, 60, 150)</code></pre></td>
    </tr>
  </tbody>
</table>

**Test gọi trực tiếp các lớp:**

<table>
  <thead>
    <tr>
      <th>Test</th>
      <th>Result</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td><pre><code>MonHoc x = new MonHoc("Do hoa may tinh", 60, 8);
MonHoc y = new MonHocThucHanh("Toan roi rac", 15, 7, 85);
System.out.println(x);
System.out.println(y);
System.out.println(Integer.signum(x.compareTo(y)));</code></pre></td>
      <td><pre><code>MonHoc(Do hoa may tinh, 60, 8, 480)
MonHocThucHanh(Toan roi rac, 15, 7, 85, 190)
1</code></pre></td>
    </tr>
  </tbody>
</table>

**Bộ test bổ sung (Tự kiểm thử):**

<table>
  <thead>
    <tr>
      <th>STT</th>
      <th>Input / Test gọi trực tiếp</th>
      <th>Expected Output</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td align="center"><strong>1</strong></td>
      <td><pre><code>1
Co so du lieu	45	2</code></pre></td>
      <td><pre><code>MonHoc(Co so du lieu, 45, 2, 90)</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>2</strong></td>
      <td><pre><code>3
Tin dai cuong	30	4	20
Toan cao cap	45	2
Lap trinh C	30	3	60</code></pre></td>
      <td><pre><code>MonHoc(Toan cao cap, 45, 2, 90)
MonHocThucHanh(Tin dai cuong, 30, 4, 20, 140)
MonHocThucHanh(Lap trinh C, 30, 3, 60, 150)</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>3</strong></td>
      <td><pre><code>3
Kien truc may tinh	30	1	10
An toan thong tin	30	2	5
He dieu hanh	45	1</code></pre></td>
      <td><pre><code>MonHocThucHanh(Kien truc may tinh, 30, 1, 10, 40)
MonHoc(He dieu hanh, 45, 1, 45)
MonHocThucHanh(An toan thong tin, 30, 2, 5, 65)</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>4</strong></td>
      <td><strong><em>[Test gọi trực tiếp]</em></strong><pre><code>MonHoc a = new MonHoc("Mang", 30, 3);
MonHoc b = new MonHocThucHanh("Java", 30, 2, 30);
System.out.println(a.tongTiet() + " " + b.tongTiet());
System.out.println(Integer.signum(a.compareTo(b)));</code></pre></td>
      <td><pre><code>90 90
0</code></pre></td>
    </tr>
  </tbody>
</table>

- [ ] Đã hoàn thành **Bài 5.1**

---

<a id="bai-5-2"></a>

### Bài 5.2. Danh sách sản phẩm (tăng dần)

Cửa hàng quản lý thành tiền của các sản phẩm trong một hóa đơn, tiền tính bằng nghìn đồng. Cài đặt các lớp theo sơ đồ dưới đây, mọi thuộc tính đều có phương thức get/set, và viết ứng dụng Main.

![Sơ đồ lớp Bài 5.2](./assets/uml/uml08.png)

Lớp SanPham (implements Comparable&lt;SanPham&gt;): biểu diễn một sản phẩm

+ 3 thuộc tính protected: tenSp (tên sản phẩm), donGia (đơn giá), soLuong (số lượng).

+ phương thức khởi tạo 3 tham số: khởi tạo các thuộc tính theo tham số.

+ phương thức thanhTien(): trả về thành tiền = donGia * soLuong.

+ phương thức toString(): trả về chuỗi dạng SanPham(&lt;tenSp&gt;, &lt;donGia&gt;, &lt;soLuong&gt;, &lt;thanhTien()&gt;).

+ phương thức compareTo(SanPham that): so sánh theo thanhTien(), trả về -1 nếu this nhỏ hơn that, 1 nếu this lớn hơn that, 0 nếu bằng nhau.

Lớp SanPhamKhuyenMai: kế thừa lớp SanPham, biểu diễn sản phẩm khuyến mại

+ 1 thuộc tính riêng kiểu int (private): tienGiam (số tiền giảm).

+ phương thức khởi tạo 4 tham số: gọi super(...), khởi tạo thuộc tính riêng.

+ ghi đè thanhTien(): trả về thành tiền tính theo lớp cha trừ đi tienGiam.

+ ghi đè toString(): trả về chuỗi dạng SanPhamKhuyenMai(&lt;tenSp&gt;, &lt;donGia&gt;, &lt;soLuong&gt;, &lt;tienGiam&gt;, &lt;thanhTien()&gt;).

Viết ứng dụng Main thực hiện:

- Nhập mảng/List gồm n SanPham/SanPhamKhuyenMai.
- Sắp xếp mảng/List tăng dần theo thanhTien().
- In mảng/List đã sắp xếp, mỗi sản phẩm trên 1 dòng theo toString().

**Input Format**

- Dòng 1: số nguyên n là số lượng sản phẩm.
- n dòng còn lại: mỗi dòng là 1 sản phẩm, các trường cách nhau bởi 1 dấu Tab:
  - Nếu dòng gồm 3 trường (tenSp, donGia, soLuong) thì đây là 1 SanPham.
  - Nếu dòng gồm 4 trường (thêm tienGiam) thì đây là 1 SanPhamKhuyenMai.

**Constraints**

- 0 < n ≤ 100; các số là số nguyên dương, tienGiam < donGia * soLuong
- Thành tiền của các sản phẩm khác nhau

**Output Format**

- n dòng: mỗi sản phẩm trên 1 dòng, in theo toString() của lớp tương ứng.

Gợi ý: tách 1 dòng bằng String[] t = line.split("\t"); t.length cho biết dòng thuộc lớp nào. Sắp xếp: Collections.sort(list);

**For example:**

<table>
  <thead>
    <tr>
      <th>Input</th>
      <th>Result</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td><pre><code>4
Ban phim	250	4
Man hinh	2400	2	300
Chuot	120	15
Tai nghe	350	6	100</code></pre></td>
      <td><pre><code>SanPham(Ban phim, 250, 4, 1000)
SanPham(Chuot, 120, 15, 1800)
SanPhamKhuyenMai(Tai nghe, 350, 6, 100, 2000)
SanPhamKhuyenMai(Man hinh, 2400, 2, 300, 4500)</code></pre></td>
    </tr>
    <tr>
      <td><pre><code>3
Webcam	600	5	500
Loa	450	3
Cap HDMI	70	20</code></pre></td>
      <td><pre><code>SanPham(Loa, 450, 3, 1350)
SanPham(Cap HDMI, 70, 20, 1400)
SanPhamKhuyenMai(Webcam, 600, 5, 500, 2500)</code></pre></td>
    </tr>
  </tbody>
</table>

**Test gọi trực tiếp các lớp:**

<table>
  <thead>
    <tr>
      <th>Test</th>
      <th>Result</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td><pre><code>SanPham x = new SanPham("Cap HDMI", 140, 11);
SanPham y = new SanPhamKhuyenMai("Loa", 480, 9, 50);
System.out.println(x);
System.out.println(y);
System.out.println(Integer.signum(x.compareTo(y)));</code></pre></td>
      <td><pre><code>SanPham(Cap HDMI, 140, 11, 1540)
SanPhamKhuyenMai(Loa, 480, 9, 50, 4270)
-1</code></pre></td>
    </tr>
  </tbody>
</table>

**Bộ test bổ sung (Tự kiểm thử):**

<table>
  <thead>
    <tr>
      <th>STT</th>
      <th>Input / Test gọi trực tiếp</th>
      <th>Expected Output</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td align="center"><strong>1</strong></td>
      <td><pre><code>1
USB 64GB	150	2	50</code></pre></td>
      <td><pre><code>SanPhamKhuyenMai(USB 64GB, 150, 2, 50, 250)</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>2</strong></td>
      <td><pre><code>3
Sac du phong	300	4	200
Op lung	50	10
Cap sac	80	10</code></pre></td>
      <td><pre><code>SanPham(Op lung, 50, 10, 500)
SanPham(Cap sac, 80, 10, 800)
SanPhamKhuyenMai(Sac du phong, 300, 4, 200, 1000)</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>3</strong></td>
      <td><pre><code>3
Ban di chuot	40	5
Chuot khong day	250	2	150
Den ban	300	1</code></pre></td>
      <td><pre><code>SanPham(Ban di chuot, 40, 5, 200)
SanPham(Den ban, 300, 1, 300)
SanPhamKhuyenMai(Chuot khong day, 250, 2, 150, 350)</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>4</strong></td>
      <td><strong><em>[Test gọi trực tiếp]</em></strong><pre><code>SanPham a = new SanPham("Pin", 50, 4);
SanPham b = new SanPhamKhuyenMai("Tai nghe", 250, 1, 50);
System.out.println(a.thanhTien() + " " + b.thanhTien());
System.out.println(Integer.signum(a.compareTo(b)));</code></pre></td>
      <td><pre><code>200 200
0</code></pre></td>
    </tr>
  </tbody>
</table>

- [ ] Đã hoàn thành **Bài 5.2**

### Dạng 2: Sắp xếp giảm dần

---

<a id="bai-5-3"></a>

### Bài 5.3. Danh sách giảng viên (giảm dần)

Khoa Công nghệ thông tin quản lý danh sách giảng viên. Cài đặt các lớp theo sơ đồ dưới đây, mọi thuộc tính đều có phương thức get/set, và viết ứng dụng Main.

![Sơ đồ lớp Bài 5.3](./assets/uml/uml09.png)

Lớp GiangVien (implements Comparable&lt;GiangVien&gt;): biểu diễn một giảng viên

+ 3 thuộc tính protected: maGv (mã giảng viên), hoTen (họ tên), monDay (môn dạy).

+ phương thức khởi tạo 3 tham số: khởi tạo các thuộc tính theo tham số.

+ phương thức toString(): trả về chuỗi dạng GiangVien(&lt;maGv&gt;, &lt;hoTen&gt;, &lt;monDay&gt;).

+ phương thức compareTo(GiangVien that): so sánh theo thuộc tính maGv, trả về this.maGv.compareTo(that.maGv).

Lớp GiangVienHuongDan: kế thừa lớp GiangVien, biểu diễn giảng viên đang hướng dẫn đồ án

+ 2 thuộc tính riêng kiểu int (private): soDoAn (số đồ án), soSinhVien (số sinh viên hướng dẫn).

+ phương thức khởi tạo 5 tham số: gọi super(...), khởi tạo 2 thuộc tính riêng.

+ ghi đè toString(): trả về chuỗi dạng GiangVienHuongDan(&lt;maGv&gt;, &lt;hoTen&gt;, &lt;monDay&gt;, &lt;soDoAn&gt;, &lt;soSinhVien&gt;).

Viết ứng dụng Main thực hiện:

- Nhập mảng/List gồm n GiangVien/GiangVienHuongDan.
- Sắp xếp mảng/List giảm dần theo maGv.
- In mảng/List đã sắp xếp, mỗi giảng viên trên 1 dòng theo toString().
- In số giảng viên hướng dẫn có trong mảng/List.

**Input Format**

- Dòng 1: số nguyên n là số lượng giảng viên.
- n dòng còn lại: mỗi dòng là 1 giảng viên, các trường cách nhau bởi 1 dấu Tab:
  - Nếu dòng gồm 3 trường (maGv, hoTen, monDay) thì đây là 1 GiangVien.
  - Nếu dòng gồm 5 trường (thêm soDoAn, soSinhVien) thì đây là 1 GiangVienHuongDan.

**Constraints**

- 0 < n ≤ 100; maGv, hoTen, monDay là xâu không rỗng; soDoAn, soSinhVien là số nguyên ≥ 0
- Các maGv khác nhau

**Output Format**

- n dòng đầu: mỗi giảng viên trên 1 dòng, in theo toString() của lớp tương ứng.
- Dòng cuối: So giang vien huong dan: &lt;số lượng&gt;

Gợi ý: tách 1 dòng bằng String[] t = line.split("\t"); t.length cho biết dòng thuộc lớp nào. Sắp xếp: Collections.sort(list, Collections.reverseOrder());

**For example:**

<table>
  <thead>
    <tr>
      <th>Input</th>
      <th>Result</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td><pre><code>3
GV01	Tran Trong Khanh	Mang may tinh
GV05	Vo Van Thuong	Java co ban	3	6
GV03	Pham Ngoc Duy	An ninh mang	4	8</code></pre></td>
      <td><pre><code>GiangVienHuongDan(GV05, Vo Van Thuong, Java co ban, 3, 6)
GiangVienHuongDan(GV03, Pham Ngoc Duy, An ninh mang, 4, 8)
GiangVien(GV01, Tran Trong Khanh, Mang may tinh)
So giang vien huong dan: 2</code></pre></td>
    </tr>
    <tr>
      <td><pre><code>2
GV02	Ho Thi Huong Thom	Java co ban
GV04	Nguyen Trung Quan	Quan tri mang</code></pre></td>
      <td><pre><code>GiangVien(GV04, Nguyen Trung Quan, Quan tri mang)
GiangVien(GV02, Ho Thi Huong Thom, Java co ban)
So giang vien huong dan: 0</code></pre></td>
    </tr>
  </tbody>
</table>

**Test gọi trực tiếp các lớp:**

<table>
  <thead>
    <tr>
      <th>Test</th>
      <th>Result</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td><pre><code>GiangVien x = new GiangVien("GV37", "Le Thi Hoa", "Java co ban");
GiangVien y = new GiangVienHuongDan("GV15", "Ngo Van Phuc", "An ninh mang", 5, 12);
System.out.println(x);
System.out.println(y);
System.out.println(Integer.signum(x.compareTo(y)));</code></pre></td>
      <td><pre><code>GiangVien(GV37, Le Thi Hoa, Java co ban)
GiangVienHuongDan(GV15, Ngo Van Phuc, An ninh mang, 5, 12)
1</code></pre></td>
    </tr>
  </tbody>
</table>

**Bộ test bổ sung (Tự kiểm thử):**

<table>
  <thead>
    <tr>
      <th>STT</th>
      <th>Input / Test gọi trực tiếp</th>
      <th>Expected Output</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td align="center"><strong>1</strong></td>
      <td><pre><code>1
GV09	Tran Van A	Toan	0	0</code></pre></td>
      <td><pre><code>GiangVienHuongDan(GV09, Tran Van A, Toan, 0, 0)
So giang vien huong dan: 1</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>2</strong></td>
      <td><pre><code>3
GV02	Le Thi B	Ly
GV10	Nguyen Van C	Hoa	2	5
GV03	Pham Thi D	Sinh	1	3</code></pre></td>
      <td><pre><code>GiangVienHuongDan(GV10, Nguyen Van C, Hoa, 2, 5)
GiangVienHuongDan(GV03, Pham Thi D, Sinh, 1, 3)
GiangVien(GV02, Le Thi B, Ly)
So giang vien huong dan: 2</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>3</strong></td>
      <td><pre><code>4
GV04	Vu Duc E	Anh
GV01	Do Minh F	Tin
GV12	Bui Thi G	Van	4	10
GV08	Dang Van H	Su</code></pre></td>
      <td><pre><code>GiangVienHuongDan(GV12, Bui Thi G, Van, 4, 10)
GiangVien(GV08, Dang Van H, Su)
GiangVien(GV04, Vu Duc E, Anh)
GiangVien(GV01, Do Minh F, Tin)
So giang vien huong dan: 1</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>4</strong></td>
      <td><strong><em>[Test gọi trực tiếp]</em></strong><pre><code>GiangVien a = new GiangVien("GV02", "An", "Java");
GiangVien b = new GiangVienHuongDan("GV10", "Binh", "CSDL", 2, 4);
System.out.println(Integer.signum(a.compareTo(b)));
System.out.println(Integer.signum(b.compareTo(a)));</code></pre></td>
      <td><pre><code>-1
1</code></pre></td>
    </tr>
  </tbody>
</table>

- [ ] Đã hoàn thành **Bài 5.3**

---

<a id="bai-5-4"></a>

### Bài 5.4. Danh sách nhân viên (giảm dần)

Công ty quản lý danh sách nhân viên. Cài đặt các lớp theo sơ đồ dưới đây, mọi thuộc tính đều có phương thức get/set, và viết ứng dụng Main.

![Sơ đồ lớp Bài 5.4](./assets/uml/uml10.png)

Lớp NhanVien (implements Comparable&lt;NhanVien&gt;): biểu diễn một nhân viên

+ 3 thuộc tính protected: maNv (mã nhân viên), hoTen (họ tên), phongBan (phòng ban).

+ phương thức khởi tạo 3 tham số: khởi tạo các thuộc tính theo tham số.

+ phương thức toString(): trả về chuỗi dạng NhanVien(&lt;maNv&gt;, &lt;hoTen&gt;, &lt;phongBan&gt;).

+ phương thức compareTo(NhanVien that): so sánh theo thuộc tính maNv, trả về this.maNv.compareTo(that.maNv).

Lớp NhanVienKinhDoanh: kế thừa lớp NhanVien, biểu diễn nhân viên kinh doanh

+ 2 thuộc tính riêng kiểu int (private): doanhSo (doanh số, triệu đồng), soKhachHang (số khách hàng).

+ phương thức khởi tạo 5 tham số: gọi super(...), khởi tạo 2 thuộc tính riêng.

+ ghi đè toString(): trả về chuỗi dạng NhanVienKinhDoanh(&lt;maNv&gt;, &lt;hoTen&gt;, &lt;phongBan&gt;, &lt;doanhSo&gt;, &lt;soKhachHang&gt;).

Viết ứng dụng Main thực hiện:

- Nhập mảng/List gồm n NhanVien/NhanVienKinhDoanh.
- Sắp xếp mảng/List giảm dần theo maNv.
- In mảng/List đã sắp xếp, mỗi nhân viên trên 1 dòng theo toString().
- In số nhân viên kinh doanh có trong mảng/List.

**Input Format**

- Dòng 1: số nguyên n là số lượng nhân viên.
- n dòng còn lại: mỗi dòng là 1 nhân viên, các trường cách nhau bởi 1 dấu Tab:
  - Nếu dòng gồm 3 trường (maNv, hoTen, phongBan) thì đây là 1 NhanVien.
  - Nếu dòng gồm 5 trường (thêm doanhSo, soKhachHang) thì đây là 1 NhanVienKinhDoanh.

**Constraints**

- 0 < n ≤ 100; maNv, hoTen, phongBan là xâu không rỗng; doanhSo, soKhachHang là số nguyên ≥ 0
- Các maNv khác nhau

**Output Format**

- n dòng đầu: mỗi nhân viên trên 1 dòng, in theo toString() của lớp tương ứng.
- Dòng cuối: So nhan vien kinh doanh: &lt;số lượng&gt;

Gợi ý: tách 1 dòng bằng String[] t = line.split("\t"); t.length cho biết dòng thuộc lớp nào. Sắp xếp: Collections.sort(list, Collections.reverseOrder());

**For example:**

<table>
  <thead>
    <tr>
      <th>Input</th>
      <th>Result</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td><pre><code>4
NV103	Le Thi Binh	Ke toan
NV205	Tran Van Hai	Kinh doanh	850	12
NV118	Pham Thu Dung	Nhan su
NV201	Vu Duc Cuong	Kinh doanh	640	9</code></pre></td>
      <td><pre><code>NhanVienKinhDoanh(NV205, Tran Van Hai, Kinh doanh, 850, 12)
NhanVienKinhDoanh(NV201, Vu Duc Cuong, Kinh doanh, 640, 9)
NhanVien(NV118, Pham Thu Dung, Nhan su)
NhanVien(NV103, Le Thi Binh, Ke toan)
So nhan vien kinh doanh: 2</code></pre></td>
    </tr>
    <tr>
      <td><pre><code>1
NV310	Hoang Van Long	Ky thuat</code></pre></td>
      <td><pre><code>NhanVien(NV310, Hoang Van Long, Ky thuat)
So nhan vien kinh doanh: 0</code></pre></td>
    </tr>
  </tbody>
</table>

**Test gọi trực tiếp các lớp:**

<table>
  <thead>
    <tr>
      <th>Test</th>
      <th>Result</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td><pre><code>NhanVien x = new NhanVien("NV828", "Pham Thu Dung", "Ky thuat");
NhanVien y = new NhanVienKinhDoanh("NV744", "Vu Duc Hai", "Ke toan", 171, 14);
System.out.println(x);
System.out.println(y);
System.out.println(Integer.signum(x.compareTo(y)));</code></pre></td>
      <td><pre><code>NhanVien(NV828, Pham Thu Dung, Ky thuat)
NhanVienKinhDoanh(NV744, Vu Duc Hai, Ke toan, 171, 14)
1</code></pre></td>
    </tr>
  </tbody>
</table>

**Bộ test bổ sung (Tự kiểm thử):**

<table>
  <thead>
    <tr>
      <th>STT</th>
      <th>Input / Test gọi trực tiếp</th>
      <th>Expected Output</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td align="center"><strong>1</strong></td>
      <td><pre><code>1
NV005	Tran An	Kinh doanh	0	0</code></pre></td>
      <td><pre><code>NhanVienKinhDoanh(NV005, Tran An, Kinh doanh, 0, 0)
So nhan vien kinh doanh: 1</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>2</strong></td>
      <td><pre><code>3
NV010	Le Binh	Ke toan
NV002	Nguyen Cuong	Kinh doanh	500	10
NV020	Pham Dung	Kinh doanh	1200	15</code></pre></td>
      <td><pre><code>NhanVienKinhDoanh(NV020, Pham Dung, Kinh doanh, 1200, 15)
NhanVien(NV010, Le Binh, Ke toan)
NhanVienKinhDoanh(NV002, Nguyen Cuong, Kinh doanh, 500, 10)
So nhan vien kinh doanh: 2</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>3</strong></td>
      <td><pre><code>4
NV100	Vu Em	IT
NV200	Do Giang	HR
NV050	Bui Hoa	Sales	300	5
NV150	Dang Long	Ops</code></pre></td>
      <td><pre><code>NhanVien(NV200, Do Giang, HR)
NhanVien(NV150, Dang Long, Ops)
NhanVien(NV100, Vu Em, IT)
NhanVienKinhDoanh(NV050, Bui Hoa, Sales, 300, 5)
So nhan vien kinh doanh: 1</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>4</strong></td>
      <td><strong><em>[Test gọi trực tiếp]</em></strong><pre><code>NhanVien a = new NhanVien("NV09", "Hoa", "IT");
NhanVien b = new NhanVienKinhDoanh("NV10", "Nam", "KD", 400, 8);
System.out.println(Integer.signum(a.compareTo(b)));
System.out.println(Integer.signum(b.compareTo(a)));</code></pre></td>
      <td><pre><code>-1
1</code></pre></td>
    </tr>
  </tbody>
</table>

- [ ] Đã hoàn thành **Bài 5.4**

### Dạng 3: Lọc

---

<a id="bai-5-5"></a>

### Bài 5.5. Danh mục sách (lọc)

Thư viện của khoa quản lý danh mục sách. Cài đặt các lớp theo sơ đồ dưới đây, mọi thuộc tính đều có phương thức get/set, và viết ứng dụng Main.

![Sơ đồ lớp Bài 5.5](./assets/uml/uml11.png)

Lớp Sach (implements Comparable&lt;Sach&gt;): biểu diễn một cuốn sách

+ 3 thuộc tính protected: maSach (mã sách), tenSach (tên sách), tacGia (tác giả).

+ phương thức khởi tạo 3 tham số: khởi tạo các thuộc tính theo tham số.

+ phương thức toString(): trả về chuỗi dạng Sach(&lt;maSach&gt;, &lt;tenSach&gt;, &lt;tacGia&gt;).

+ phương thức compareTo(Sach that): so sánh theo thuộc tính tenSach, trả về this.tenSach.compareTo(that.tenSach).

Lớp SachDienTu: kế thừa lớp Sach, biểu diễn sách điện tử

+ 2 thuộc tính riêng kiểu int (private): luotTai (lượt tải), luotThich (lượt thích).

+ phương thức khởi tạo 5 tham số: gọi super(...), khởi tạo 2 thuộc tính riêng.

+ ghi đè toString(): trả về chuỗi dạng SachDienTu(&lt;maSach&gt;, &lt;tenSach&gt;, &lt;tacGia&gt;, &lt;luotTai&gt;, &lt;luotThich&gt;).

Viết ứng dụng Main thực hiện:

- Nhập mảng/List gồm n Sach/SachDienTu.
- Sắp xếp mảng/List tăng dần theo tenSach.
- Lọc: chỉ in ra các SachDienTu có luotTai ≥ 500 và luotThich ≥ 500, mỗi sách trên 1 dòng theo toString().

**Input Format**

- Dòng 1: số nguyên n là số lượng sách.
- n dòng còn lại: mỗi dòng là 1 sách, các trường cách nhau bởi dấu chấm phẩy (;), không có dấu cách thừa:
  - Nếu dòng gồm 3 trường (maSach, tenSach, tacGia) thì đây là 1 Sach.
  - Nếu dòng gồm 5 trường (thêm luotTai, luotThich) thì đây là 1 SachDienTu.

**Constraints**

- 0 < n ≤ 100; maSach, tenSach, tacGia là xâu không rỗng; luotTai, luotThich là số nguyên ≥ 0
- Các tenSach khác nhau; có ít nhất 1 sách thỏa mãn điều kiện lọc

**Output Format**

- Mỗi sách thỏa mãn in trên 1 dòng, theo toString().

Gợi ý: tách 1 dòng bằng String[] t = line.split(";"); t.length cho biết dòng thuộc lớp nào. Sắp xếp: Collections.sort(list);

**For example:**

<table>
  <thead>
    <tr>
      <th>Input</th>
      <th>Result</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td><pre><code>4
S01;Mang may tinh;Tran Trong Khanh;900;640
S02;Thuong mai dien tu;Pham Ngoc Duy
S03;Java co ban;Vo Van Thuong;500;500
S04;Do hoa may tinh;Pham Thu Dung;800;480</code></pre></td>
      <td><pre><code>SachDienTu(S03, Java co ban, Vo Van Thuong, 500, 500)
SachDienTu(S01, Mang may tinh, Tran Trong Khanh, 900, 640)</code></pre></td>
    </tr>
    <tr>
      <td><pre><code>4
S21;Toan roi rac;Bui Thi Mai;499;900
S22;Java co ban;Ho Thi Huong Thom;650;505
S23;Quan tri mang;Nguyen Trung Quan
S24;An ninh mang;Pham Ngoc Duy;900;750</code></pre></td>
      <td><pre><code>SachDienTu(S24, An ninh mang, Pham Ngoc Duy, 900, 750)
SachDienTu(S22, Java co ban, Ho Thi Huong Thom, 650, 505)</code></pre></td>
    </tr>
  </tbody>
</table>

**Test gọi trực tiếp các lớp:**

<table>
  <thead>
    <tr>
      <th>Test</th>
      <th>Result</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td><pre><code>Sach x = new Sach("S36", "Co so du lieu", "Tran Van Hai");
Sach y = new SachDienTu("S84", "Mang may tinh", "Tran Thi Binh", 927, 796);
System.out.println(x);
System.out.println(y);
System.out.println(Integer.signum(x.compareTo(y)));</code></pre></td>
      <td><pre><code>Sach(S36, Co so du lieu, Tran Van Hai)
SachDienTu(S84, Mang may tinh, Tran Thi Binh, 927, 796)
-1</code></pre></td>
    </tr>
  </tbody>
</table>

**Bộ test bổ sung (Tự kiểm thử):**

<table>
  <thead>
    <tr>
      <th>STT</th>
      <th>Input / Test gọi trực tiếp</th>
      <th>Expected Output</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td align="center"><strong>1</strong></td>
      <td><pre><code>3
S10;Lap trinh C;Le A;500;499
S11;Co so du lieu;Tran B;500;500
S12;He dieu hanh;Nguyen C</code></pre></td>
      <td><pre><code>SachDienTu(S11, Co so du lieu, Tran B, 500, 500)</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>2</strong></td>
      <td><pre><code>4
S20;Toan roi rac;Pham D;1000;800
S21;Cau truc du lieu;Vu E;499;1000
S22;An ninh mang;Do F;600;600
S23;Giai tich;Bui G</code></pre></td>
      <td><pre><code>SachDienTu(S22, An ninh mang, Do F, 600, 600)
SachDienTu(S20, Toan roi rac, Pham D, 1000, 800)</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>3</strong></td>
      <td><pre><code>1
S99;Tri tue nhan tao;Dang H;500;500</code></pre></td>
      <td><pre><code>SachDienTu(S99, Tri tue nhan tao, Dang H, 500, 500)</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>4</strong></td>
      <td><strong><em>[Test gọi trực tiếp]</em></strong><pre><code>Sach a = new Sach("S01", "Zebra", "A");
Sach b = new SachDienTu("S02", "Alpha", "B", 500, 500);
System.out.println(Integer.signum(a.compareTo(b)));
System.out.println(b);</code></pre></td>
      <td><pre><code>1
SachDienTu(S02, Alpha, B, 500, 500)</code></pre></td>
    </tr>
  </tbody>
</table>

- [ ] Đã hoàn thành **Bài 5.5**

---

<a id="bai-5-6"></a>

### Bài 5.6. Danh sách thí sinh (lọc)

Ban tổ chức kỳ thi học sinh giỏi quản lý danh sách thí sinh. Cài đặt các lớp theo sơ đồ dưới đây, mọi thuộc tính đều có phương thức get/set, và viết ứng dụng Main.

![Sơ đồ lớp Bài 5.6](./assets/uml/uml12.png)

Lớp ThiSinh (implements Comparable&lt;ThiSinh&gt;): biểu diễn một thí sinh

+ 3 thuộc tính protected: soBd (số báo danh), hoTen (họ tên), tinh (tỉnh, thành phố).

+ phương thức khởi tạo 3 tham số: khởi tạo các thuộc tính theo tham số.

+ phương thức toString(): trả về chuỗi dạng ThiSinh(&lt;soBd&gt;, &lt;hoTen&gt;, &lt;tinh&gt;).

+ phương thức compareTo(ThiSinh that): so sánh theo thuộc tính hoTen, trả về this.hoTen.compareTo(that.hoTen).

Lớp ThiSinhDoiTuyen: kế thừa lớp ThiSinh, biểu diễn thí sinh đội tuyển

+ 2 thuộc tính riêng kiểu int (private): diemToan (điểm Toán, thang 20), diemTin (điểm Tin, thang 20).

+ phương thức khởi tạo 5 tham số: gọi super(...), khởi tạo 2 thuộc tính riêng.

+ ghi đè toString(): trả về chuỗi dạng ThiSinhDoiTuyen(&lt;soBd&gt;, &lt;hoTen&gt;, &lt;tinh&gt;, &lt;diemToan&gt;, &lt;diemTin&gt;).

Viết ứng dụng Main thực hiện:

- Nhập mảng/List gồm n ThiSinh/ThiSinhDoiTuyen.
- Sắp xếp mảng/List tăng dần theo hoTen.
- Lọc: chỉ in ra các ThiSinhDoiTuyen có diemToan ≥ 15 và diemTin ≥ 15, mỗi thí sinh trên 1 dòng theo toString().

**Input Format**

- Dòng 1: số nguyên n là số lượng thí sinh.
- n dòng còn lại: mỗi dòng là 1 thí sinh, các trường cách nhau bởi dấu chấm phẩy (;), không có dấu cách thừa:
  - Nếu dòng gồm 3 trường (soBd, hoTen, tinh) thì đây là 1 ThiSinh.
  - Nếu dòng gồm 5 trường (thêm diemToan, diemTin) thì đây là 1 ThiSinhDoiTuyen.

**Constraints**

- 0 < n ≤ 100; soBd, hoTen, tinh là xâu không rỗng; diemToan, diemTin là số nguyên ≥ 0
- Các hoTen khác nhau; có ít nhất 1 thí sinh thỏa mãn điều kiện lọc

**Output Format**

- Mỗi thí sinh thỏa mãn in trên 1 dòng, theo toString().

Gợi ý: tách 1 dòng bằng String[] t = line.split(";"); t.length cho biết dòng thuộc lớp nào. Sắp xếp: Collections.sort(list);

**For example:**

<table>
  <thead>
    <tr>
      <th>Input</th>
      <th>Result</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td><pre><code>4
TS01;Nguyen Van An;Hai Phong;17;15
TS02;Tran Thi Binh;Ha Noi
TS03;Le Van Cuong;Quang Ninh;15;18
TS04;Pham Thu Dung;Hai Phong;19;14</code></pre></td>
      <td><pre><code>ThiSinhDoiTuyen(TS03, Le Van Cuong, Quang Ninh, 15, 18)
ThiSinhDoiTuyen(TS01, Nguyen Van An, Hai Phong, 17, 15)</code></pre></td>
    </tr>
    <tr>
      <td><pre><code>4
TS11;Vu Duc Hai;Ha Noi;14;20
TS12;Bui Thi Mai;Thanh Hoa;16;19
TS13;Do Minh Khoa;Hai Phong
TS14;Dang Van Nam;Quang Ninh;18;15</code></pre></td>
      <td><pre><code>ThiSinhDoiTuyen(TS12, Bui Thi Mai, Thanh Hoa, 16, 19)
ThiSinhDoiTuyen(TS14, Dang Van Nam, Quang Ninh, 18, 15)</code></pre></td>
    </tr>
  </tbody>
</table>

**Test gọi trực tiếp các lớp:**

<table>
  <thead>
    <tr>
      <th>Test</th>
      <th>Result</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td><pre><code>ThiSinh x = new ThiSinh("TS13", "Le Thi Hoa", "Thanh Hoa");
ThiSinh y = new ThiSinhDoiTuyen("TS45", "Vu Thi Thu", "Thanh Hoa", 19, 16);
System.out.println(x);
System.out.println(y);
System.out.println(Integer.signum(x.compareTo(y)));</code></pre></td>
      <td><pre><code>ThiSinh(TS13, Le Thi Hoa, Thanh Hoa)
ThiSinhDoiTuyen(TS45, Vu Thi Thu, Thanh Hoa, 19, 16)
-1</code></pre></td>
    </tr>
  </tbody>
</table>

**Bộ test bổ sung (Tự kiểm thử):**

<table>
  <thead>
    <tr>
      <th>STT</th>
      <th>Input / Test gọi trực tiếp</th>
      <th>Expected Output</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td align="center"><strong>1</strong></td>
      <td><pre><code>3
TS10;Pham Van Z;Ha Noi;15;14
TS11;Nguyen Thi A;Hai Phong;15;15
TS12;Tran Van B;Da Nang</code></pre></td>
      <td><pre><code>ThiSinhDoiTuyen(TS11, Nguyen Thi A, Hai Phong, 15, 15)</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>2</strong></td>
      <td><pre><code>4
TS20;Vu Duc C;Hai Phong;20;20
TS21;Bui Thi D;Quang Ninh;14;20
TS22;Do Minh E;Ha Noi;16;15
TS23;Le Van F;Thanh Hoa</code></pre></td>
      <td><pre><code>ThiSinhDoiTuyen(TS22, Do Minh E, Ha Noi, 16, 15)
ThiSinhDoiTuyen(TS20, Vu Duc C, Hai Phong, 20, 20)</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>3</strong></td>
      <td><pre><code>1
TS99;Hoang Thi G;Can Tho;15;15</code></pre></td>
      <td><pre><code>ThiSinhDoiTuyen(TS99, Hoang Thi G, Can Tho, 15, 15)</code></pre></td>
    </tr>
    <tr>
      <td align="center"><strong>4</strong></td>
      <td><strong><em>[Test gọi trực tiếp]</em></strong><pre><code>ThiSinh a = new ThiSinh("TS01", "Vu An", "HN");
ThiSinh b = new ThiSinhDoiTuyen("TS02", "Le Binh", "HP", 18, 17);
System.out.println(Integer.signum(a.compareTo(b)));
System.out.println(b);</code></pre></td>
      <td><pre><code>1
ThiSinhDoiTuyen(TS02, Le Binh, HP, 18, 17)</code></pre></td>
    </tr>
  </tbody>
</table>

- [ ] Đã hoàn thành **Bài 5.6**
