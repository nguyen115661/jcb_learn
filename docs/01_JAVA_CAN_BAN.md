# Giai Đoạn 1: Java Căn Bản (15 Bài)

Tài liệu này dạy Java từ gốc cho người mới (biết sơ biến/if/loop/mảng và một chút C/C++). **Chưa dùng OOP, `ArrayList` hay kế thừa** ở giai đoạn này.

Mỗi bài đều trả lời đủ **6 câu hỏi cốt lõi**:
1. Nó là gì?
2. Dùng để làm gì?
3. Tại sao cần nó?
4. Cách sử dụng?
5. Ví dụ thực tế (kèm giải thích từng dòng quan trọng)
6. Những lỗi người mới thường gặp

Sau mỗi **3 bài lý thuyết** có **1 bài thực hành tổng hợp** (không có lời giải mẫu).

---

## Bài 1.1: Java là gì? JVM, JDK, JRE và cách Java chạy

### 1. Nó là gì?
- **Java** là ngôn ngữ lập trình bậc cao chạy trên rất nhiều hệ điều hành (Windows, Linux, macOS).
- **JVM** (*Java Virtual Machine*): "máy ảo Java" chịu trách nhiệm đọc và thực thi mã Java đã biên dịch.
- **JRE** (*Java Runtime Environment*): JVM + các thư viện chuẩn để **chạy** chương trình Java đã biên dịch.
- **JDK** (*Java Development Kit*): JRE + bộ công cụ cho lập trình viên (như `javac` để **biên dịch** code).

### 2. Dùng để làm gì?
Hiểu cách một file `.java` bạn viết biến thành chương trình chạy được, và biết vì sao máy tính cần cài JDK mới viết & biên dịch code được.

### 3. Tại sao cần nó?
Ở C/C++, bạn biên dịch `main.cpp` thẳng ra mã máy (ví dụ `.exe` trên Windows). Đem file `.exe` đó sang Linux thì không chạy được. Java thêm một bước trung gian là **bytecode (`.class`)** để cùng một file `.class` chạy được trên mọi máy có JVM ("Viết một lần, chạy mọi nơi").

```text
Code bạn viết (Main.java)
       │  javac (có trong JDK)
       ▼
Bytecode (Main.class)
       │  java (chạy bởi JVM)
       ▼
Kết quả trên màn hình
```

### 4. Cách sử dụng?
1. Biên dịch: `javac Hello.java` → tạo file `Hello.class`.
2. Chạy: `java Hello` → JVM thực thi `Hello.class`.

### 5. Ví dụ thực tế
Trên máy của bạn đã cài sẵn **OpenJDK 25**. Chạy trong terminal:
```bash
javac -version   # kiểm tra trình biên dịch (thuộc JDK)
java -version    # kiểm tra máy ảo JVM để chạy code
```
- Dòng 1 kiểm tra công cụ dịch `.java` → `.class`.
- Dòng 2 kiểm tra công cụ chạy `.class`.

### 6. Những lỗi người mới thường gặp
- Gõ `java Hello.class` hoặc `java Hello.java` sau khi biên dịch → **sai!** Khi chạy file đã biên dịch chỉ gõ `java Hello` (không có đuôi).
- Sửa file `.java` xong quên chạy lại `javac` mà chạy thẳng `java` → chương trình vẫn chạy bản cũ!
- Nhầm rằng chỉ cài JRE là biên dịch được code (muốn có `javac` phải có **JDK**).

---

## Bài 1.2: Cấu trúc chương trình Java

### 1. Nó là gì?
Là "bộ khung" tối thiểu để Java hiểu và chấp nhận một file mã nguồn. Khác với C/C++ có thể viết hàm đứng tự do ngoài cùng, **mọi dòng code chạy được trong Java đều phải nằm bên trong một `class`** (chúng ta sẽ hiểu sâu về `class` ở Giai đoạn 2; ở Giai đoạn 1 cứ coi nó là "cái hộp chứa code").

### 2. Dùng để làm gì?
Bao bọc code, quy định ranh giới bắt đầu/kết thúc bằng cặp ngoặc nhọn `{ ... }`, và đặt tên cho chương trình.

### 3. Tại sao cần nó?
Java được thiết kế chặt chẽ: gom mọi thứ vào các đơn vị có tên rõ ràng giúp trình biên dịch dễ quản lý khi chương trình lớn lên hàng trăm file.

### 4. Cách sử dụng?
```java
public class TenFile {
    // Mọi lệnh và hàm phải nằm bên trong cặp ngoặc nhọn này
}
```
Quy tắc vàng: Nếu có từ khóa `public class TenFile`, tên file **bắt buộc** là `TenFile.java` (khớp cả chữ hoa và chữ thường).

### 5. Ví dụ thực tế
File `ChaoBan.java`:
```java
// Lưu file này với tên chính xác: ChaoBan.java
public class ChaoBan {
    // Hiện tại khung này chưa in gì ra màn hình
}
```
- `// ...`: ghi chú (comment) cho người đọc, máy tính bỏ qua.
- `public class ChaoBan`: khai báo một "hộp" công khai tên `ChaoBan`, khớp tên file `ChaoBan.java`.
- `{` và `}`: đánh dấu điểm bắt đầu và kết thúc của `ChaoBan`.

### 6. Những lỗi người mới thường gặp
- Đặt tên file `chaoBan.java` nhưng trong code viết `public class ChaoBan` → lỗi biên dịch.
- Quên dấu chấm phẩy `;` ở cuối câu lệnh bên trong (giống C/C++).
- Viết câu lệnh nằm ngoài cặp `{ ... }` của class → báo lỗi ngay.
- Đóng thiếu hoặc thừa dấu ngoặc nhọn `}`.

---

## Bài 1.3: Class `Main` và phương thức `main()`

### 1. Nó là gì?
`main()` là **điểm khởi đầu** (cửa vào) của chương trình Java — tương tự `int main()` trong C/C++.

### 2. Dùng để làm gì?
Cho JVM biết khi bạn gõ `java Main` thì phải bắt đầu chạy từ dòng code nào.

### 3. Tại sao cần nó?
Một chương trình có thể có nhiều hàm và nhiều file, nên bắt buộc có một điểm hẹn cố định để JVM bắt đầu thực thi.

### 4. Cách sử dụng?
Trong đề cương BKT2 và các trang chấm bài trực tuyến (HTT, OnlineGDB), lớp chứa `main()` thường đặt tên là `Main`:
```java
public class Main {
    public static void main(String[] args) {
        // Code bắt đầu chạy từ đây
    }
}
```
*(Chưa cần hiểu sâu từng từ khóa `static`, `void`, `String[] args` lúc này — ta sẽ học lần lượt ở Bài 1.11, 1.14 và 1.15. Trước mắt chỉ cần nhớ đúng dòng chữ ký này.)*

### 5. Ví dụ thực tế
File `Main.java`:
```java
public class Main {
    public static void main(String[] args) {
        // Dòng code đầu tiên máy chạy khi gõ: java Main
    }
}
```
- Dòng 1: Khai báo lớp `Main` (khớp file `Main.java`).
- Dòng 2: Điểm bắt đầu chương trình.
- Lưu ý: Có thể mở ngoặc `{` cuối dòng (kiểu phổ biến trong Java) hoặc xuống dòng (kiểu C++ đều chạy được).

### 6. Những lỗi người mới thường gặp
- Viết `Main` chữ `M` hoa trong `main(String[] args)` → JVM không tìm thấy điểm bắt đầu!
- Viết `string[] args` chữ `s` thường (Java phân biệt hoa thường, phải là `String`).
- Quên từ khóa `static` hoặc viết `int main()` theo thói quen C/C++.

---

### Bài Thực Hành Tổng Hợp TH1 (Sau Bài 1.1 – 1.3)

**Yêu cầu (chưa cần in chữ):**
1. Tạo thư mục `practice/` trong `/home/meomeoo/Java-Learn`.
2. Tạo file `HelloSetup.java` có `public class HelloSetup` và khung `main` chuẩn.
3. Biên dịch bằng `javac HelloSetup.java`, kiểm tra xem file `HelloSetup.class` có được tạo ra không.
4. Chạy `java HelloSetup` (không báo lỗi là đạt).
5. **Thử nghiệm cố tình làm sai 1 lỗi:** đổi tên class khác tên file rồi biên dịch lại để tự đọc và làm quen với thông báo lỗi của `javac`. Sau đó sửa lại cho đúng.

---

## Bài 1.4: In dữ liệu với `System.out.println()`, `print()` và `printf()`

### 1. Nó là gì?
Là 3 câu lệnh cơ bản để xuất chữ và số ra màn hình console (tương ứng với `cout` và `printf` trong C/C++).

### 2. Dùng để làm gì?
- `System.out.println(...)`: In xong **tự xuống dòng**.
- `System.out.print(...)`: In xong **không xuống dòng** (con trỏ đứng yên tại chỗ).
- `System.out.printf(...)`: In **có định dạng** (chọn số chữ số thập phân, chèn giá trị vào khuôn mẫu — dùng rất nhiều trong đề BKT2!).

### 3. Tại sao cần nó?
Chương trình không in kết quả thì người dùng không thấy gì. Đề thi HTT chấm tự động so khớp từng ký tự, từng chữ số thập phân và từng dấu xuống dòng — chọn đúng `print`, `println` hay `printf` quyết định bài có Pass hay không.

### 4. Cách sử dụng?
- Ký hiệu hay dùng trong `printf`:
  - `%d`: số nguyên (`int`)
  - `%.2f`: số thực làm tròn 2 chữ số sau dấu phẩy (`double`, `float`)
  - `%s`: chuỗi chữ (`String`)
  - `%b`: đúng/sai (`boolean`: `true` / `false`)
  - `%n`: xuống dòng chuẩn mọi hệ điều hành (trong đề BKT2 hay dùng `%n` thay cho `\n`)

### 5. Ví dụ thực tế
File `InDuLieu.java`:
```java
public class InDuLieu {
    public static void main(String[] args) {
        System.out.println("Xin chao Java!");
        System.out.print("So tuoi: ");
        System.out.println(20);
        System.out.printf("Diem TB: %.2f%n", 8.567);
        System.out.printf("Ten: %s, Pass: %b%n", "An", true);
    }
}
```
Giải thích từng dòng:
- Dòng 3: In `Xin chao Java!` rồi xuống dòng.
- Dòng 4: In `So tuoi: ` nhưng **chưa** xuống dòng.
- Dòng 5: In tiếp `20` ngay sau `So tuoi: ` rồi mới xuống dòng → `So tuoi: 20`.
- Dòng 6: Thay `%.2f` bằng `8.567` (tự làm tròn thành `8.57`), `%n` xuống dòng.
- Dòng 7: Chèn `"An"` vào `%s`, `true` vào `%b`, rồi xuống dòng.

### 6. Những lỗi người mới thường gặp
- Viết `system.out.println` chữ `s` thường (phải viết hoa `System`).
- Dùng `printf` với `%.2f` nhưng truyền nhầm số nguyên (`printf("%.2f", 5)`) → lỗi lúc chạy!
- Quên dấu `%n` hoặc nhầm giữa `print` và `println`, làm 2 kết quả dính vào nhau trên 1 dòng hoặc bị dư 1 dòng trống.

---

## Bài 1.5: Biến và kiểu dữ liệu

### 1. Nó là gì?
**Biến** là một ô nhớ có tên dùng để cất giữ dữ liệu. **Kiểu dữ liệu** cho máy biết ô nhớ đó chứa loại gì (số nguyên, số thực, ký tự, đúng/sai) và kích thước bao nhiêu.

### 2. Dùng để làm gì?
Lưu trữ tạm thời các giá trị (số lượng, đơn giá, điểm, trạng thái...) để tính toán và xử lý.

### 3. Tại sao cần nó?
Java là ngôn ngữ **kiểu tĩnh** (giống C/C++): phải khai báo kiểu trước khi dùng để máy tính phát hiện sớm lỗi (ví dụ tránh lấy chữ đi chia cho số).

### 4. Cách sử dụng?
```java
kieuDuLieu tenBien = giaTriBanDau;
```
Các kiểu nguyên thủy thường gặp nhất trong Java:

| Kiểu | Lưu gì | Ví dụ | Ghi chú |
| :--- | :--- | :--- | :--- |
| `int` | Số nguyên (khoảng -2 tỷ đến 2 tỷ) | `int tuoi = 19;` | Dùng mặc định cho số nguyên |
| `double` | Số thực độ chính xác cao | `double gia = 99.99;` | Dùng mặc định cho số thực |
| `float` | Số thực độ chính xác đơn | `float diem = 3.5f;` | **Bắt buộc thêm chữ `f`** ở cuối |
| `char` | **1 ký tự duy nhất** | `char ma = 'A';` | Dùng **ngoặc đơn `' '`** |
| `boolean` | Đúng / sai | `boolean dat = true;` | Chỉ nhận `true` hoặc `false` (không phải `1`/`0` như C!) |

*(Ngoài ra có `String` cho chuỗi chữ — sẽ học kỹ ở Bài 1.11. Chuỗi dùng **ngoặc kép `" "`**.)*

### 5. Ví dụ thực tế
```java
public class BienCoBan {
    public static void main(String[] args) {
        int soLuong = 3;
        double donGia = 15.5;
        float heSo = 1.2f;
        char xepLoai = 'B';
        boolean daThanhToan = false;

        System.out.println("So luong: " + soLuong);
        System.out.println("Don gia: " + donGia);
        System.out.println("He so: " + heSo);
        System.out.println("Xep loai: " + xepLoai);
        System.out.println("Da thanh toan: " + daThanhToan);
    }
}
```
- Dòng 3–7: Khai báo và gán giá trị ban đầu cho 5 biến thuộc 5 kiểu khác nhau.
- Dòng 9–13: Dùng dấu `+` giữa chuỗi chữ và biến để nối thành 1 câu in ra màn hình.

### 6. Những lỗi người mới thường gặp
- Khai báo `float x = 3.5;` thiếu chữ `f` → lỗi biên dịch (máy coi `3.5` là `double`).
- Viết `boolean ok = 1;` theo thói quen C/C++ → **Java không cho phép!** Chỉ được `true` hoặc `false`.
- Dùng biến cục bộ trong `main` khi chưa gán giá trị ban đầu (`int x; System.out.println(x);`) → Java báo lỗi biên dịch ngay (an toàn hơn C/C++!).
- Nhầm `'A'` (`char`) với `"A"` (`String`).

---

## Bài 1.6: Ép kiểu (Type Casting)

### 1. Nó là gì?
Là việc chuyển một giá trị từ kiểu dữ liệu này sang kiểu dữ liệu khác.

### 2. Dùng để làm gì?
- Đưa số nguyên vào tính toán với số thực.
- Lấy phần nguyên của một số thực khi bạn **chủ đích** chấp nhận mất phần thập phân.

### 3. Tại sao cần nó?
Java không cho tự động đổ dữ liệu từ "cái ly lớn" (`double`) vào "cái ly nhỏ" (`int`) vì sợ **mất mát dữ liệu** (rơi mất `.8` trong `9.8`). Muốn làm vậy, bạn phải xác nhận rõ bằng cách ép kiểu.

### 4. Cách sử dụng?
- **Ép kiểu ngầm định (tự động — nhỏ sang lớn):** `int` → `double` (không mất dữ liệu).
- **Ép kiểu tường minh (thủ công — lớn sang nhỏ):** `(kieuDich) giaTri` (có thể mất phần thập phân).

### 5. Ví dụ thực tế
```java
public class EpKieu {
    public static void main(String[] args) {
        int a = 5;
        double b = a;            // tự động: 5 -> 5.0

        double diem = 9.8;
        int diemNguyen = (int) diem;  // thủ công: 9.8 -> 9 (cắt bỏ .8, KHÔNG làm tròn!)

        System.out.println("b = " + b);
        System.out.println("diemNguyen = " + diemNguyen);
    }
}
```
- Dòng 4: `a` (`int`) gán thẳng vào `b` (`double`) được, vì `double` rộng hơn `int`.
- Dòng 7: Phải viết `(int) diem`. Nếu chỉ viết `int diemNguyen = diem;` trình biên dịch sẽ báo lỗi ngay!
- Lưu ý: `(int) 9.8` cho ra **`9`**, không phải `10` (nó cắt phăng phần thập phân).

### 6. Những lỗi người mới thường gặp
- Nghĩ `(int) 9.8` sẽ tự làm tròn thành `10`.
- Quên ép kiểu trước khi chia hai số nguyên: `double kq = 5 / 2;` → `5 / 2` chia nguyên ra `2` trước rồi mới đổi thành `2.0`! Muốn ra `2.5` phải viết `(double) 5 / 2` hoặc `5.0 / 2`.

---

### Bài Thực Hành Tổng Hợp TH2 (Sau Bài 1.4 – 1.6)

**Bài toán: Thông tin một hóa đơn đơn giản**
1. Trong `main`, khai báo sẵn (chưa cần nhập từ bàn phím):
   - Mã sản phẩm (chuỗi `String`, ví dụ `"SP01"`), số lượng (`int`, ví dụ `3`), đơn giá (`double`, ví dụ `19.55`), trạng thái còn hàng (`boolean`).
2. Tính thành tiền = số lượng × đơn giá (dạng `double`).
3. Thử ép thành tiền sang số nguyên `int` để xem phần bị cắt bỏ là bao nhiêu.
4. Dùng `printf` in đúng 2 dòng theo mẫu (làm tròn tiền 2 chữ số thập phân):
   - `SP: SP01 | SL: 3 | Thanh tien: 58.65`
   - `Phan nguyen: 58`

*(Gợi ý tư duy: Chú ý ký hiệu định dạng `%s`, `%d`, `%.2f`, `%n`.)*

---

## Bài 1.7: Toán tử

### 1. Nó là gì?
Là các ký hiệu thực hiện phép tính hoặc so sánh trên các giá trị/biến.

### 2. Dùng để làm gì?
- Số học: `+`, `-`, `*`, `/`, `%` (chia lấy dư)
- Tăng/giảm nhanh: `++`, `--`, gán rút gọn `+=`, `-=`, `*=`
- So sánh (trả về `boolean`): `==`, `!=`, `>`, `<`, `>=`, `<=`
- Logic (kết hợp điều kiện): `&&` (VÀ), `||` (HOẶC), `!` (PHỦ ĐỊNH)
- Toán tử 3 ngôi (chọn nhanh 1 trong 2 giá trị): `dieuKien ? giaTriNeuDung : giaTriNeuSai`

### 3. Tại sao cần nó?
Là "động cơ" tính toán công thức (chu vi, diện tích, tiền thuê, VAT) và tạo điều kiện kiểm tra dữ liệu (ví dụ `0 < x && x < 20`).

### 4. Cách sử dụng?
- **Đặc biệt chú ý phép chia `/`:**
  - `số nguyên / số nguyên` → kết quả là **số nguyên** (`5 / 2 == 2`, `10 / 100 == 0`).
  - Có ít nhất 1 số thực (`5.0 / 2`, `1000 * 0.1`) → kết quả là **số thực**.
- **Đặc biệt chú ý phép `+` với chuỗi:** Java tính từ **trái sang phải**!

### 5. Ví dụ thực tế
```java
public class ToanTu {
    public static void main(String[] args) {
        int a = 5;
        int b = 2;
        System.out.println(a / b);                  // 2 (chia nguyên)
        System.out.println((double) a / b);         // 2.5 (chia thực)
        System.out.println(a % b);                  // 1 (chia lấy dư)

        System.out.println("KQ: " + a + b);         // "KQ: 52" (nối chuỗi từ trái sang phải!)
        System.out.println("KQ: " + (a + b));       // "KQ: 7" (cộng trong ngoặc trước)

        double x = 12.5;
        boolean hopLe = (x > 0.0) && (x < 20.0);    // true
        String trangThai = hopLe ? "Hop le" : "Khong hop le";
        System.out.println(trangThai);
    }
}
```
- Dòng 9–10: Rất hay gặp trong bài kiểm tra đọc code! Khi chuỗi đứng trước, `+` biến thành nối chuỗi: `"KQ: " + 5` → `"KQ: 5"`, rồi `"KQ: 5" + 2` → `"KQ: 52"`.
- Dòng 13: Kiểm tra khoảng giá trị trong Java **không** được viết `0 < x < 20`, phải tách thành `x > 0.0 && x < 20.0`.
- Dòng 14: Toán tử 3 ngôi rất tiện khi cần đổi `boolean` sang `"Nam"` / `"Nu"` sau này.

### 6. Những lỗi người mới thường gặp
- Viết toán học `0 < x < 20` trong Java → lỗi biên dịch.
- Viết `=` (gán) thay vì `==` (so sánh bằng).
- Tính 10% bằng `gia * (10 / 100)` → `10 / 100` bằng `0` nên mất sạch VAT! Phải viết `gia * 0.1` hoặc `gia * 10.0 / 100`.
- Không đóng ngoặc khi cộng số sau chuỗi (`"Tong = " + a + b`).

---

## Bài 1.8: Câu lệnh rẽ nhánh `if / else` và `switch`

### 1. Nó là gì?
Là cấu trúc giúp chương trình **chọn đường đi** dựa vào điều kiện đúng hay sai.

### 2. Dùng để làm gì?
- `if / else if / else`: kiểm tra điều kiện tổng quát (so sánh khoảng, lớn/nhỏ, kết hợp `&&`, `||`).
- `switch`: rẽ nhánh gọn gàng khi so sánh **1 biến** với nhiều giá trị cố định (`1`, `2`, `3` hoặc `'D'`, `'H'`).

### 3. Tại sao cần nó?
Trong thực tế không phải mọi dữ liệu đều xử lý giống nhau (ví dụ: rút tiền âm thì báo lỗi, vượt số dư thì báo lỗi, đủ thì mới trừ tiền).

### 4. Cách sử dụng?
```java
if (dieuKien1) {
    // chạy nếu dieuKien1 đúng
} else if (dieuKien2) {
    // chạy nếu dieuKien1 sai và dieuKien2 đúng
} else {
    // chạy nếu tất cả điều kiện trên đều sai
}
```
Với `switch`: nhớ từ khóa `break;` để không bị "rơi xuyên" xuống `case` bên dưới!

### 5. Ví dụ thực tế
```java
public class ReNhanh {
    public static void main(String[] args) {
        double diem = 7.5;
        if (diem < 0 || diem > 10) {
            System.out.println("Diem khong hop le.");
        } else if (diem >= 8.0) {
            System.out.println("Gioi");
        } else if (diem >= 6.5) {
            System.out.println("Kha");
        } else {
            System.out.println("Trung binh / Yeu");
        }

        int thu = 2;
        switch (thu) {
            case 2:
                System.out.println("Thu Hai");
                break;
            case 3:
                System.out.println("Thu Ba");
                break;
            default:
                System.out.println("Ngay khac");
        }
    }
}
```
- Dòng 4: Kiểm tra trường hợp biên/sai trước (`< 0` hoặc `> 10`).
- Dòng 6–12: Khi dòng 6 sai mới xét dòng 8, rồi mới tới dòng 10.
- Dòng 18, 21: `break;` dừng `switch` ngay sau khi khớp `case`.

### 6. Những lỗi người mới thường gặp
- Viết dấu chấm phẩy thừa ngay sau `if`: `if (x > 0); { ... }` → khối `{ ... }` luôn chạy bất chấp điều kiện!
- Quên `break;` trong `switch` làm chạy luôn các `case` bên dưới.
- Nhầm lẫn thứ tự kiểm tra `if / else if` hoặc viết điều kiện dùng `if` khác biệt với `else if` (khi cần loại trừ lẫn nhau).
- Trong Java, điều kiện `if (...)` **bắt buộc** có kiểu `boolean` (không được viết `if (n)` như C/C++!).

---

## Bài 1.9: Vòng lặp `for`, `while`, `do-while`

### 1. Nó là gì?
Cấu trúc giúp chạy lặp đi lặp lại một đoạn lệnh nhiều lần mà không phải copy-paste.

### 2. Dùng để làm gì?
- `for`: dùng khi **biết trước số lần lặp** (ví dụ lặp `n` lần để đọc danh sách).
- `while`: dùng khi lặp **chừng nào điều kiện còn đúng** (chưa biết trước số lần).
- `do-while`: giống `while` nhưng **chạy thân vòng lặp ít nhất 1 lần** rồi mới kiểm tra điều kiện (hay dùng cho menu).

### 3. Tại sao cần nó?
Giả sử cần xử lý 1000 hóa đơn, bạn không thể viết 1000 dòng code giống nhau.

### 4. Cách sử dụng?
- `for (khoiTao; dieuKien; capNhat) { ... }`
- `while (dieuKien) { ... }`
- `do { ... } while (dieuKien);` *(chú ý dấu `;` ở cuối `while`!)*
- Hai từ khóa điều khiển: `break;` (thoát hẳn vòng lặp), `continue;` (bỏ qua phần còn lại của lượt hiện tại, sang lượt tiếp theo).

### 5. Ví dụ thực tế
```java
public class VongLap {
    public static void main(String[] args) {
        int tong = 0;
        for (int i = 1; i <= 5; i++) {
            tong += i; // cộng dồn 1 + 2 + 3 + 4 + 5
        }
        System.out.println("Tong (for) = " + tong);

        int n = 1;
        while (n <= 3) {
            System.out.println("while lan " + n);
            n++;
        }

        int dem = 5;
        do {
            System.out.println("do-while van chay 1 lan du dem = " + dem);
            dem++;
        } while (dem < 3);
    }
}
```
- Dòng 4: `i` đi từ `1` đến `5`. Cộng dồn vào `tong` ra `15`.
- Dòng 10–12: `n++` là cực kỳ quan trọng; quên dòng này sẽ lặp vô hạn.
- Dòng 16–19: Dù `dem = 5` không `< 3`, thân `do` vẫn chạy đúng 1 lần trước khi dừng.

### 6. Những lỗi người mới thường gặp
- Lỗi **lệch 1** (*off-by-one*): viết `i <= n` thay vì `i < n` khi đếm từ `0` (dẫn tới lặp `n + 1` lần).
- Quên tăng/giảm biến đếm trong `while` → treo chương trình (vòng lặp vô hạn).
- Quên dấu `;` sau `do { ... } while (dieuKien);`.

---

### Bài Thực Hành Tổng Hợp TH3 (Sau Bài 1.7 – 1.9)

**Bài toán: Phân loại & thống kê điểm số từ 1 đến 10**
1. Giả sử một số nguyên `n = 15`. Dùng vòng lặp `for` duyệt `i` từ `1` đến `n`:
   - Nếu `i` chia hết cho cả `3` và `5` → in `FizzBuzz`
   - Nếu chỉ chia hết cho `3` → in `Fizz`
   - Nếu chỉ chia hết cho `5` → in `Buzz`
   - Còn lại → in chính số `i`
2. Tính tổng tất cả các **số chẵn** từ `1` đến `n` và in ra màn hình.
3. Dùng `while` đếm xem có bao nhiêu số lẻ chia hết cho `3` trong khoảng `1..n`.

*(Gợi ý tư duy: Chú ý thứ tự `if / else if` — điều kiện "chia hết cả 3 và 5" phải đặt trước!)*

---

## Bài 1.10: Mảng một chiều

### 1. Nó là gì?
Là một danh sách có **số lượng phần tử cố định**, chứa các giá trị **cùng kiểu dữ liệu**, nằm liên tiếp nhau và đánh số thứ tự (chỉ số / *index*) bắt đầu từ **`0`**.

### 2. Dùng để làm gì?
Lưu nhiều giá trị cùng loại (ví dụ danh sách điểm, mảng số nguyên, sau này là mảng đối tượng) dưới 1 tên biến duy nhất để dễ duyệt bằng vòng lặp.

### 3. Tại sao cần nó?
Không thể tạo 100 biến `diem1`, `diem2`, ..., `diem100`.

### 4. Cách sử dụng?
Trong Java, mảng được tạo bằng từ khóa `new` (khác một chút so với C/C++!):
```java
int[] a = new int[5];            // mảng 5 số nguyên, mặc định đều là 0
int[] b = {10, 20, 30, 40};      // khởi tạo sẵn giá trị
```
- Số phần tử của mảng: `a.length` *(lưu ý: không có ngoặc tròn `()`!)*.
- Chỉ số hợp lệ: từ `0` đến `a.length - 1`.
- Ngoài vòng `for` thường, Java có vòng **`for-each`** rất gọn để chỉ đọc từng phần tử:
  ```java
  for (int x : b) {
      System.out.println(x);
  }
  ```

### 5. Ví dụ thực tế
```java
public class MangMotChieu {
    public static void main(String[] args) {
        int[] diem = {7, 8, 5, 10, 6};
        int demChan = 0;

        for (int i = 0; i < diem.length; i++) {
            if (diem[i] % 2 == 0) {
                demChan++;
            }
        }
        System.out.println("So luong so chan: " + demChan);

        // Duyệt bằng for-each khi không cần chỉ số i
        for (int d : diem) {
            System.out.print(d + " ");
        }
        System.out.println();
    }
}
```
- Dòng 3: Tạo mảng 5 phần tử, chỉ số lần lượt là `0, 1, 2, 3, 4`.
- Dòng 6: Điều kiện dừng phải là `i < diem.length` (nhỏ hơn nghiêm ngặt!).
- Dòng 14: Ở mỗi lượt, biến `d` lần lượt giữ giá trị của từng phần tử trong mảng `diem`.

### 6. Những lỗi người mới thường gặp
- Truy cập `diem[diem.length]` (ví dụ `diem[5]` khi mảng dài 5) → văng lỗi `ArrayIndexOutOfBoundsException`!
- Viết `diem.length()` có ngoặc tròn (chỉ `String` mới dùng `.length()`, còn mảng dùng `.length`).
- Dùng vòng `for-each` để **gán lại giá trị** cho phần tử trong mảng (`for (int d : diem) d = 0;` → mảng gốc **không** thay đổi!). Muốn sửa phần tử phải dùng `for (int i = 0; ...)` và `diem[i] = ...`.

---

## Bài 1.11: `String` và xử lý chuỗi

### 1. Nó là gì?
`String` là kiểu dùng để lưu trữ văn bản (nhiều ký tự đặt trong dấu ngoặc kép `"..."`). Đây không phải kiểu nguyên thủy, mà là một kiểu tham chiếu có sẵn nhiều thao tác tiện lợi.

### 2. Dùng để làm gì?
Lưu tên, mã số, email, dòng dữ liệu đọc từ bàn phím; tách chuỗi thành các cột; so sánh chữ; chuyển chữ `"123"` thành số `123`; tạo chuỗi định dạng.

### 3. Tại sao cần nó?
Trong đề cương BKT2, **hầu hết mọi bài** đều dùng `String`: tách dòng bằng Tab (`"\t"`) hoặc dấu cách, so sánh `"Shape"`/`"Circle"`/`"red"`, chuyển `"true"` thành `boolean`, định dạng chuỗi `String.format(...)`.

### 4. Cách sử dụng? (Các công cụ bắt buộc phải nhớ)

| Thao tác | Cú pháp | Kết quả / Ý nghĩa |
| :--- | :--- | :--- |
| Độ dài chuỗi | `s.length()` | Số ký tự (có ngoặc `()`) |
| **So sánh nội dung** | `s1.equals(s2)` | `true` nếu giống từng ký tự (**KHÔNG dùng `==`!**) |
| Xóa khoảng trắng thừa hai đầu | `s.trim()` | Bỏ space/tab dư ở đầu và cuối |
| Tách chuỗi theo dấu phân cách | `s.split("\t")` hoặc `s.split(" ")` | Trả về mảng `String[]` |
| Định dạng chuỗi (không in ngay) | `String.format("Ten: %s, %d", ten, x)` | Trả về 1 `String` mới |
| Chữ `"123"` → `int` | `Integer.parseInt("123")` | `123` |
| Chữ `"9.5"` → `double` | `Double.parseDouble("9.5")` | `9.5` |
| Chữ `"true"` → `boolean` | `Boolean.parseBoolean("true")` | `true` |

### 5. Ví dụ thực tế
```java
public class XuLyChuoi {
    public static void main(String[] args) {
        String s1 = "red";
        String s2 = new String("red"); // tạo chuỗi mới cùng nội dung "red"

        System.out.println(s1 == s2);        // false! (so sánh địa chỉ bộ nhớ)
        System.out.println(s1.equals(s2));   // true!  (so sánh đúng nội dung)

        // Mô phỏng 1 dòng dữ liệu cách nhau bằng dấu Tab (\t)
        String line = "12345\tNguyen Van A\ttrue";
        String[] tokens = line.split("\t");

        int id = Integer.parseInt(tokens[0]);
        String name = tokens[1];
        boolean isMale = Boolean.parseBoolean(tokens[2]);

        String ketQua = String.format("ID:%d | Ten:%s | Nam:%b", id, name, isMale);
        System.out.println(ketQua);
    }
}
```
- Dòng 6–7: **Cực kỳ quan trọng!** `==` so sánh xem 2 biến có trỏ chung 1 ô nhớ không; `.equals()` mới so sánh nội dung chữ.
- Dòng 10–11: `\t` đại diện cho 1 dấu Tab. `split("\t")` cắt dòng thành mảng 3 chuỗi: `["12345", "Nguyen Van A", "true"]`.
- Dòng 13–15: Chuyển từng chuỗi cột sang đúng kiểu (`int`, `String`, `boolean`).
- Dòng 17: `String.format(...)` hoạt động giống hệt `printf`, nhưng trả về chuỗi để lưu hoặc in sau.

### 6. Những lỗi người mới thường gặp
- So sánh chuỗi bằng `if (ten == "Circle")` → **bug kinh điển nhất của người mới học Java!** Luôn dùng `.equals(...)`.
- Nhầm lẫn `s.split(" ")` khi dữ liệu ngăn cách bằng Tab (`"\t"`) — tên người có dấu cách sẽ bị cắt vụn!
- Truyền chuỗi chứa khoảng trắng dư vào `Integer.parseInt(" 10 ")` → lỗi `NumberFormatException` (hãy gọi `.trim()` trước).
- Tưởng `s.trim()` tự sửa chuỗi `s` tại chỗ — thực tế `String` không đổi tại chỗ được, phải gán lại: `s = s.trim();`.

---

## Bài 1.12: `Scanner` và nhập dữ liệu từ bàn phím

### 1. Nó là gì?
`Scanner` là công cụ có sẵn của Java (nằm trong thư viện `java.util.Scanner`) dùng để đọc dữ liệu người dùng nhập từ bàn phím (`System.in`), tương tự `cin` trong C++.

### 2. Dùng để làm gì?
Đọc số nguyên, số thực, một từ, hoặc cả một dòng văn bản từ input chuẩn.

### 3. Tại sao cần nó?
Mọi bài tập xử lý danh sách ở đề cương (5.8, 5.9, 5.10, 6.3–6.7, Google Form) đều cần đọc dữ liệu từ bàn phím hoặc từ file test tự động của HTT.

### 4. Cách sử dụng?
1. Thêm `import java.util.Scanner;` ở **đầu file** (trước mọi `class`).
2. Tạo 1 đối tượng đọc: `Scanner sc = new Scanner(System.in);`
3. Các lệnh đọc hay dùng:
   - `sc.nextInt()` : đọc 1 số nguyên (bỏ qua dấu cách/xuống dòng trước đó).
   - `sc.nextDouble()` : đọc 1 số thực.
   - `sc.next()` : đọc **1 từ** (dừng khi gặp dấu cách hoặc xuống dòng).
   - `sc.nextLine()` : đọc **cả 1 dòng** cho tới khi gặp phím Enter (`\n`).

> **Bẫy trôi dòng (`nextLine()` sau `nextInt()`):**
> Khi bạn nhập `3` rồi bấm Enter, `nextInt()` chỉ lấy số `3` và **để sót ký tự xuống dòng `\n`**. Lần gọi `nextLine()` kế tiếp sẽ nuốt ngay `\n` đó và trả về chuỗi rỗng `""`!
>
> **Cách tránh an toàn nhất (chính đề cương BKT2 cũng dùng!):**
> Đọc cả dòng bằng `sc.nextLine()`, rồi tự chuyển sang số bằng `Integer.parseInt(line.trim())` hoặc `Double.parseDouble(line.trim())`!
> *(Hoặc nếu đã dùng `nextInt()`, hãy gọi thêm 1 dòng `sc.nextLine();` bỏ qua dấu Enter thừa.)*

### 5. Ví dụ thực tế
```java
import java.util.Scanner;

public class NhapDuLieu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap tuoi: ");
        int tuoi = Integer.parseInt(sc.nextLine().trim());

        System.out.print("Nhap ho ten: ");
        String hoTen = sc.nextLine();

        System.out.printf("Chao %s (%d tuoi)%n", hoTen, tuoi);
        sc.close();
    }
}
```
- Dòng 1: Khai báo sử dụng `Scanner`.
- Dòng 5: Mở kênh đọc từ bàn phím `System.in`.
- Dòng 8: Đọc trọn dòng nhập tuổi rồi đổi sang `int` → không còn dấu Enter thừa.
- Dòng 11: Đọc trọn họ tên có dấu cách bình thường.
- Dòng 14: Đóng `Scanner` khi chương trình đã đọc xong hoàn toàn.

### 6. Những lỗi người mới thường gặp
- Quên `import java.util.Scanner;` ở đầu file.
- Bị trôi dòng khi gọi `sc.nextLine()` ngay sau `sc.nextInt()`, `sc.nextDouble()`, hoặc `sc.next()`.
- Tạo nhiều `new Scanner(System.in)` khác nhau trong cùng chương trình (nên tạo **1 cái duy nhất** trong `main` rồi truyền vào dùng khi cần).
- Gọi `sc.close()` quá sớm (giữa chừng khi vẫn cần đọc tiếp từ `System.in`).

---

### Bài Thực Hành Tổng Hợp TH4 (Sau Bài 1.10 – 1.12)

**Bài toán: Đọc danh sách tên & điểm**
1. Nhập số nguyên `n` (`n > 0`) — dùng cách chống trôi dòng.
2. Tạo 2 mảng song song kích thước `n`: `String[] ten` và `double[] diem`.
3. Nhập `n` dòng, mỗi dòng có dạng `Ho Ten<TAB>Diem` (ví dụ: `Nguyen Van An\t8.5`).
   - Dùng `split("\t")` để tách tên và điểm.
4. Tính điểm trung bình của cả lớp và in ra (làm tròn 2 chữ số thập phân).
5. In ra tên của những bạn có điểm `>= 8.0`.

*(Gợi ý tư duy: Nhớ kiểm tra trường hợp không có ai `>= 8.0` thì không in lỗi gì cả.)*

---

## Bài 1.13: Phương thức (Method)

### 1. Nó là gì?
Phương thức (trong C/C++ thường gọi là **hàm** — *function*) là một khối code được đặt tên để thực hiện **một công việc cụ thể**, có thể gọi dùng lại nhiều lần.

### 2. Dùng để làm gì?
Chia nhỏ chương trình lớn thành từng việc rõ ràng: `tinhTong(...)`, `laSoNguyenTo(...)`, `inTieuDe()`.

### 3. Tại sao cần nó?
- Tránh viết lặp lại cùng một đoạn code ở nhiều chỗ.
- Code dễ đọc, dễ sửa lỗi (sai ở đâu sửa đúng 1 chỗ).

### 4. Cách sử dụng?
Ở Giai đoạn 1 (khi tất cả code vẫn nằm trong class `Main`), ta viết thêm `static` trước phương thức phụ để `main` gọi được trực tiếp (sẽ giải thích rõ ở Bài 1.15):
```java
static kieuTraVe tenPhuongThuc(kieu1 thamSo1, kieu2 thamSo2) {
    // thân xử lý
}
```
Quy ước đặt tên trong Java: **camelCase** (chữ đầu viết thường, từ sau viết hoa chữ cái đầu, ví dụ `tinhChuVi`, `kiemTraChan`).

### 5. Ví dụ thực tế
```java
public class ViDuMethod {
    static void inTieuDe() {
        System.out.println("=== CHUONG TRINH TINH TOAN ===");
    }

    public static void main(String[] args) {
        inTieuDe();
        inTieuDe(); // gọi lại dễ dàng mà không copy dòng println
    }
}
```
- Dòng 2–4: Định nghĩa phương thức `inTieuDe` nằm **bên trong** `class ViDuMethod` nhưng **bên ngoài** `main`.
- Dòng 7–8: Gọi phương thức bằng tên kèm cặp ngoặc tròn `()`.

### 6. Những lỗi người mới thường gặp
- Viết định nghĩa phương thức này **lồng bên trong** `main` → Java không cho phép!
- Định nghĩa phương thức xong nhưng quên gọi trong `main` nên nó không bao giờ chạy.
- Quên dấu ngoặc tròn `()` khi gọi phương thức.

---

## Bài 1.14: Tham số, `return` và `void`

### 1. Nó là gì?
- **Tham số (parameter):** dữ liệu "đầu vào" đưa vào cho phương thức làm việc.
- **`return`:** câu lệnh trả kết quả "đầu ra" về nơi đã gọi và kết thúc phương thức ngay lập tức.
- **`void`:** từ khóa báo rằng phương thức **không trả về giá trị nào** (chỉ làm một hành động, ví dụ in ra màn hình).

### 2. Dùng để làm gì?
Giúp phương thức giao tiếp linh hoạt với bên ngoài: nhận dữ liệu khác nhau mỗi lần gọi và trả lại kết quả tính toán để dùng tiếp.

### 3. Tại sao cần nó?
Nếu không có tham số, hàm chỉ tính được đúng 1 bộ số cố định. Nếu không có `return`, bạn không lấy được kết quả đem đi cộng/trừ/in tiếp được.

### 4. Cách sử dụng?
- Nếu khai báo kiểu trả về khác `void` (ví dụ `int`, `double`, `boolean`, `String`), **mọi nhánh đường đi** trong phương thức đều phải có `return` đúng kiểu đó.
- Nếu là `void`, có thể dùng `return;` trống để thoát sớm.
- **Lưu ý truyền tham số:** Với kiểu nguyên thủy (`int`, `double`...), Java truyền **bản sao** — sửa tham số trong hàm không làm đổi biến gốc bên ngoài.

### 5. Ví dụ thực tế
```java
public class ThamSoVaReturn {
    static double tinhTrungBinh(double a, double b) {
        return (a + b) / 2.0;
    }

    static void inXepLoai(double diem) {
        if (diem < 0 || diem > 10) {
            System.out.println("Diem khong hop le!");
            return; // thoát sớm khỏi hàm void
        }
        System.out.println(diem >= 5.0 ? "Dat" : "Chua dat");
    }

    public static void main(String[] args) {
        double tb = tinhTrungBinh(7.0, 9.0);
        System.out.println("TB = " + tb);
        inXepLoai(tb);
        inXepLoai(-2.0);
    }
}
```
- Dòng 2: `double a, double b` là 2 tham số; `double` trước tên hàm là kiểu trả về.
- Dòng 3: Tính xong trả kết quả `8.0` về nơi gọi.
- Dòng 6–12: Hàm `void` không trả giá trị, chỉ in. Dòng 9 dùng `return;` để dừng sớm khi dữ liệu sai.
- Dòng 15: Hứng giá trị trả về vào biến `tb` để tái sử dụng ở dòng 16 và 17.

### 6. Những lỗi người mới thường gặp
- Viết hàm có kiểu trả về `int`/`double` nhưng quên `return` ở nhánh `else` → lỗi `missing return statement`.
- Cố gắng viết `double x = inXepLoai(7);` khi `inXepLoai` là `void`.
- Truyền sai thứ tự hoặc sai kiểu tham số (ví dụ hàm cần `(double, int)` nhưng truyền chữ).
- Viết code phía sau lệnh `return;` trong cùng 1 khối → lỗi *unreachable statement*.

---

## Bài 1.15: `static` ở mức nhập môn

### 1. Nó là gì?
Từ khóa `static` đánh dấu một phương thức (hoặc biến) **thuộc trực tiếp về class**, không cần tạo ra bất kỳ bản sao/đối tượng cụ thể nào mới dùng được.

### 2. Dùng để làm gì?
Trong Giai đoạn 1, `static` cho phép bạn viết các hàm tiện ích ngay trong lớp `Main` và gọi thẳng từ `main()`.

### 3. Tại sao cần nó?
Bởi vì chính hàm `public static void main(String[] args)` mang chữ `static`! **Quy tắc cứng của Java:** Một phương thức `static` chỉ có thể gọi trực tiếp những phương thức/biến cũng là `static` (trừ khi bạn tạo đối tượng bằng `new` — sẽ học ở Giai đoạn 2).

### 4. Cách sử dụng?
- Đặt `static` trước kiểu trả về của hàm tiện ích nằm trong `Main`.
- Gọi trực tiếp `tenHam(...)` (khi cùng lớp) hoặc `TenLop.tenHam(...)` (khi ở lớp khác, ví dụ `Math.sqrt(16)`, `Integer.parseInt("5")`).

### 5. Ví dụ thực tế
```java
public class ViDuStatic {
    static boolean laSoChan(int n) {
        return n % 2 == 0;
    }

    public static void main(String[] args) {
        System.out.println(laSoChan(4));              // gọi trong cùng class
        System.out.println(ViDuStatic.laSoChan(7));   // gọi qua tên class (tương đương)
        System.out.println(Math.max(10, 25));         // dùng sẵn hàm static của Java
    }
}
```
- Dòng 2: Có `static`, nên `main` (dòng 6) gọi thẳng được mà không báo lỗi.
- Dòng 9: `Math.max` là ví dụ hàm `static` có sẵn rất hay gặp (không cần tạo biến `Math`).

### 6. Những lỗi người mới thường gặp
- Viết hàm phụ trong `Main` quên từ khóa `static`, rồi gọi trong `main` → lỗi *non-static method cannot be referenced from a static context*.
- Lạm dụng `static` cho mọi thứ khi bước sang lập trình hướng đối tượng ở Giai đoạn 2 (đến Bài 2.12 sẽ học rõ khi nào **nên** và khi nào **không nên** dùng `static`).

---

### Bài Thực Hành Tổng Hợp TH5 (Cuối Giai Đoạn 1)

**Bài toán: Quản lý điểm mini (chưa dùng OOP)**
1. Viết phương thức `static double tinhTB(double[] a)` trả về giá trị trung bình của mảng.
2. Viết phương thức `static double timMax(double[] a)` trả về điểm cao nhất trong mảng.
3. Viết phương thức `static int demDat(double[] a)` đếm số điểm `>= 5.0`.
4. Trong `main`:
   - Nhập `n` (`n > 0`) bằng cách chống trôi dòng.
   - Nhập `n` điểm số thực (nếu người dùng nhập điểm `< 0` hoặc `> 10` thì yêu cầu nhập lại đúng ô đó bằng vòng `while`).
   - Gọi 3 phương thức trên và in kết quả định dạng 2 chữ số thập phân.

> **Sẵn sàng qua Giai đoạn 2 khi:** Bạn tự viết chạy được TH1–TH5 và giải thích trôi chảy vì sao phải dùng `.equals()`, `split("\t")`, `parseInt`, và tránh chia nguyên. Hãy cập nhật [JAVA_LEARNING_PROGRESS.md](../JAVA_LEARNING_PROGRESS.md) cùng gia sư!
