# Hướng Dẫn, Lời Giải & Giải Thích Chi Tiết Toàn Bộ Đề Cương BKT2 Java

Tài liệu này tổng hợp **đầy đủ 19 bài tập** từ `Đề Cương_BKT2_Java.docx` (Bài **5.1 → 5.10**, **6.1 → 6.6**, **6.7 mở rộng**) và `googlehomework.txt` (**GF-1**, **GF-2**), trình bày cho người mới bắt đầu học OOP theo đúng quy trình **6 bước**:

1. Phân tích đề
2. Xây dựng tư duy giải quyết
3. Code mẫu hoàn chỉnh (**Bản chạy thử** & **Bản nộp HTT** tách rõ)
4. Giải thích chi tiết code (trích dòng quan trọng + ví dụ số cụ thể)
5. Mô phỏng chương trình từng bước theo Test Case trong đề
6. Kiểm thử, lỗi thường gặp, trường hợp biên + Câu hỏi kiểm tra & Bài biến thể

> **Nguyên tắc code:** Sử dụng cú pháp Java cơ bản, dễ đọc, **không** dùng Stream API, Lambda hay Generic nâng cao. Tất cả **19/19 bản chạy thử** đều được biên dịch và chạy kiểm thử bằng `javac` / `java` (OpenJDK 25).

---

## Mục Lục Nhanh (19 Bài)

### Nhóm A — Lớp, Constructor, Getter/Setter có kiểm tra
- [Bài 5.1: Hình chữ nhật có kích thước mặc định (`Rectangle`)](#bài-51-hình-chữ-nhật-có-kích-thước-mặc-định)
- [Bài 5.2: Hình chữ nhật với hai phương thức khởi tạo (`Rectangle`)](#bài-52-hình-chữ-nhật-với-hai-phương-thức-khởi-tạo)
- [Bài 5.3: Tài khoản ngân hàng – bổ sung chức năng rút tiền (`Account`)](#bài-53-tài-khoản-ngân-hàng--bổ-sung-chức-năng-rút-tiền)
- [Bài 5.4: Hóa đơn bán thiết bị vi tính (`Invoice`)](#bài-54-hóa-đơn-bán-thiết-bị-vi-tính)
- [Bài 5.5: Nhân viên và lương tháng (`Employee`)](#bài-55-nhân-viên-và-lương-tháng)
- [Bài 5.6: Ngày tháng năm – hiển thị kiểu Việt Nam (`Date` – `displayDate`)](#bài-56-ngày-tháng-năm--hiển-thị-kiểu-việt-nam)
- [Bài 5.7: Ngày tháng năm – phương thức `toString()` (`Date`)](#bài-57-ngày-tháng-năm--phương-thức-tostring)

### Nhóm B — Thành viên `static`
- [Bài 5.8: Tên trường dùng chung cho mọi sinh viên (`Student`)](#bài-58-tên-trường-dùng-chung-cho-mọi-sinh-viên)

### Nhóm C — Mảng đối tượng & Nhập liệu `Scanner`
- [Bài 5.9: Đọc danh sách sinh viên vào mảng `Student[]`](#bài-59-đọc-danh-sách-sinh-viên-vào-mảng-student)
- [Bài 5.10: Mảng `Student[]` với phương thức `inputData()`](#bài-510-mảng-student-với-phương-thức-inputdata)

### Nhóm D — Kế thừa (`extends`, `protected`, `super`, `@Override`)
- [Bài 6.1: Hình chữ nhật và hình vuông (`Rectangle`, `Square`)](#bài-61-hình-chữ-nhật-và-hình-vuông)
- [Bài 6.2: Hình (`Shape`), hình tròn (`Circle`) và hình chữ nhật (`Rectangle2`)](#bài-62-hình-shape-hình-tròn-và-hình-chữ-nhật)

### Nhóm E — Đa hình với `List` / `ArrayList` & `instanceof`
- [Bài 6.3: Danh sách hình chữ nhật/hình vuông – in toàn bộ](#bài-63-danh-sách-hình-chữ-nhậthình-vuông--in-toàn-bộ)
- [Bài 6.4: Danh sách hình chữ nhật/hình vuông – lọc hình vuông `area() > 10`](#bài-64-danh-sách-hình-chữ-nhậthình-vuông--lọc-hình-vuông-diện-tích--10)
- [Bài 6.5: Danh sách hình theo tên và màu – vẽ toàn bộ](#bài-65-danh-sách-hình-theo-tên-và-màu--vẽ-toàn-bộ)
- [Bài 6.6: Danh sách hình – chỉ vẽ các hình màu `"red"`](#bài-66-danh-sách-hình--chỉ-vẽ-các-hình-màu-red)

### Mở Rộng & Google Form (Câu 1 + 2 trong đề thi)
- [Bài 6.7 (Mở rộng): Quản lý tài liệu thư viện (`TaiLieu`, `Sach`, `TapChi`, `Bao`, `QuanLySach`)](#bài-67-mở-rộng-quản-lý-tài-liệu-thư-viện)
- [Bài GF-1 (Google Form Bài 1): Hệ thống tính tiền thuê xe (`Vehicle`, `DailyVehicle`, `HourlyVehicle`)](#bài-gf-1-google-form-bài-1-hệ-thống-tính-tiền-thuê-xe)
- [Bài GF-2 (Google Form Bài 2): Quản lý vé tham quan công viên (`Ticket`, `VIPGameTicket`, `EventTicket`, `Booking`)](#bài-gf-2-google-form-bài-2-quản-lý-vé-tham-quan-công-viên)

---

## Ghi Chú Các Điểm Chưa Thống Nhất Trong Tài Liệu Gốc

1. **Số lượng bài phần 5:** Trang 1 của `Đề Cương_BKT2_Java.docx` có tiêu đề *"Random trong 5.1 → 5.11"*, nhưng bảng cấu trúc ngay phía trên ghi `5.1 → 5.10` và thực tế đề cương chỉ có **10 bài** (`5.1 → 5.10`).
2. **Tên lớp test ở Bài 5.8:** Trong chú thích của bảng Test có dòng `// copy đoạn mã dưới đây vào main() của lớp SinhVienTest`, nhưng phần hướng dẫn ngay trang 16 quy định tạo `public class StudentTest` lưu file `StudentTest.java`.
3. **Sơ đồ UML ở Bài 6.2:** Hộp `Shape` trên hình không ghi dòng `+draw(): void`, nhưng mô tả bằng chữ ngay bên dưới yêu cầu rõ `Shape` phải có `draw()`. Trong lời giải, ta cài đặt đầy đủ `draw()` ở `Shape` để test case chạy đúng.
4. **Tham số `nhapDanhSach` ở Bài 6.7:** Mô tả chữ viết `nhapDanhSach()` (không ghi tham số), nhưng sơ đồ UML trang 36 và toàn bộ Test case trang 37 đều gọi `ql.nhapDanhSach(scanner);`. Do đó bắt buộc phải khai báo `public void nhapDanhSach(Scanner scanner)`.

---

## Lộ Trình Học Khuyến Nghị (Từ Dễ Đến Khó)

```text
5.1 → 5.2 → 5.5 → 5.4 → 5.3 → 5.6 → 5.7 → 5.8 → 5.9 → 5.10
    → 6.1 → 6.2 → 6.3 → 6.4 → 6.5 → 6.6 → 6.7 → GF-1 → GF-2
```

- **Vì sao học `5.5 → 5.4 → 5.3` trước `5.6–5.7`?** `5.5` ít nhánh điều kiện nhất (dễ nắm `this` & `toString()`); `5.4` thêm tính tiền; `5.3` thêm xử lý 3 nhánh rút tiền; `5.6–5.7` kiểm tra cả ở constructor lẫn setter.
- **Nhớ cơ chế chấm HTT:** Mỗi lần bấm Check sai bị trừ **5%** điểm tối đa câu đó. Luôn chạy thử bằng bản chạy thử trên máy trước khi copy bản nộp HTT!

---

## Bài 5.1: Hình chữ nhật có kích thước mặc định

> **Giải thích OOP lần đầu gặp:**
> - **Class (Lớp):** Bản thiết kế (khuôn) quy định một thực thể có dữ liệu gì (`length`, `width`) và hành vi gì (`getPerimeter()`, `getArea()`). Bản thân class chưa phải là hình chữ nhật thật.
> - **Object (Đối tượng):** Một hình chữ nhật cụ thể được tạo ra bằng `new Rectangle()`.
> - **Encapsulation (Đóng gói) & `private`:** Khóa thuộc tính bằng `private` để code bên ngoài không gán bừa `rec.length = -5;`. Bên ngoài chỉ được đọc qua **Getter (`get...`)** và sửa qua **Setter (`set...`)** có `if` kiểm tra.
> - **Constructor mặc định:** Vì Bài 5.1 chưa tự viết constructor, Java tự tặng sẵn `Rectangle() {}` không tham số.

### Bước 1: Phân tích đề
- **Class cần tạo:** `Rectangle` (kèm `Main` để chạy thử).
- **Thuộc tính:** `length` (`double`, mặc định `1.0`), `width` (`double`, mặc định `1.0`). Dùng `private` để đóng gói (vẫn hoàn toàn tương thích HTT).
- **Constructor:** Không cần viết (dùng mặc định).
- **Phương thức:** `getPerimeter()`, `getArea()`, `setLength(double myLength)`, `getLength()`, `setWidth(double myWidth)`, `getWidth()` (để `public`).
- **Điều kiện hợp lệ:** `0.0 < length < 20.0` và `0.0 < width < 20.0`. Nếu sai → giữ nguyên giá trị hiện tại.
- **Input / Output:** Không đọc `Scanner`; test gọi setter rồi in `printf` với `%.2f`.
- **Kiến thức sử dụng:** Class/Object, `private`/`public`, Getter/Setter validation, `&&`.

### Bước 2: Xây dựng tư duy giải quyết
1. Tạo `class Rectangle`.
2. Khai báo 2 thuộc tính `private double length = 1.0;` và `private double width = 1.0;`.
3. Viết `getPerimeter()` trả về `2 * (length + width)` và `getArea()` trả về `length * width`.
4. Viết `setLength(double myLength)` và `setWidth(double myWidth)` có `if (x > 0.0 && x < 20.0)`.
5. Viết `getLength()` và `getWidth()`.
6. Tạo `public class Main` chạy cả 5 Test Case.

### Bước 3: Code mẫu hoàn chỉnh

**Phiên bản 1: Bản chạy thử (`Main.java`)**
```java
class Rectangle {
    private double length = 1.0;
    private double width = 1.0;

    public double getPerimeter() {
        return 2 * (length + width);
    }

    public double getArea() {
        return length * width;
    }

    public void setLength(double myLength) {
        if (myLength > 0.0 && myLength < 20.0) {
            length = myLength;
        }
    }

    public double getLength() {
        return length;
    }

    public void setWidth(double myWidth) {
        if (myWidth > 0.0 && myWidth < 20.0) {
            width = myWidth;
        }
    }

    public double getWidth() {
        return width;
    }
}

public class Main {
    public static void main(String[] args) {
        Rectangle rec1 = new Rectangle();
        rec1.setLength(2.0);
        rec1.setWidth(3.0);
        System.out.printf("Hinh chu nhat voi kich thuoc (dai, rong): %.2f, %.2f%n", rec1.getLength(), rec1.getWidth());
        System.out.printf("Chu vi: %.2f%n", rec1.getPerimeter());
        System.out.printf("Dien tich: %.2f%n", rec1.getArea());

        Rectangle rec2 = new Rectangle();
        System.out.printf("Hinh chu nhat voi kich thuoc (dai, rong): %.2f, %.2f%n", rec2.getLength(), rec2.getWidth());
        System.out.printf("Chu vi: %.2f%n", rec2.getPerimeter());
        System.out.printf("Dien tich: %.2f%n", rec2.getArea());

        Rectangle rec3 = new Rectangle();
        rec3.setLength(0.0);
        rec3.setWidth(20.0);
        System.out.printf("Hinh chu nhat voi kich thuoc (dai, rong): %.2f, %.2f%n", rec3.getLength(), rec3.getWidth());
        System.out.printf("Chu vi: %.2f%n", rec3.getPerimeter());
        System.out.printf("Dien tich: %.2f%n", rec3.getArea());

        Rectangle rec4 = new Rectangle();
        rec4.setLength(-1.0);
        rec4.setWidth(21.0);
        System.out.printf("Hinh chu nhat voi kich thuoc (dai, rong): %.2f, %.2f%n", rec4.getLength(), rec4.getWidth());
        System.out.printf("Chu vi: %.2f%n", rec4.getPerimeter());
        System.out.printf("Dien tich: %.2f%n", rec4.getArea());

        Rectangle rec5 = new Rectangle();
        rec5.setLength(5.5);
        rec5.setWidth(-10.5);
        System.out.printf("Hinh chu nhat voi kich thuoc (dai, rong): %.2f, %.2f%n", rec5.getLength(), rec5.getWidth());
        System.out.printf("Chu vi: %.2f%n", rec5.getPerimeter());
        System.out.printf("Dien tich: %.2f%n", rec5.getArea());
    }
}
```

**Phiên bản 2: Bản nộp HTT (chỉ nộp `class Rectangle`)**
```java
class Rectangle {
    private double length = 1.0;
    private double width = 1.0;

    public double getPerimeter() {
        return 2 * (length + width);
    }

    public double getArea() {
        return length * width;
    }

    public void setLength(double myLength) {
        if (myLength > 0.0 && myLength < 20.0) {
            length = myLength;
        }
    }

    public double getLength() {
        return length;
    }

    public void setWidth(double myWidth) {
        if (myWidth > 0.0 && myWidth < 20.0) {
            width = myWidth;
        }
    }

    public double getWidth() {
        return width;
    }
}
```

### Bước 4: Giải thích chi tiết code
```java
private double length = 1.0;
private double width = 1.0;
```
- Kiểu `double` vì kích thước có số lẻ (`5.5`, `-10.5`). Gán sẵn `1.0` để Test 2 (không gọi setter) vẫn có kích thước `(1.00, 1.00)`. Dùng `private` để chặn gán sai trực tiếp từ bên ngoài.

```java
if (myLength > 0.0 && myLength < 20.0) {
    length = myLength;
}
```
- Tên tham số `myLength` khác `length` nên chưa cần `this.`.
- Truyền `2.0` → đúng cả 2 vế → đổi thành `2.0`. Truyền `0.0` hoặc `20.0` → sai → bỏ qua, giữ nguyên giá trị cũ (không dùng `else` gán về `1.0` kẻo ghi đè mất giá trị hợp lệ trước đó!).

### Bước 5: Mô phỏng chương trình (Test 5)
1. `new Rectangle()` → tạo đối tượng có `length = 1.0`, `width = 1.0`.
2. `rec5.setLength(5.5)` → `5.5 > 0.0 && 5.5 < 20.0` là `true` → `length = 5.5`.
3. `rec5.setWidth(-10.5)` → `-10.5 > 0.0` là `false` → bỏ qua, `width` vẫn là `1.0`.
4. `getLength()` → `5.50`, `getWidth()` → `1.00`.
5. `getPerimeter()` → `2 * (5.5 + 1.0) = 13.00`; `getArea()` → `5.5 * 1.0 = 5.50`.

### Bước 6: Kiểm thử, lỗi thường gặp & Luyện tập
- **Kết quả mong đợi 5 test:**
  - Test 1: `2.00, 3.00` | `10.00` | `6.00`
  - Test 2, 3, 4: `1.00, 1.00` | `4.00` | `1.00`
  - Test 5: `5.50, 1.00` | `13.00` | `5.50`
- **Lỗi biên dịch:** Viết `if (0 < myLength < 20)` (sai cú pháp Java); quên `return`; để `public class Rectangle` trong file `Main.java`.
- **Lỗi logic / test ẩn:** Dùng `>= 0.0` hoặc `<= 20.0` (sai Test 3); thêm `else { length = 1.0; }`.
- **Trường hợp biên nên test thêm:** `0.0001`, `19.9999`, và gọi `setLength(5.0)` rồi `setLength(20.0)`.
- **Câu hỏi kiểm tra:** (1) Đổi `&&` thành `||` thì `setLength(-5.0)` có bị chặn không? (2) Đang có `length = 4.0`, gọi `setLength(20.0)` thì `getLength()` bằng mấy?
- **Bài biến thể:** Tạo `class Circle` (`private double radius = 1.0`), `setRadius` chỉ nhận `0.0 < r <= 50.0`, có `getCircumference()` và `getArea()`.

---

## Bài 5.2: Hình chữ nhật với hai phương thức khởi tạo

> **Giải thích OOP lần đầu gặp — Constructor (Phương thức khởi tạo):**
> - Là phương thức đặc biệt chạy **tự động đúng 1 lần** khi viết `new Rectangle(...)`.
> - **Khác method thường:** Tên **trùng hệt tên class**, **KHÔNG có kiểu trả về** (kể cả `void`!).
> - Có thể có **nhiều constructor** (nạp chồng — khác số lượng hoặc kiểu tham số).
> - **Bẫy cực quan trọng:** Khi bạn tự viết ít nhất 1 constructor có tham số, Java sẽ **ngừng tự tạo constructor rỗng**. Muốn vẫn dùng được `new Rectangle()` thì bạn bắt buộc phải tự viết thêm `public Rectangle() { ... }`.

### Bước 1: Phân tích đề
- **Class cần tạo:** `Rectangle` (kèm `Main` chạy thử).
- **Thuộc tính:** `private double length = 1.0;`, `private double width = 1.0;`.
- **Constructor (2 cái):**
  1. `public Rectangle()`: khởi tạo `length` và `width` về `1.0`.
  2. `public Rectangle(double l, double w)`: gọi lại `setLength(l)` và `setWidth(w)`.
- **Phương thức:** Giống Bài 5.1 (`getPerimeter`, `getArea`, `setLength`, `getLength`, `setWidth`, `getWidth`).
- **Input / Output:** Không đọc `Scanner`; test gọi cả 2 dạng constructor và `printf`.
- **Kiến thức sử dụng:** Constructor không tham số, constructor có tham số, gọi setter từ constructor.

### Bước 2: Xây dựng tư duy giải quyết
1. Giữ nguyên thuộc tính mặc định `1.0` (để lỡ constructor 2 tham số nhận giá trị sai như `new Rectangle(-1, 5)` thì thuộc tính vẫn an toàn ở `1.0` thay vì `0.0`!).
2. Viết `public Rectangle()` gán `length = 1.0; width = 1.0;`.
3. Viết `public Rectangle(double l, double w)` gọi `setLength(l);` và `setWidth(w);`.
4. Giữ nguyên các getter/setter/tính chu vi/diện tích như Bài 5.1.
5. Tạo `Main` kiểm tra cả 5 Test Case trong đề.

### Bước 3: Code mẫu hoàn chỉnh

**Phiên bản 1: Bản chạy thử (`Main.java`)**
```java
class Rectangle {
    private double length = 1.0;
    private double width = 1.0;

    // Constructor không tham số
    public Rectangle() {
        length = 1.0;
        width = 1.0;
    }

    // Constructor có 2 tham số, gọi lại setter để kiểm tra hợp lệ
    public Rectangle(double l, double w) {
        setLength(l);
        setWidth(w);
    }

    public double getPerimeter() {
        return 2 * (length + width);
    }

    public double getArea() {
        return length * width;
    }

    public void setLength(double myLength) {
        if (myLength > 0.0 && myLength < 20.0) {
            length = myLength;
        }
    }

    public double getLength() {
        return length;
    }

    public void setWidth(double myWidth) {
        if (myWidth > 0.0 && myWidth < 20.0) {
            width = myWidth;
        }
    }

    public double getWidth() {
        return width;
    }
}

public class Main {
    public static void main(String[] args) {
        Rectangle rec1 = new Rectangle();
        rec1.setLength(2.0);
        rec1.setWidth(3.0);
        System.out.printf("Hinh chu nhat voi kich thuoc (dai, rong): %.2f, %.2f%n", rec1.getLength(), rec1.getWidth());
        System.out.printf("Chu vi: %.2f%n", rec1.getPerimeter());
        System.out.printf("Dien tich: %.2f%n", rec1.getArea());

        Rectangle rec2 = new Rectangle();
        System.out.printf("Hinh chu nhat voi kich thuoc (dai, rong): %.2f, %.2f%n", rec2.getLength(), rec2.getWidth());
        System.out.printf("Chu vi: %.2f%n", rec2.getPerimeter());
        System.out.printf("Dien tich: %.2f%n", rec2.getArea());

        Rectangle rec3 = new Rectangle(4, 5);
        System.out.printf("Hinh chu nhat voi kich thuoc (dai, rong): %.2f, %.2f%n", rec3.getLength(), rec3.getWidth());
        System.out.printf("Chu vi: %.2f%n", rec3.getPerimeter());
        System.out.printf("Dien tich: %.2f%n", rec3.getArea());

        Rectangle rec4 = new Rectangle(6, 3);
        System.out.printf("Hinh chu nhat voi kich thuoc (dai, rong): %.2f, %.2f%n", rec4.getLength(), rec4.getWidth());
        System.out.printf("Chu vi: %.2f%n", rec4.getPerimeter());
        System.out.printf("Dien tich: %.2f%n", rec4.getArea());

        Rectangle rec5 = new Rectangle();
        rec5.setLength(5.5);
        rec5.setWidth(-10.5);
        System.out.printf("Hinh chu nhat voi kich thuoc (dai, rong): %.2f, %.2f%n", rec5.getLength(), rec5.getWidth());
        System.out.printf("Chu vi: %.2f%n", rec5.getPerimeter());
        System.out.printf("Dien tich: %.2f%n", rec5.getArea());
    }
}
```

**Phiên bản 2: Bản nộp HTT (chỉ nộp `class Rectangle`)**
```java
class Rectangle {
    private double length = 1.0;
    private double width = 1.0;

    public Rectangle() {
        length = 1.0;
        width = 1.0;
    }

    public Rectangle(double l, double w) {
        setLength(l);
        setWidth(w);
    }

    public double getPerimeter() {
        return 2 * (length + width);
    }

    public double getArea() {
        return length * width;
    }

    public void setLength(double myLength) {
        if (myLength > 0.0 && myLength < 20.0) {
            length = myLength;
        }
    }

    public double getLength() {
        return length;
    }

    public void setWidth(double myWidth) {
        if (myWidth > 0.0 && myWidth < 20.0) {
            width = myWidth;
        }
    }

    public double getWidth() {
        return width;
    }
}
```

### Bước 4: Giải thích chi tiết code
```java
public Rectangle(double l, double w) {
    setLength(l);
    setWidth(w);
}
```
- Khi gọi `new Rectangle(4, 5)`, hai số nguyên `4` và `5` tự động ép kiểu ngầm định sang `double` (`4.0` và `5.0`).
- Gọi lại `setLength(l)` thay vì viết `length = l;` giúp **tái sử dụng điều kiện kiểm tra** — không lặp code và chặn được dữ liệu sai ngay lúc khởi tạo.
- Vì `length = 1.0; width = 1.0;` đã được khởi tạo trước khi thân constructor chạy, nên nếu truyền `new Rectangle(0, 25)` thì cả hai vẫn an toàn ở `1.0` (chứ không bị `0.0`!).

### Bước 5: Mô phỏng chương trình (Test 3: `new Rectangle(4, 5)`)
1. Cấp phát đối tượng `rec3`, gán sẵn `length = 1.0`, `width = 1.0`.
2. Gọi `Rectangle(4.0, 5.0)`:
   - `setLength(4.0)`: `4.0 > 0 && 4.0 < 20` → `true` → `length = 4.0`.
   - `setWidth(5.0)`: `5.0 > 0 && 5.0 < 20` → `true` → `width = 5.0`.
3. `getPerimeter()` → `2 * (4.0 + 5.0) = 18.00`; `getArea()` → `4.0 * 5.0 = 20.00`.

### Bước 6: Kiểm thử, lỗi thường gặp & Luyện tập
- **Kết quả mong đợi:** Test 1 (`2.00, 3.00` | `10.00` | `6.00`); Test 2 (`1.00, 1.00` | `4.00` | `1.00`); Test 3 (`4.00, 5.00` | `18.00` | `20.00`); Test 4 (`6.00, 3.00` | `18.00` | `18.00`); Test 5 (`5.50, 1.00` | `13.00` | `5.50`).
- **Lỗi biên dịch:** Viết `public void Rectangle(...)` (sai vì constructor không có `void`); quên viết lại `Rectangle()` khiến `new Rectangle()` báo lỗi.
- **Lỗi logic:** Bỏ `= 1.0` ở dòng khai báo thuộc tính → nếu test ẩn gọi `new Rectangle(-5, 3)` thì `length` thành `0.0` thay vì `1.0`.
- **Câu hỏi kiểm tra:** (1) Vì sao `new Rectangle(4, 5)` vẫn chạy dù tham số constructor là `double`? (2) Điều gì xảy ra nếu xóa constructor không tham số `public Rectangle()`?
- **Bài biến thể:** Bổ sung 2 constructor cho lớp `Circle` ở Bài 5.1 (`Circle()` đặt `radius = 1.0`, `Circle(double r)` gọi `setRadius(r)`).

---

## Bài 5.3: Tài khoản ngân hàng – bổ sung chức năng rút tiền

> **Giải thích OOP lần đầu gặp — `this` và `toString()`:**
> - **`this`:** Đại diện cho **chính đối tượng hiện tại**. Trong `public Account(String name, double balance)`, viết `this.name = name;` để Java biết vế trái là **thuộc tính**, vế phải là **tham số** trùng tên.
> - **`toString()`:** Khi viết `System.out.println(account1);`, Java **tự động gọi** `account1.toString()` để lấy chuỗi mô tả thay vì in địa chỉ bộ nhớ kiểu `Account@1a2b3c`.

### Bước 1: Phân tích đề
- **Class cần nộp:** `Account` (chạy thử bằng `public class AccountTest` lưu file `AccountTest.java`).
- **Thuộc tính (`private`):** `name` (`String`), `balance` (`double`).
- **Constructor:** `public Account(String name, double balance)` (đề đã cho sẵn).
- **Phương thức đã có:** `deposit`, `getBalance`, `setName`, `getName`, `toString` (`"%s so du: $%.2f"`).
- **Phương thức cần hoàn thiện:** `public void withdraw(double amount)`:
  - Nếu `amount <= 0`: không đổi `balance`, in `"So tien rut khong hop le."`
  - Nếu `amount > balance`: không đổi `balance`, in `"So tien rut vuot qua so du."`
  - Ngược lại (`0 < amount <= balance`): `balance = balance - amount;`
- **Kiến thức sử dụng:** `private`, `this`, `toString()`, `if / else if / else`.

### Bước 2: Xây dựng tư duy giải quyết
1. Giữ nguyên toàn bộ code lớp `Account` đề đã cung cấp.
2. Trong `withdraw(double amount)`, kiểm tra theo thứ tự loại trừ:
   - Trường hợp số âm hoặc `0` (`amount <= 0`) → in lỗi và không trừ tiền.
   - Trường hợp lớn hơn số dư (`amount > balance`) → in lỗi và không trừ tiền.
   - Trường hợp còn lại → trừ tiền (`balance = balance - amount;`).
3. Tạo `AccountTest` chạy cả 5 test case.

### Bước 3: Code mẫu hoàn chỉnh

**Phiên bản 1: Bản chạy thử (`AccountTest.java`)**
```java
class Account {
    private String name;
    private double balance;

    public Account(String name, double balance) {
        this.name = name;
        if (balance > 0.0)
            this.balance = balance;
    }

    public void deposit(double depositAmount) {
        if (depositAmount > 0.0)
            balance = balance + depositAmount;
    }

    public double getBalance() {
        return balance;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public String toString() {
        return String.format("%s so du: $%.2f", name, balance);
    }

    public void withdraw(double amount) {
        if (amount <= 0.0) {
            System.out.println("So tien rut khong hop le.");
        } else if (amount > balance) {
            System.out.println("So tien rut vuot qua so du.");
        } else {
            balance = balance - amount;
        }
    }
}

public class AccountTest {
    public static void main(String[] args) {
        System.out.println("=== TEST 1 ===");
        Account a1 = new Account("Jane Green", 50.00);
        System.out.println(a1);
        a1.deposit(10.0);
        a1.withdraw(20.0);
        System.out.println(a1);
        a1.withdraw(41.0);
        System.out.println(a1);

        System.out.println("=== TEST 2 ===");
        Account a2 = new Account("Jane Green", 50.00);
        a2.deposit(10.0);
        a2.withdraw(10.0);
        a2.withdraw(100.0);
        System.out.println(a2);
        a2.deposit(100.0);
        System.out.println(a2);
        a2.deposit(50.0);
        a2.deposit(60.0);
        a2.withdraw(100.0);
        System.out.println(a2);

        System.out.println("=== TEST 3 ===");
        Account a3 = new Account("Jane Green", 50.00);
        System.out.println(a3);
        a3.deposit(10.0);
        System.out.println(a3);

        System.out.println("=== TEST 4 ===");
        Account a4 = new Account("Jane Green", 50.00);
        System.out.println(a4);
        a4.withdraw(10.0);
        System.out.println(a4);

        System.out.println("=== TEST 5 ===");
        Account a5 = new Account("Jane Green", 50.00);
        System.out.println(a5);
        a5.deposit(-10.0);
        a5.withdraw(-100.0);
        System.out.println(a5);
    }
}
```

**Phiên bản 2: Bản nộp HTT (chỉ nộp `class Account`)**
```java
class Account {
    private String name;
    private double balance;

    public Account(String name, double balance) {
        this.name = name;
        if (balance > 0.0)
            this.balance = balance;
    }

    public void deposit(double depositAmount) {
        if (depositAmount > 0.0)
            balance = balance + depositAmount;
    }

    public double getBalance() {
        return balance;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public String toString() {
        return String.format("%s so du: $%.2f", name, balance);
    }

    public void withdraw(double amount) {
        if (amount <= 0.0) {
            System.out.println("So tien rut khong hop le.");
        } else if (amount > balance) {
            System.out.println("So tien rut vuot qua so du.");
        } else {
            balance = balance - amount;
        }
    }
}
```

### Bước 4: Giải thích chi tiết code
```java
public void withdraw(double amount) {
    if (amount <= 0.0) {
        System.out.println("So tien rut khong hop le.");
    } else if (amount > balance) {
        System.out.println("So tien rut vuot qua so du.");
    } else {
        balance = balance - amount;
    }
}
```
- **Chú ý chính xác từng ký tự:** Cả 2 thông báo đều **không dấu tiếng Việt** và **có dấu chấm `.` ở cuối**.
- Nếu viết `amount >= balance` là **sai**: rút đúng bằng số dư hiện tại (ví dụ còn `50.0`, rút `50.0`) là hợp lệ, số dư còn `0.00`.
- `this.name = name;` trong constructor: nếu bỏ `this.` thì `name = name;` chỉ tự gán tham số cho chính nó, thuộc tính `this.name` sẽ mãi là `null`.

### Bước 5: Mô phỏng chương trình (Test 1)
1. `new Account("Jane Green", 50.00)` → `name = "Jane Green"`, `balance = 50.0`.
2. `System.out.println(a1)` → gọi `toString()` → in `Jane Green so du: $50.00`.
3. `a1.deposit(10.0)` → `10.0 > 0` → `balance = 60.0`.
4. `a1.withdraw(20.0)` → không `<= 0`, không `> 60.0` → `balance = 40.0`.
5. `System.out.println(a1)` → in `Jane Green so du: $40.00`.
6. `a1.withdraw(41.0)` → `41.0 > 40.0` (`true`) → in `So tien rut vuot qua so du.`, `balance` giữ nguyên `40.0`.
7. `System.out.println(a1)` → in `Jane Green so du: $40.00`.

### Bước 6: Kiểm thử, lỗi thường gặp & Luyện tập
- **Lỗi thường gặp:** Thiếu dấu chấm cuối câu trong thông báo; viết sai chữ hoa/thường (`so tien rut...`); dùng `amount < 0` (bỏ sót `amount == 0`!); nộp nhầm cả `AccountTest`.
- **Trường hợp biên:** `withdraw(0.0)` → phải báo `"So tien rut khong hop le."`; `withdraw(balance)` → rút thành công về `$0.00`.
- **Câu hỏi kiểm tra:** (1) Khi nào `System.out.println(account1)` gọi `toString()`? (2) Nếu sửa `withdraw` thành 2 lệnh `if` rời nhau (thay vì `else if`) và `balance = 50.0`, gọi `withdraw(-10.0)` sẽ chạy nhánh nào?
- **Bài biến thể:** Viết thêm phương thức `transferTo(Account other, double amount)` chuyển tiền an toàn từ tài khoản này sang `other`.

---

## Bài 5.4: Hóa đơn bán thiết bị vi tính

### Bước 1: Phân tích đề
- **Class cần nộp:** `Invoice` (chạy thử bằng `public class InvoiceTest` lưu file `InvoiceTest.java`).
- **Thuộc tính (`private`):** `partNumber` (`String`), `description` (`String`), `quantity` (`int`), `price` (`double`).
- **Constructor:** 4 tham số `(String partNumber, String description, int quantity, double price)`.
- **Getter / Setter:** Đủ cho 4 thuộc tính.
  - **QUY TẮC QUAN TRỌNG (khác Bài 5.5!):** Nếu `quantity <= 0` → **đặt `quantity = 0`**. Nếu `price <= 0` → **đặt `price = 0.0`**.
- **Phương thức khác:** `getInvoiceAmount()` trả về `double` (`quantity * price`). Giữ nguyên `toString()` đề đã cho.
- **Kiến thức sử dụng:** Constructor, `this`, Getter/Setter dạng **đặt về giá trị mặc định (`0`/`0.0`)**, `@Override toString()`.

### Bước 2: Xây dựng tư duy giải quyết
1. Khai báo 4 thuộc tính `private`.
2. Viết constructor 4 tham số: gán `partNumber`, `description`, và gọi `setQuantity(quantity)`, `setPrice(price)` để tái sử dụng kiểm tra.
3. Viết getter/setter cho `partNumber`, `description`.
4. Viết `setQuantity` (dương thì gán, ngược lại gán `0`) và `setPrice` (dương thì gán, ngược lại gán `0.0`).
5. Viết `getInvoiceAmount()` trả về `quantity * price`.
6. Giữ nguyên `toString()` có `@Override`.

### Bước 3: Code mẫu hoàn chỉnh

**Phiên bản 1: Bản chạy thử (`InvoiceTest.java`)**
```java
class Invoice {
    private String partNumber;
    private String description;
    private int quantity;
    private double price;

    public Invoice(String partNumber, String description, int quantity, double price) {
        this.partNumber = partNumber;
        this.description = description;
        setQuantity(quantity);
        setPrice(price);
    }

    public void setPartNumber(String pn) {
        partNumber = pn;
    }

    public String getPartNumber() {
        return partNumber;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    public void setQuantity(int quantity) {
        if (quantity > 0) {
            this.quantity = quantity;
        } else {
            this.quantity = 0;
        }
    }

    public int getQuantity() {
        return quantity;
    }

    public void setPrice(double price) {
        if (price > 0.0) {
            this.price = price;
        } else {
            this.price = 0.0;
        }
    }

    public double getPrice() {
        return price;
    }

    public double getInvoiceAmount() {
        return quantity * price;
    }

    @Override
    public String toString() {
        return String.format("Part number:%s, Quantity:%d, Price:%.2f, Amount:%.2f",
                this.partNumber, this.quantity, this.price, this.getInvoiceAmount());
    }
}

public class InvoiceTest {
    public static void main(String[] args) {
        Invoice i1 = new Invoice("CPU0001", "CPU-Intel-Core i9-12900KF", 1, 50.00);
        i1.setPartNumber("CPU002");
        i1.setDescription("CPU-AMD-Ryzen-7-7700");
        i1.setQuantity(100);
        i1.setPrice(99.99);
        System.out.println(i1);

        Invoice i2 = new Invoice("CPU0001", "CPU-Intel-Core i9-12900KF", 1, 50.00);
        i2.setQuantity(0);
        i2.setPrice(99.99);
        System.out.println(i2);

        Invoice i3 = new Invoice("CPU0001", "CPU-Intel-Core i9-12900KF", 1, 50.00);
        i3.setQuantity(-1);
        i3.setPrice(99.99);
        System.out.println(i3);

        Invoice i4 = new Invoice("CPU0001", "CPU-Intel-Core i9-12900KF", 1, 50.00);
        i4.setQuantity(100);
        i4.setPrice(0);
        System.out.println(i4);

        Invoice i5 = new Invoice("CPU0001", "CPU-Intel-Core i9-12900KF", 1, 50.00);
        i5.setQuantity(100);
        i5.setPrice(-1);
        System.out.println(i5);
    }
}
```

**Phiên bản 2: Bản nộp HTT (chỉ nộp `class Invoice`)**
```java
class Invoice {
    private String partNumber;
    private String description;
    private int quantity;
    private double price;

    public Invoice(String partNumber, String description, int quantity, double price) {
        this.partNumber = partNumber;
        this.description = description;
        setQuantity(quantity);
        setPrice(price);
    }

    public void setPartNumber(String pn) {
        partNumber = pn;
    }

    public String getPartNumber() {
        return partNumber;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    public void setQuantity(int quantity) {
        if (quantity > 0) {
            this.quantity = quantity;
        } else {
            this.quantity = 0;
        }
    }

    public int getQuantity() {
        return quantity;
    }

    public void setPrice(double price) {
        if (price > 0.0) {
            this.price = price;
        } else {
            this.price = 0.0;
        }
    }

    public double getPrice() {
        return price;
    }

    public double getInvoiceAmount() {
        return quantity * price;
    }

    @Override
    public String toString() {
        return String.format("Part number:%s, Quantity:%d, Price:%.2f, Amount:%.2f",
                this.partNumber, this.quantity, this.price, this.getInvoiceAmount());
    }
}
```

### Bước 4: Giải thích chi tiết code
```java
public void setQuantity(int quantity) {
    if (quantity > 0) {
        this.quantity = quantity;
    } else {
        this.quantity = 0;
    }
}
```
- **Điểm mấu chốt khác Bài 5.1/5.5:** Khi đối tượng `i2` ban đầu có `quantity = 1`, gọi `i2.setQuantity(0)` thì nhánh `else` sẽ **ép `quantity` về `0`** (không giữ `1`!). Nhờ vậy `getInvoiceAmount()` trả về `0 * 99.99 = 0.00`.
- `getInvoiceAmount()` trả về `quantity * price`: vì `price` là `double`, Java tự nâng `quantity` (`int`) lên `double` rồi nhân nên không bị mất phần lẻ.

### Bước 5: Mô phỏng chương trình (Test 3)
1. `new Invoice("CPU0001", "CPU-Intel-Core i9-12900KF", 1, 50.00)` → `quantity = 1`, `price = 50.0`.
2. `i3.setQuantity(-1)` → `-1 > 0` sai → vào nhánh `else` → `quantity = 0`.
3. `i3.setPrice(99.99)` → `99.99 > 0.0` đúng → `price = 99.99`.
4. `System.out.println(i3)` → `getInvoiceAmount()` = `0 * 99.99 = 0.00` → in `Part number:CPU0001, Quantity:0, Price:99.99, Amount:0.00`.

### Bước 6: Kiểm thử, lỗi thường gặp & Luyện tập
- **Lỗi thường gặp:** Nhầm với Bài 5.5 mà quên nhánh `else` gán về `0`/`0.0`; gán trực tiếp `this.quantity = quantity;` trong constructor làm lọt số âm lúc khởi tạo; sửa mất format trong `toString()`.
- **Trường hợp biên:** `new Invoice("A", "B", -5, -10.0)` → phải ra `Quantity:0, Price:0.00, Amount:0.00`.
- **Câu hỏi kiểm tra:** (1) Vì sao `quantity * price` lại ra `double`? (2) Nếu gọi `setQuantity(10)` rồi gọi `setQuantity(-2)` thì `getQuantity()` bằng `10` hay `0`?
- **Bài biến thể:** Tạo lớp `ProductOrder` có thêm thuộc tính `discountPercent` (`0..50`), nếu ngoài khoảng thì đặt về `0.0`.

---

## Bài 5.5: Nhân viên và lương tháng

### Bước 1: Phân tích đề
- **Class cần nộp:** `Employee` (chạy thử bằng `public class EmployeeTest` lưu file `EmployeeTest.java`).
- **Thuộc tính (`private`):** `firstName` (`String`), `lastName` (`String`), `monthlySalary` (`double`).
- **Constructor:** 3 tham số `(String firstName, String lastName, double monthlySalary)`.
- **Getter / Setter:** Đủ cho 3 thuộc tính.
  - **QUY TẮC QUAN TRỌNG (khác Bài 5.4!):** Khi set `monthlySalary`, nếu tham số **không dương** (`<= 0`) thì **KHÔNG đặt lại giá trị** (giữ nguyên giá trị hiện có!).
- **Phương thức khác:** Giữ nguyên `toString()` (`"%s %s: $%.2f"`).
- **Kiến thức sử dụng:** Constructor, `this`, Getter/Setter dạng **giữ nguyên giá trị cũ**, `@Override toString()`.

### Bước 2: Xây dựng tư duy giải quyết
1. Khai báo 3 thuộc tính `private`.
2. Viết constructor 3 tham số: gán `firstName`, `lastName` và gọi `setMonthlySalary(monthlySalary)` (nếu truyền âm lúc khởi tạo thì `monthlySalary` giữ mặc định `0.0`).
3. Viết getter/setter cho `firstName`, `lastName`.
4. Viết `setMonthlySalary(double monthlySalary)`: chỉ gán khi `monthlySalary > 0.0` (KHÔNG có `else`!).
5. Viết `getMonthlySalary()` và giữ nguyên `toString()`.

### Bước 3: Code mẫu hoàn chỉnh

**Phiên bản 1: Bản chạy thử (`EmployeeTest.java`)**
```java
class Employee {
    private String firstName, lastName;
    private double monthlySalary;

    public Employee(String firstName, String lastName, double monthlySalary) {
        this.firstName = firstName;
        this.lastName = lastName;
        setMonthlySalary(monthlySalary);
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setMonthlySalary(double monthlySalary) {
        if (monthlySalary > 0.0) {
            this.monthlySalary = monthlySalary;
        }
    }

    public double getMonthlySalary() {
        return monthlySalary;
    }

    @Override
    public String toString() {
        return String.format("%s %s: $%.2f", this.firstName, this.lastName, this.monthlySalary);
    }
}

public class EmployeeTest {
    public static void main(String[] args) {
        Employee e1 = new Employee("Bill", "Gates", 5000.00);
        e1.setFirstName("Elon");
        e1.setLastName("Musk");
        e1.setMonthlySalary(99999.99);
        System.out.println(e1);

        Employee e2 = new Employee("Bill", "Gates", 5000.00);
        e2.setFirstName("Mark");
        e2.setLastName("Zuckerburg");
        e2.setMonthlySalary(0.00);
        e2.setMonthlySalary(1000000.00);
        System.out.println(e2);

        Employee e3 = new Employee("Bill", "Gates", 5000.00);
        e3.setFirstName("Jeff");
        e3.setLastName("Bezos");
        e3.setMonthlySalary(1000000.00);
        System.out.println(e3);
        e3.setMonthlySalary(-1000000.00);
        System.out.println(e3);

        Employee e4 = new Employee("Bill", "Gates", 5000.00);
        System.out.println(e4);
    }
}
```

**Phiên bản 2: Bản nộp HTT (chỉ nộp `class Employee`)**
```java
class Employee {
    private String firstName, lastName;
    private double monthlySalary;

    public Employee(String firstName, String lastName, double monthlySalary) {
        this.firstName = firstName;
        this.lastName = lastName;
        setMonthlySalary(monthlySalary);
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setMonthlySalary(double monthlySalary) {
        if (monthlySalary > 0.0) {
            this.monthlySalary = monthlySalary;
        }
    }

    public double getMonthlySalary() {
        return monthlySalary;
    }

    @Override
    public String toString() {
        return String.format("%s %s: $%.2f", this.firstName, this.lastName, this.monthlySalary);
    }
}
```

### Bước 4: Giải thích chi tiết code
| Bài | Khi truyền giá trị `<= 0` | Cách viết |
| :--- | :--- | :--- |
| **Bài 5.4 (`Invoice`)** | **Đặt về `0` / `0.0`** | Có `else { this.quantity = 0; }` |
| **Bài 5.5 (`Employee`)** | **Giữ nguyên giá trị hiện tại** | Chỉ `if (monthlySalary > 0.0)`, **không** có `else` |

- Trong `toString()`, `%s %s: $%.2f` ghép họ, tên, dấu hai chấm, khoảng trắng, ký hiệu `$` và lương làm tròn 2 chữ số thập phân.

### Bước 5: Mô phỏng chương trình (Test 3)
1. `new Employee("Bill", "Gates", 5000.00)` → `monthlySalary = 5000.00`.
2. Đổi tên thành `"Jeff"` `"Bezos"`, `setMonthlySalary(1000000.00)` → `> 0` đúng → `monthlySalary = 1000000.00`.
3. In lần 1: `Jeff Bezos: $1000000.00`.
4. `setMonthlySalary(-1000000.00)` → `> 0` sai → **bỏ qua**, giữ nguyên `1000000.00`.
5. In lần 2: vẫn `Jeff Bezos: $1000000.00`.

### Bước 6: Kiểm thử, lỗi thường gặp & Luyện tập
- **Lỗi thường gặp:** Nhầm với Bài 5.4 viết `else { this.monthlySalary = 0.0; }` → sai Test 3 ngay! Quên `this.` trong setter (`monthlySalary = monthlySalary;`).
- **Trường hợp biên:** `new Employee("A", "B", -100)` → `monthlySalary` giữ mặc định `0.0`; `setMonthlySalary(0.0)` sau khi lương là `5000.0` → giữ `5000.0`.
- **Câu hỏi kiểm tra:** (1) Điểm khác nhau lớn nhất giữa `setPrice` (Bài 5.4) và `setMonthlySalary` (Bài 5.5) là gì? (2) Nếu `new Employee("A", "B", -50)` thì `getMonthlySalary()` trả về bao nhiêu?
- **Bài biến thể:** Thêm phương thức `getYearlySalary()` trả về lương 12 tháng và `raiseSalary(double percent)` (chỉ tăng khi `percent > 0`).

---

## Bài 5.6: Ngày tháng năm – hiển thị kiểu Việt Nam

### Bước 1: Phân tích đề
- **Class cần nộp:** `Date` (chạy thử bằng `public class DateTest` lưu file `DateTest.java`).
- **Thuộc tính (`private`):** `day`, `month`, `year` (kiểu `int`).
- **Constructor:** 3 tham số `(int day, int month, int year)` — có kiểm tra hợp lệ (nếu sai không khởi tạo).
- **Getter / Setter:** Đủ cho cả 3 thuộc tính. Nếu tham số không hợp lệ → không set (giữ nguyên giá trị cũ).
  - Miền hợp lệ dùng trong đề: `1 <= day <= 31`, `1 <= month <= 12`, `year > 0`.
- **Phương thức hiển thị:** `public void displayDate()` in dạng `day/month/year`.
  - **BẪY CỰC LỚN:** Nhìn Test 2 & Test 3 trang 13: test gọi `date.displayDate(); System.out.println(); date.displayDate();` → do đó `displayDate()` phải dùng **`System.out.print(...)`** (**KHÔNG** xuống dòng)!
- **Kiến thức sử dụng:** Validation trong cả constructor & setter, `System.out.print` vs `println`.

### Bước 2: Xây dựng tư duy giải quyết
1. Khai báo 3 thuộc tính `private int day, month, year;`.
2. Trong constructor `Date(int day, int month, int year)`, gọi lại `setDay(day); setMonth(month); setYear(year);`.
3. Viết 3 setter kiểm tra từng miền hợp lệ (`1..31`, `1..12`, `> 0`) — sai thì giữ nguyên.
4. Viết 3 getter trả về `day`, `month`, `year`.
5. Viết `displayDate()` dùng `System.out.print(day + "/" + month + "/" + year);`.

### Bước 3: Code mẫu hoàn chỉnh

**Phiên bản 1: Bản chạy thử (`DateTest.java`)**
```java
class Date {
    private int day;
    private int month;
    private int year;

    public Date(int day, int month, int year) {
        setDay(day);
        setMonth(month);
        setYear(year);
    }

    public void setDay(int day) {
        if (day >= 1 && day <= 31) {
            this.day = day;
        }
    }

    public int getDay() {
        return day;
    }

    public void setMonth(int month) {
        if (month >= 1 && month <= 12) {
            this.month = month;
        }
    }

    public int getMonth() {
        return month;
    }

    public void setYear(int year) {
        if (year > 0) {
            this.year = year;
        }
    }

    public int getYear() {
        return year;
    }

    // DÙNG print (KHÔNG dùng println) vì test tự gọi System.out.println() ở ngoài
    public void displayDate() {
        System.out.print(day + "/" + month + "/" + year);
    }
}

public class DateTest {
    public static void main(String[] args) {
        System.out.println("=== TEST 1 ===");
        Date d1 = new Date(27, 7, 2024);
        d1.setDay(20);
        d1.setMonth(5);
        d1.setYear(1980);
        d1.displayDate();
        System.out.println();

        System.out.println("=== TEST 2 ===");
        Date d2 = new Date(27, 7, 2024);
        d2.displayDate();
        d2.setDay(0);
        d2.setMonth(13);
        d2.setYear(-1);
        System.out.println();
        d2.displayDate();
        System.out.println();

        System.out.println("=== TEST 3 ===");
        Date d3 = new Date(27, 7, 2024);
        d3.displayDate();
        d3.setDay(20);
        d3.setMonth(11);
        d3.setYear(1982);
        System.out.println();
        d3.displayDate();
        d3.setDay(31);
        d3.setMonth(12);
        d3.setYear(2024);
        System.out.println();
        d3.displayDate();
        System.out.println();

        System.out.println("=== TEST 4 ===");
        Date d4 = new Date(27, 7, 2024);
        d4.setYear(1999);
        d4.displayDate();
        System.out.println();

        System.out.println("=== TEST 5 ===");
        Date d5 = new Date(27, 7, 2024);
        d5.setYear(2000);
        d5.displayDate();
        System.out.println();
    }
}
```

**Phiên bản 2: Bản nộp HTT (chỉ nộp `class Date`)**
```java
class Date {
    private int day;
    private int month;
    private int year;

    public Date(int day, int month, int year) {
        setDay(day);
        setMonth(month);
        setYear(year);
    }

    public void setDay(int day) {
        if (day >= 1 && day <= 31) {
            this.day = day;
        }
    }

    public int getDay() {
        return day;
    }

    public void setMonth(int month) {
        if (month >= 1 && month <= 12) {
            this.month = month;
        }
    }

    public int getMonth() {
        return month;
    }

    public void setYear(int year) {
        if (year > 0) {
            this.year = year;
        }
    }

    public int getYear() {
        return year;
    }

    public void displayDate() {
        System.out.print(day + "/" + month + "/" + year);
    }
}
```

### Bước 4: Giải thích chi tiết code
```java
public void displayDate() {
    System.out.print(day + "/" + month + "/" + year);
}
```
- Vì có chuỗi `"/"` xen giữa, Java nối `27` + `"/"` + `7` + `"/"` + `2024` thành `"27/7/2024"` (không thêm số `0` phía trước số `7`!).
- Dùng `print` thay vì `println` để khớp với lệnh `System.out.println();` mà test đặt giữa 2 lần gọi `displayDate()`.

### Bước 5: Mô phỏng chương trình (Test 2)
1. `new Date(27, 7, 2024)` → `day = 27`, `month = 7`, `year = 2024`.
2. `d2.displayDate()` → in `27/7/2024` (con trỏ chưa xuống dòng).
3. `setDay(0)` → sai (`0 < 1`) → giữ `27`.
4. `setMonth(13)` → sai (`13 > 12`) → giữ `7`.
5. `setYear(-1)` → sai (`-1 <= 0`) → giữ `2024`.
6. `System.out.println()` → xuống dòng.
7. `d2.displayDate()` → in `27/7/2024`.

### Bước 6: Kiểm thử, lỗi thường gặp & Luyện tập
- **Lỗi thường gặp:** Dùng `System.out.println` trong `displayDate()` làm bị dư dòng trống giữa `27/7/2024` và `20/11/1982`! Dùng `printf("%02d/%02d/%d")` sẽ in `07` thay vì `7` (sai định dạng mẫu!).
- **Lưu ý đề bài:** Đề không yêu cầu xét sâu tháng 2 có 28/29 ngày hay năm nhuận (chỉ kiểm tra cơ bản như `tháng > 12`, `ngày = 0`, `năm = -1`).
- **Câu hỏi kiểm tra:** (1) Vì sao `displayDate()` không được dùng `println`? (2) Nếu gọi `date.setDay(31);` với `date` đang là `27/7/2024` thì có được chấp nhận không?
- **Bài biến thể:** Tạo lớp `Time` (`hour`: `0..23`, `minute`: `0..59`, `second`: `0..59`) và phương thức `displayTime()` in dạng `h:m:s`.

---

## Bài 5.7: Ngày tháng năm – phương thức `toString()`

### Bước 1: Phân tích đề
- **Class cần nộp:** `Date` (chạy thử bằng `public class DateTest` lưu file `DateTest.java`).
- Giống hệt Bài 5.6, **chỉ khác 1 điểm duy nhất:** thay `displayDate()` bằng ghi đè `public String toString()` **trả về** chuỗi `"day/month/year"` (không tự in ra màn hình).

### Bước 2: Xây dựng tư duy giải quyết
1. Giữ nguyên thuộc tính, constructor, getter/setter từ Bài 5.6.
2. Thay `displayDate()` bằng `@Override public String toString()` trả về `day + "/" + month + "/" + year`.
3. Chạy test bằng `System.out.println(date);`.

### Bước 3: Code mẫu hoàn chỉnh

**Phiên bản 1: Bản chạy thử (`DateTest.java`)**
```java
class Date {
    private int day;
    private int month;
    private int year;

    public Date(int day, int month, int year) {
        setDay(day);
        setMonth(month);
        setYear(year);
    }

    public void setDay(int day) {
        if (day >= 1 && day <= 31) {
            this.day = day;
        }
    }

    public int getDay() {
        return day;
    }

    public void setMonth(int month) {
        if (month >= 1 && month <= 12) {
            this.month = month;
        }
    }

    public int getMonth() {
        return month;
    }

    public void setYear(int year) {
        if (year > 0) {
            this.year = year;
        }
    }

    public int getYear() {
        return year;
    }

    @Override
    public String toString() {
        return day + "/" + month + "/" + year;
    }
}

public class DateTest {
    public static void main(String[] args) {
        System.out.println("=== TEST 1 ===");
        Date d1 = new Date(27, 7, 2024);
        d1.setDay(20);
        d1.setMonth(5);
        d1.setYear(1980);
        System.out.println(d1);

        System.out.println("=== TEST 2 ===");
        Date d2 = new Date(27, 7, 2024);
        System.out.println(d2);
        d2.setDay(0);
        d2.setMonth(13);
        d2.setYear(-1);
        System.out.println(d2);

        System.out.println("=== TEST 3 ===");
        Date d3 = new Date(27, 7, 2024);
        System.out.println(d3);
        d3.setDay(20);
        d3.setMonth(11);
        d3.setYear(1982);
        System.out.println(d3);
        d3.setDay(31);
        d3.setMonth(12);
        d3.setYear(2024);
        System.out.println(d3);

        System.out.println("=== TEST 4 ===");
        Date d4 = new Date(27, 7, 2024);
        d4.setYear(1999);
        System.out.println(d4);

        System.out.println("=== TEST 5 ===");
        Date d5 = new Date(27, 7, 2024);
        d5.setYear(2000);
        System.out.println(d5);
    }
}
```

**Phiên bản 2: Bản nộp HTT (chỉ nộp `class Date`)**
```java
class Date {
    private int day;
    private int month;
    private int year;

    public Date(int day, int month, int year) {
        setDay(day);
        setMonth(month);
        setYear(year);
    }

    public void setDay(int day) {
        if (day >= 1 && day <= 31) {
            this.day = day;
        }
    }

    public int getDay() {
        return day;
    }

    public void setMonth(int month) {
        if (month >= 1 && month <= 12) {
            this.month = month;
        }
    }

    public int getMonth() {
        return month;
    }

    public void setYear(int year) {
        if (year > 0) {
            this.year = year;
        }
    }

    public int getYear() {
        return year;
    }

    @Override
    public String toString() {
        return day + "/" + month + "/" + year;
    }
}
```

### Bước 4: Giải thích chi tiết code
- **`displayDate()` (Bài 5.6)** trả về `void` và tự in ra màn hình.
- **`toString()` (Bài 5.7)** trả về `String` để bất cứ ai (`System.out.println(date)`, `String s = "Ngay: " + date;`) đều dùng lại được. Bắt buộc ghi chữ **`public`** ở trước `String toString()`.

### Bước 5: Mô phỏng chương trình (Test 3)
1. `new Date(27, 7, 2024)` → in `27/7/2024`.
2. Đổi thành `20, 11, 1982` → `System.out.println(d3)` tự gọi `d3.toString()` → trả `"20/11/1982"` rồi in.
3. Đổi thành `31, 12, 2024` → trả `"31/12/2024"` rồi in.

### Bước 6: Kiểm thử, lỗi thường gặp & Luyện tập
- **Lỗi thường gặp:** Viết `String toString()` thiếu `public` → lỗi biên dịch; gõ nhầm `tostring()`; in luôn bằng `System.out.println` bên trong `toString()`.
- **Câu hỏi kiểm tra:** (1) `toString()` có lợi gì hơn so với `displayDate()`? (2) Điều gì xảy ra nếu bỏ chữ `public` trước `String toString()`?
- **Bài biến thể:** Đổi `displayTime()` ở bài `Time` thành `@Override public String toString()`.

---

## Bài 5.8: Tên trường dùng chung cho mọi sinh viên

> **Giải thích OOP lần đầu gặp — `static` trong Class:**
> - Thuộc tính **không `static`** (như `id`, `name`): mỗi đối tượng `Student` có **1 bản riêng**.
> - Thuộc tính **`static`** (như `college`): chỉ có **1 bản duy nhất dùng chung cho cả class `Student`** — mọi sinh viên cùng trỏ tới 1 ô nhớ `college` đó!
> - Phương thức **`static`** (như `changeCollege`): gọi thẳng qua **tên class** `Student.changeCollege("FTU");`. Bên trong phương thức `static` **không dùng được `this`**.

### Bước 1: Phân tích đề
- **Class cần nộp:** `Student` (chạy thử bằng `public class StudentTest` lưu file `StudentTest.java` — *lưu ý comment trong bảng Test ghi nhầm `SinhVienTest`*).
- **Code đề đã cho:** giữ nguyên toàn bộ thuộc tính, 2 constructor (có gọi nhau bằng `this(myId, myName);`), `toString()`, `sayHi()`, `setGrade(...)`.
- **Phần cần thêm:**
  1. Thuộc tính dùng chung: `static String college = "VIMARU";`
  2. Phương thức dùng chung: `static void changeCollege(String newCollege) { college = newCollege; }`
- **Input / Output:** Nhập 1 từ tên trường mới bằng `Scanner.next()` (vd `FTU`, `NEU`, `HUST`, `Standford`, `UCLA`).

### Bước 2: Xây dựng tư duy giải quyết
1. Giữ nguyên code lớp `Student` đề cho.
2. Thêm `static String college = "VIMARU";` vào trong lớp `Student`.
3. Thêm `static void changeCollege(String newCollege)` gán `college = newCollege;`.
4. Chạy `StudentTest` để thấy khi gọi `Student.changeCollege(newCollege)`, cả `s1` lẫn `s2` đều tự động đổi trường theo.

### Bước 3: Code mẫu hoàn chỉnh

**Phiên bản 1: Bản chạy thử (`StudentTest.java`)**
```java
class Student {
    int id;
    String name;
    boolean sex = true;
    String email;
    float[] grades = new float[8];

    // Thuộc tính static: dùng chung cho mọi đối tượng Student
    static String college = "VIMARU";

    Student(int myId, String myName) {
        id = myId;
        name = myName;
    }

    Student(int myId, String myName, boolean mySex, String myEmail) {
        this(myId, myName);
        sex = mySex;
        email = myEmail;
    }

    // Phương thức static: đổi tên trường chung cho cả lớp
    static void changeCollege(String newCollege) {
        college = newCollege;
    }

    @Override
    public String toString() {
        return String.format("Student(%d, %s, %b, %s, %s)", id, name, sex, email, college);
    }

    void sayHi() {
        System.out.println("Hi, my name is " + name);
    }

    void setGrade(int term, float grade) {
        if (term >= 0 && term <= 7 && grade >= 0.0 && grade <= 4.0) {
            grades[term] = grade;
        }
    }
}

public class StudentTest {
    public static void main(String[] args) {
        Student s1 = new Student(12345, "Thuong");
        Student s2 = new Student(67890, "Phuong", false, "phuong67890@st.vimaru.edu.vn");
        System.out.println(s1);
        System.out.println(s2);
        java.util.Scanner input = new java.util.Scanner(System.in);
        String newCollege = input.next();
        input.close();
        Student.changeCollege(newCollege);
        System.out.println(s1);
        System.out.print(s2);
    }
}
```

**Phiên bản 2: Bản nộp HTT (chỉ nộp `class Student`)**
```java
class Student {
    int id;
    String name;
    boolean sex = true;
    String email;
    float[] grades = new float[8];

    static String college = "VIMARU";

    Student(int myId, String myName) {
        id = myId;
        name = myName;
    }

    Student(int myId, String myName, boolean mySex, String myEmail) {
        this(myId, myName);
        sex = mySex;
        email = myEmail;
    }

    static void changeCollege(String newCollege) {
        college = newCollege;
    }

    @Override
    public String toString() {
        return String.format("Student(%d, %s, %b, %s, %s)", id, name, sex, email, college);
    }

    void sayHi() {
        System.out.println("Hi, my name is " + name);
    }

    void setGrade(int term, float grade) {
        if (term >= 0 && term <= 7 && grade >= 0.0 && grade <= 4.0) {
            grades[term] = grade;
        }
    }
}
```

### Bước 4: Giải thích chi tiết code
```java
static String college = "VIMARU";

static void changeCollege(String newCollege) {
    college = newCollege;
}
```
- Ban đầu `s1` và `s2` đều không tự tạo biến `college` riêng mà cùng đọc biến `college` của lớp → `"VIMARU"`.
- Khi `Student.changeCollege("FTU")` chạy, ô nhớ chung đổi thành `"FTU"`.
- Chú ý thêm `this(myId, myName);` trong constructor 4 tham số của đề: nó gọi lại constructor 2 tham số để không viết lặp lại `id = myId; name = myName;`.

### Bước 5: Mô phỏng chương trình (Input: `FTU`)
1. `s1 = new Student(12345, "Thuong")` → `sex` giữ mặc định `true`, `email` là `null`.
2. `s2 = new Student(67890, "Phuong", false, "phuong67890@st.vimaru.edu.vn")`.
3. In lần 1:
   - `Student(12345, Thuong, true, null, VIMARU)`
   - `Student(67890, Phuong, false, phuong67890@st.vimaru.edu.vn, VIMARU)`
4. Đọc `newCollege = "FTU"`, gọi `Student.changeCollege("FTU")`.
5. In lần 2: cả `s1` và `s2` đều in `FTU` ở cuối!

### Bước 6: Kiểm thử, lỗi thường gặp & Luyện tập
- **Lỗi biên dịch:** Quên chữ `static` ở `college` (báo lỗi trong phương thức `static`) hoặc quên `static` ở `changeCollege` (lỗi khi gọi `Student.changeCollege(...)`); viết `this.college = newCollege;` trong phương thức `static`.
- **Lỗi nhỏ:** Ở `StudentTest` dòng cuối dùng `System.out.print(s2)` (theo đúng code mẫu trong đề).
- **Câu hỏi kiểm tra:** (1) Vì sao `Student.changeCollege("NEU")` đổi được cả `s1` lẫn `s2` mà không cần gọi trên từng đối tượng? (2) `s1` có `email` bằng gì và vì sao?
- **Bài biến thể:** Thêm `static int count = 0;` và tăng `count++` mỗi khi tạo một `Student` mới để đếm tổng số sinh viên đã tạo.

---

## Bài 5.9: Đọc danh sách sinh viên vào mảng `Student[]`

> **Giải thích kiến thức mới — Mảng đối tượng & Tách chuỗi bằng `\t`:**
> - **`Student[] arr = new Student[n];`** mới chỉ tạo ra một cái kệ gồm `n` ngăn trống (`null`). Bạn **bắt buộc** phải tạo từng đối tượng bằng `new Student(...)` rồi cất vào `arr[i]`!
> - **`line.split("\t")`**: cắt 1 dòng dữ liệu tại mỗi ký tự **Tab (`\t`)** thành mảng các chuỗi `tokens[]`. (Dùng `\t` thay vì dấu cách `" "` để giữ nguyên họ tên có dấu cách như `"Le Van Quang"`!)
> - **`Integer.parseInt(sc.nextLine())`**: đọc cả dòng số `n` rồi đổi sang `int`, giúp **tránh lỗi trôi dòng** của `sc.nextInt()`.

### Bước 1: Phân tích đề
- **File nộp:** Hoàn thiện các chỗ dấu `?` trong `StudentTest.java` (gồm `class Student` giữ nguyên và `public class StudentTest`).
- **Input Format:**
  - Dòng 1: số nguyên `n` (`n >= 1`).
  - `n` dòng tiếp theo: `id<TAB>name<TAB>isMale<TAB>email`.
- **Output Format:** `n` dòng dạng `Student(<id>, <name>, <isMale>, <email>)`.
- **Kiến thức sử dụng:** Mảng đối tượng `Student[]`, `Scanner`, `split("\t")`, `Integer.parseInt`, `Boolean.parseBoolean`.

### Bước 2: Xây dựng tư duy giải quyết
1. Tạo `Scanner sc = new Scanner(System.in);`.
2. Đọc dòng đầu tiên, đổi sang `int n = Integer.parseInt(sc.nextLine());`.
3. Khai báo mảng `Student[] arr = new Student[n];`.
4. Lặp `i` từ `0` đến `n - 1`: đọc cả dòng, tách `tokens = line.split("\t")`, chuyển kiểu 4 cột `tokens[0..3]`, tạo `Student s1 = new Student(id, name, isMale, email);`, gán `arr[i] = s1;`.
5. Lặp `i` từ `0` đến `arr.length - 1`, in `System.out.println(arr[i]);`.

### Bước 3: Code mẫu hoàn chỉnh

**Bản chạy thử & nộp HTT (`StudentTest.java`)**
*(Bài này đề yêu cầu copy chương trình điền vào dấu `?` rồi nộp lên HTT.)*
```java
import java.util.Scanner;

class Student {
    private int id;
    private String name;
    private boolean isMale;
    private String email;
    private float[] grades = new float[8];

    Student(int id, String name, boolean isMale, String email) {
        this.id = id;
        this.name = name;
        this.isMale = isMale;
        this.email = email;
    }

    @Override
    public String toString() {
        return String.format("Student(%d, %s, %b, %s)", id, name, isMale, email);
    }
}

public class StudentTest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine();
        int n = Integer.parseInt(line);
        Student[] arr = new Student[n];

        for (int i = 0; i < n; i++) {
            line = sc.nextLine();
            String[] tokens = line.split("\t");
            int id = Integer.parseInt(tokens[0]);
            String name = tokens[1];
            boolean isMale = Boolean.parseBoolean(tokens[2]);
            String email = tokens[3];
            Student s1 = new Student(id, name, isMale, email);
            arr[i] = s1;
        }

        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
        sc.close();
    }
}
```

### Bước 4: Giải thích chi tiết code
```java
String[] tokens = line.split("\t");
int id = Integer.parseInt(tokens[0]);
String name = tokens[1];
boolean isMale = Boolean.parseBoolean(tokens[2]);
String email = tokens[3];
```
- Với dòng `"23456\tVo Van Thuong\ttrue\tthuong23456@st.vimaru.edu.vn"`:
  - `tokens[0]` = `"23456"` → `parseInt` ra `23456` (`int`).
  - `tokens[1]` = `"Vo Van Thuong"` (giữ nguyên dấu cách!).
  - `tokens[2]` = `"true"` → `parseBoolean` ra `true` (`boolean`).
  - `tokens[3]` = `"thuong23456@st.vimaru.edu.vn"`.
- `arr[i] = s1;` cất đối tượng vừa tạo vào đúng ngăn thứ `i`.

### Bước 5: Mô phỏng chương trình (Test #2)
- Input:
  ```text
  2
  11111	Le Van Quang	true	quang11111@st.vimaru.edu.vn
  22222	Nguyen Van Duong	true	duong22222@st.vimaru.edu.vn
  ```
1. `n = 2`, tạo mảng `arr` độ dài `2` (`[null, null]`).
2. `i = 0`: tách dòng 1 → `arr[0] = Student(11111, "Le Van Quang", true, "quang11111@st.vimaru.edu.vn")`.
3. `i = 1`: tách dòng 2 → `arr[1] = Student(22222, "Nguyen Van Duong", true, "duong22222@st.vimaru.edu.vn")`.
4. Vòng lặp in:
   - `Student(11111, Le Van Quang, true, quang11111@st.vimaru.edu.vn)`
   - `Student(22222, Nguyen Van Duong, true, duong22222@st.vimaru.edu.vn)`

### Bước 6: Kiểm thử, lỗi thường gặp & Luyện tập
- **Lỗi thường gặp:** Tách nhầm bằng `" "` thay vì `"\t"` (bị vỡ cột và lỗi `NumberFormatException`); dùng `sc.nextInt()` ở dòng 1 gây trôi dòng; quên `arr[i] = s1;` khiến khi in ra toàn `null`.
- **Trường hợp biên:** Nếu file test có dấu cách thừa quanh `n` (vd `"2 "`), có thể viết `Integer.parseInt(line.trim())`.
- **Câu hỏi kiểm tra:** (1) Vì sao dùng `split("\t")` mà không dùng `split(" ")`? (2) Sau dòng `Student[] arr = new Student[n];`, giá trị ban đầu của `arr[0]` là gì?
- **Bài biến thể:** Đếm xem có bao nhiêu sinh viên có `isMale == false` và in ra sau khi hiển thị danh sách.

---

## Bài 5.10: Mảng `Student[]` với phương thức `inputData()`

### Bước 1: Phân tích đề
- **Class cần nộp / hoàn thiện:** `Student` và `StudentTest` (điền 2 phương thức `toString()` và `inputData(Scanner sc)` trong `Student`).
- **Điểm mới so với Bài 5.9:**
  1. Đưa logic đọc 1 dòng dữ liệu vào bên trong phương thức `inputData(Scanner sc)` của `Student` (dùng tham số `sc` truyền vào, **KHÔNG** tạo `new Scanner(System.in)` mới bên trong!).
  2. Trong `toString()`, giới tính in ra **`"Nam"`** (nếu `isMale == true`) hoặc **`"Nu"`** (không dấu, nếu `isMale == false`).
- **Output mẫu:** `Student(23456, Vo Van Thuong, Nam, thuong23456@st.vimaru.edu.vn)`.

### Bước 2: Xây dựng tư duy giải quyết
1. Trong `toString()`: dùng toán tử 3 ngôi `String gender = isMale ? "Nam" : "Nu";` rồi `return String.format("Student(%d, %s, %s, %s)", id, name, gender, email);`.
2. Trong `inputData(Scanner sc)`: đọc 1 dòng từ `sc.nextLine()`, tách `line.split("\t")`, ép kiểu và gán thẳng vào `this.id`, `this.name`, `this.isMale`, `this.email`.
3. Giữ nguyên `StudentTest` đề đã cho.

### Bước 3: Code mẫu hoàn chỉnh

**Bản chạy thử & nộp HTT (`StudentTest.java`)**
```java
import java.util.Scanner;

class Student {
    private int id;
    private String name;
    private boolean isMale;
    private String email;
    private float[] grades = new float[8];

    Student() {
        this.id = 0;
        this.name = "";
        this.isMale = false;
        this.email = "";
    }

    Student(int id, String name, boolean isMale, String email) {
        this.id = id;
        this.name = name;
        this.isMale = isMale;
        this.email = email;
    }

    @Override
    public String toString() {
        String gender = isMale ? "Nam" : "Nu";
        return String.format("Student(%d, %s, %s, %s)", id, name, gender, email);
    }

    void inputData(Scanner sc) {
        String line = sc.nextLine();
        String[] tokens = line.split("\t");
        this.id = Integer.parseInt(tokens[0]);
        this.name = tokens[1];
        this.isMale = Boolean.parseBoolean(tokens[2]);
        this.email = tokens[3];
    }
}

public class StudentTest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine();
        int n = Integer.parseInt(line);
        Student[] arr = new Student[n];

        for (int i = 0; i < n; i++) {
            Student s = new Student();
            s.inputData(sc);
            arr[i] = s;
        }

        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
        sc.close();
    }
}
```

### Bước 4: Giải thích chi tiết code
```java
String gender = isMale ? "Nam" : "Nu";
return String.format("Student(%d, %s, %s, %s)", id, name, gender, email);
```
- Thay `%b` (ở Bài 5.9) bằng **`%s`** vì giờ ta in chuỗi `"Nam"` / `"Nu"` chứ không in `true`/`false`!
- Trong `inputData(Scanner sc)`: truyền chung 1 đối tượng `sc` từ `main` vào giúp tất cả các lượt đọc đều dùng chung 1 bộ đệm `stdin` (tránh mất dữ liệu khi hệ thống HTT chấm tự động).

### Bước 5: Mô phỏng chương trình (Test #2)
1. `n = 2`.
2. `i = 0`: `s = new Student()` → toàn giá trị mặc định. `s.inputData(sc)` đọc `"11111\tLe Van Quang\ttrue\tquang11111@st.vimaru.edu.vn"` → gán vào `s`.
3. `i = 1`: `s.inputData(sc)` đọc `"22222\tNguyen Thi Duong\tfalse\tduong22222@st.vimaru.edu.vn"` → gán vào `s`.
4. In ra:
   - `Student(11111, Le Van Quang, Nam, quang11111@st.vimaru.edu.vn)`
   - `Student(22222, Nguyen Thi Duong, Nu, duong22222@st.vimaru.edu.vn)`

### Bước 6: Kiểm thử, lỗi thường gặp & Luyện tập
- **Lỗi thường gặp:** In `"Nữ"` có dấu thay vì `"Nu"`; quên đổi `%b` thành `%s`; tạo `new Scanner(System.in)` mới trong `inputData` rồi đóng `close()` làm hỏng lượt đọc tiếp theo!
- **Câu hỏi kiểm tra:** (1) Vì sao không tạo `new Scanner(System.in)` bên trong `inputData`? (2) Nếu `isMale == false`, `isMale ? "Nam" : "Nu"` trả về gì?
- **Bài biến thể:** Đọc thêm 1 cột `gpa` (`double`) ở cuối dòng và in thêm `GPA: %.2f`.

---

## Bài 6.1: Hình chữ nhật và hình vuông

> **Giải thích OOP lần đầu gặp — Kế thừa (Inheritance), `extends`, `protected`, `super` và `@Override`:**
> - **Kế thừa giải quyết gì?** Hình vuông (`Square`) bản chất **là một** hình chữ nhật (`Rectangle`) đặc biệt có 2 cạnh bằng nhau. Thay vì viết lại `length`, `width`, `area()`, `Square` chỉ cần `extends Rectangle` để **thừa hưởng** lại hết!
> - **`protected` (`#` trong UML):** Lớp con (`Square`) truy cập trực tiếp được `length`, `width` của lớp cha (`Rectangle`), trong khi vẫn hạn chế truy cập tùy tiện từ bên ngoài.
> - **`super(side, side);`:** Gọi **constructor của lớp cha** để khởi tạo `length = side` và `width = side`. **Bắt buộc đứng ở dòng đầu tiên** trong constructor của lớp con!
> - **`@Override`:** Lớp con ghi đè lại `toString()` để in `"Square(3)"` thay vì `"Rectangle(3, 3)"`.

> **CẢNH BÁO QUAN TRỌNG:** `Rectangle` ở Bài **6.1** (và 6.3, 6.4) dùng thuộc tính **`protected int`** và phương thức **`area()`** — **KHÁC HOÀN TOÀN** `double` và `getArea()` ở Bài 5.1/5.2!

### Bước 1: Phân tích đề
- **Lớp cha `Rectangle`:**
  - Thuộc tính: `protected int length;`, `protected int width;`
  - Constructor: `public Rectangle(int length, int width)`
  - Phương thức: `public int getLength()`, `public int getWidth()`, `public int area()`, `@Override public String toString()` → `"Rectangle(" + length + ", " + width + ")"` (có dấu cách sau dấu phẩy!).
- **Lớp con `Square extends Rectangle`:**
  - Thuộc tính riêng: `private double diagonal;`
  - Constructor: `public Square(int side)` → gọi `super(side, side);` và gán `this.diagonal = side * 1.4142;`
  - Phương thức riêng: `public int getSide()` trả về `length` (hoặc `super.getLength()`).
  - Ghi đè: `@Override public String toString()` → `"Square(" + length + ")"`.
- **Import:** `java.util.List;` và `java.util.ArrayList;` (để chạy Test 2).
- **Nộp HTT:** Chỉ nộp **2 lớp `Rectangle` và `Square`** (không nộp `Main`).

### Bước 2: Xây dựng tư duy giải quyết
1. Viết `class Rectangle` đúng theo sơ đồ UML trang 23.
2. Viết `class Square extends Rectangle`, nhớ `super(side, side);` ở dòng đầu constructor.
3. Không cần viết lại `area()` trong `Square` vì `length * width` kế thừa từ `Rectangle` đã tự bằng `side * side`!
4. Ghi đè `toString()` ở cả 2 lớp đúng định dạng.

### Bước 3: Code mẫu hoàn chỉnh

**Phiên bản 1: Bản chạy thử (`Main.java`)**
```java
import java.util.List;
import java.util.ArrayList;

class Rectangle {
    protected int length;
    protected int width;

    public Rectangle(int length, int width) {
        this.length = length;
        this.width = width;
    }

    public int getLength() {
        return length;
    }

    public int getWidth() {
        return width;
    }

    public int area() {
        return length * width;
    }

    @Override
    public String toString() {
        return "Rectangle(" + length + ", " + width + ")";
    }
}

class Square extends Rectangle {
    private double diagonal;

    public Square(int side) {
        super(side, side);
        this.diagonal = side * 1.4142;
    }

    public int getSide() {
        return length;
    }

    @Override
    public String toString() {
        return "Square(" + length + ")";
    }
}

public class Main {
    public static void main(String[] args) {
        System.out.println("=== TEST 1 ===");
        Rectangle r1 = new Rectangle(1, 3);
        System.out.println("Rectangle r1 = new Rectangle(1, 3);");
        System.out.println("  " + r1);
        System.out.println("  area = " + r1.area());
        Rectangle r2 = new Rectangle(2, 4);
        System.out.println("Rectangle r2 = new Rectangle(2, 4);");
        System.out.println("  " + r2);
        System.out.println("  area = " + r2.area());
        Square s1 = new Square(0);
        System.out.println("Square s1 = new Square(0);");
        System.out.println("  " + s1);
        System.out.println("  area = " + s1.area());
        Square s2 = new Square(5);
        System.out.println("Square s2 = new Square(5);");
        System.out.println("  " + s2);
        System.out.println("  area = " + s2.area());

        System.out.println("=== TEST 2 ===");
        List<Object> list = new ArrayList<Object>();
        Rectangle r = new Rectangle(2, 3);
        list.add(r);
        Square s = new Square(5);
        list.add(s);
        r = new Rectangle(4, 10);
        list.add(r);
        s = new Square(8);
        list.add(s);
        list.add(new Rectangle(1, 5));
        list.add(new Square(6));
        for (Object obj : list) {
            System.out.println(obj);
        }
    }
}
```

**Phiên bản 2: Bản nộp HTT (chỉ nộp `Rectangle` và `Square`)**
```java
class Rectangle {
    protected int length;
    protected int width;

    public Rectangle(int length, int width) {
        this.length = length;
        this.width = width;
    }

    public int getLength() {
        return length;
    }

    public int getWidth() {
        return width;
    }

    public int area() {
        return length * width;
    }

    @Override
    public String toString() {
        return "Rectangle(" + length + ", " + width + ")";
    }
}

class Square extends Rectangle {
    private double diagonal;

    public Square(int side) {
        super(side, side);
        this.diagonal = side * 1.4142;
    }

    public int getSide() {
        return length;
    }

    @Override
    public String toString() {
        return "Square(" + length + ")";
    }
}
```

### Bước 4: Giải thích chi tiết code
```java
public Square(int side) {
    super(side, side);
    this.diagonal = side * 1.4142;
}
```
- `super(side, side)` chạy constructor `Rectangle(int length, int width)` để đặt `length = 5`, `width = 5` (khi tạo `new Square(5)`).
- Sau đó mới gán `this.diagonal = 5 * 1.4142 = 7.071`.
- Nhờ `length` là `protected`, `Square.getSide()` và `Square.toString()` đọc thẳng `length` được!
- Trong Test 2, dù `list` mang kiểu `List<Object>`, khi gọi `System.out.println(obj)`, Java tự gọi đúng `Rectangle.toString()` hoặc `Square.toString()` của từng phần tử thật.

### Bước 5: Mô phỏng chương trình (`Square s2 = new Square(5)`)
1. Gọi `Square(5)` → nhảy vào `super(5, 5)` → gán `length = 5`, `width = 5`.
2. Quay lại `Square(5)` → gán `diagonal = 5 * 1.4142 = 7.071`.
3. `System.out.println("  " + s2)` → gọi `Square.toString()` → `"Square(5)"`.
4. `s2.area()` → dùng `area()` kế thừa từ `Rectangle` → `5 * 5 = 25`.

### Bước 6: Kiểm thử, lỗi thường gặp & Luyện tập
- **Lỗi biên dịch:** Quên `super(side, side);` (vì `Rectangle` không có constructor rỗng!); đặt `super(...)` ở dòng 2; quên `import java.util.List; import java.util.ArrayList;`.
- **Lỗi logic:** Thiếu khoảng trắng sau dấu phẩy `"Rectangle(" + length + "," + width + ")"` (sai mẫu `"Rectangle(2, 4)"`!).
- **Câu hỏi kiểm tra:** (1) Vì sao lớp `Square` không cần viết lại hàm `area()`? (2) Nếu đổi `protected int length` thành `private int length` thì dòng nào trong `Square` sẽ báo lỗi?
- **Bài biến thể:** Thêm phương thức `public double getDiagonal()` trong `Square` và `public int perimeter()` trong `Rectangle`.

---

## Bài 6.2: Hình (`Shape`), hình tròn và hình chữ nhật

### Bước 1: Phân tích đề
- **Lớp cha `Shape`:**
  - `private String color;` (*để `private`, nên lớp con phải dùng `super.getColor()` hoặc `getColor()`!*)
  - Constructor: `public Shape(String color)`
  - Phương thức: `public String getColor()`, `public void setColor(String color)`, `public void draw()` in `"I'm a " + this.getColor() + " shape."` (xuống dòng).
  - *(Lưu ý: Sơ đồ UML trang 25 thiếu dòng `+draw(): void` ở hộp `Shape`, nhưng mô tả chữ yêu cầu rõ `Shape` có `draw()`.)*
- **Lớp con `Circle extends Shape`:**
  - `public Circle(String color)` gọi `super(color);`
  - `@Override public void draw()` in `"I'm a " + super.getColor() + " circle."` (xuống dòng).
- **Lớp con `Rectangle2 extends Shape`:** *(chú ý số `2` ở tên lớp!)*
  - `public Rectangle2(String color)` gọi `super(color);`
  - `@Override public void draw()` in `"I'm a " + super.getColor() + " rectangle."` (xuống dòng).
- **Nộp HTT:** Chỉ nộp **3 lớp `Shape`, `Circle`, `Rectangle2`**.

### Bước 2: Xây dựng tư duy giải quyết
1. Cài đặt `Shape` với thuộc tính `private String color`, constructor, getter/setter và `draw()`.
2. Cài đặt `Circle extends Shape`, gọi `super(color)` và ghi đè `draw()`.
3. Cài đặt `Rectangle2 extends Shape`, gọi `super(color)` và ghi đè `draw()`.
4. Kiểm thử bằng cả 2 Test trong đề (gồm cả `List<Shape>`).

### Bước 3: Code mẫu hoàn chỉnh

**Phiên bản 1: Bản chạy thử (`Main.java`)**
```java
import java.util.List;
import java.util.ArrayList;

class Shape {
    private String color;

    public Shape(String color) {
        this.color = color;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void draw() {
        System.out.println("I'm a " + this.getColor() + " shape.");
    }
}

class Circle extends Shape {
    public Circle(String color) {
        super(color);
    }

    @Override
    public void draw() {
        System.out.println("I'm a " + super.getColor() + " circle.");
    }
}

class Rectangle2 extends Shape {
    public Rectangle2(String color) {
        super(color);
    }

    @Override
    public void draw() {
        System.out.println("I'm a " + super.getColor() + " rectangle.");
    }
}

public class Main {
    public static void main(String[] args) {
        System.out.println("=== TEST 1 ===");
        Shape s = new Shape("red");
        System.out.println("Shape s = new Shape(\"red\");");
        s.draw();
        Circle c = new Circle("blue");
        System.out.println("Circle s1 = new Circle(\"blue\");");
        c.draw();
        Rectangle2 r = new Rectangle2("white");
        System.out.println("Rectangle2 r = new Rectangle2(\"white\");");
        r.draw();

        System.out.println("=== TEST 2 ===");
        List<Shape> shapes = new ArrayList<Shape>();
        shapes.add(new Shape("blue"));
        shapes.add(new Shape("black"));
        shapes.add(new Circle("green"));
        shapes.add(new Circle("grey"));
        shapes.add(new Rectangle2("yellow"));
        shapes.add(new Rectangle2("pink"));
        for (Shape aShape : shapes) {
            aShape.draw();
        }
    }
}
```

**Phiên bản 2: Bản nộp HTT (chỉ nộp `Shape`, `Circle`, `Rectangle2`)**
```java
class Shape {
    private String color;

    public Shape(String color) {
        this.color = color;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void draw() {
        System.out.println("I'm a " + this.getColor() + " shape.");
    }
}

class Circle extends Shape {
    public Circle(String color) {
        super(color);
    }

    @Override
    public void draw() {
        System.out.println("I'm a " + super.getColor() + " circle.");
    }
}

class Rectangle2 extends Shape {
    public Rectangle2(String color) {
        super(color);
    }

    @Override
    public void draw() {
        System.out.println("I'm a " + super.getColor() + " rectangle.");
    }
}
```

### Bước 4: Giải thích chi tiết code
- Vì `color` ở `Shape` là **`private`**, nên trong `Circle` và `Rectangle2` **không** viết được `this.color` mà phải gọi `super.getColor()` (đọc thông qua phương thức `public` của lớp cha).
- Chú ý chính xác từng ký tự câu in: `"I'm a "` (có nháy đơn `'`, có dấu cách sau `a`), `" shape."` / `" circle."` / `" rectangle."` (có dấu cách trước tên hình và dấu chấm `.` cuối câu).

### Bước 5: Mô phỏng chương trình (Test 2)
- Danh sách `shapes` mang kiểu `List<Shape>` chứa 6 đối tượng thuộc 3 lớp khác nhau (`Shape`, `Circle`, `Rectangle2`).
- Khi vòng lặp `for (Shape aShape : shapes)` gọi `aShape.draw()`:
  - Phần tử 1, 2 (`Shape`) → in `I'm a blue shape.`, `I'm a black shape.`.
  - Phần tử 3, 4 (`Circle`) → in `I'm a green circle.`, `I'm a grey circle.`.
  - Phần tử 5, 6 (`Rectangle2`) → in `I'm a yellow rectangle.`, `I'm a pink rectangle.`.

### Bước 6: Kiểm thử, lỗi thường gặp & Luyện tập
- **Lỗi thường gặp:** Đặt nhầm tên `Rectangle` thay vì `Rectangle2`; truy cập trực tiếp `this.color` trong lớp con; dùng `print` thay vì `println`; thiếu dấu chấm `.` cuối câu.
- **Câu hỏi kiểm tra:** (1) Vì sao trong `Circle` phải dùng `super.getColor()` thay vì `color`? (2) Trong Test 2, biến `aShape` có kiểu `Shape` nhưng vì sao khi gọi `aShape.draw()` lại in ra `"circle."`?
- **Bài biến thể:** Thêm lớp con `Triangle extends Shape` có `draw()` in `"I'm a " + super.getColor() + " triangle."`.

---

## Bài 6.3: Danh sách hình chữ nhật/hình vuông – in toàn bộ

> **Giải thích OOP lần đầu gặp — Đa hình (Polymorphism) & `ArrayList` / `List`:**
> - **Đa hình khác gì kế thừa?** Kế thừa (`extends`) là quan hệ *tổ chức code* (`Square` thừa hưởng từ `Rectangle`). Đa hình là *hành vi lúc chạy*: một biến kiểu cha (`Rectangle r`) hoặc danh sách kiểu cha (`List<Rectangle>`) có thể giữ cả đối tượng `Square` lẫn `Rectangle`, và khi gọi `System.out.println(obj)` Java tự chọn đúng `toString()` của đối tượng thật!
> - **Vì sao lưu được `Square` vào `List<Rectangle>`?** Vì `Square` **là một** `Rectangle` (upcasting tự động, luôn an toàn).
> - **`ArrayList` khác mảng thường thế nào?** Mảng `Rectangle[]` cố định kích thước ngay lúc tạo. `ArrayList<Rectangle>` **tự co giãn** khi gọi `.add(...)`, lấy phần tử bằng `.get(i)`, đếm bằng `.size()`.

### Bước 1: Phân tích đề
- **Các lớp cần có:** `Rectangle`, `Square` (giống hệt Bài 6.1 — kiểu **`int`**!) và `public class Main`.
- **Import:** `java.util.List;`, `java.util.ArrayList;`, `java.util.Scanner;`.
- **Input Format:** Dòng 1 là `n` (`n > 0`); `n` dòng tiếp theo mỗi dòng gồm 2 số nguyên dương `l w` cách nhau dấu cách.
- **Logic:** Nếu `l == w` → tạo `new Square(l)`, ngược lại → tạo `new Rectangle(l, w)`. Thêm vào `List<Rectangle> list`.
- **Output Format:** Duyệt `list` và in từng đối tượng bằng `System.out.println(obj);`.

### Bước 2: Xây dựng tư duy giải quyết
1. Tái sử dụng `Rectangle` và `Square` của Bài 6.1.
2. Trong `main`, tạo `List<Rectangle> list = new ArrayList<Rectangle>();` và `Scanner sc = new Scanner(System.in);`.
3. Đọc `n = sc.nextInt();`.
4. Lặp `n` lần: đọc `l = sc.nextInt(); w = sc.nextInt();`; nếu `l == w` thì `r = new Square(l);` else `r = new Rectangle(l, w);`; thêm `list.add(r);`.
5. Duyệt `for (Rectangle obj : list)` và `System.out.println(obj);`.

### Bước 3: Code mẫu hoàn chỉnh

**Bản chạy thử & nộp HTT (`Main.java`)**
```java
import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;

class Rectangle {
    protected int length;
    protected int width;

    public Rectangle(int length, int width) {
        this.length = length;
        this.width = width;
    }

    public int getLength() {
        return length;
    }

    public int getWidth() {
        return width;
    }

    public int area() {
        return length * width;
    }

    @Override
    public String toString() {
        return "Rectangle(" + length + ", " + width + ")";
    }
}

class Square extends Rectangle {
    private double diagonal;

    public Square(int side) {
        super(side, side);
        this.diagonal = side * 1.4142;
    }

    public int getSide() {
        return length;
    }

    @Override
    public String toString() {
        return "Square(" + length + ")";
    }
}

public class Main {
    public static void main(String[] args) {
        List<Rectangle> list = new ArrayList<Rectangle>();
        Scanner sc = new Scanner(System.in);
        Rectangle r;

        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            int l = sc.nextInt();
            int w = sc.nextInt();
            if (l == w) {
                r = new Square(l);
            } else {
                r = new Rectangle(l, w);
            }
            list.add(r);
        }

        for (Rectangle obj : list) {
            System.out.println(obj);
        }
        sc.close();
    }
}
```

### Bước 4: Giải thích chi tiết code
- Ở đây toàn bộ dữ liệu vào là số nguyên (`nextInt()`), không xen kẽ `nextLine()`, nên dùng `sc.nextInt()` đọc thẳng rất gọn và không bị trôi dòng.
- Biến `r` khai báo kiểu `Rectangle` nhưng ở lượt `l == w` lại nhận `new Square(l)` — đó chính là **upcasting & đa hình**.

### Bước 5: Mô phỏng chương trình (Test #4)
- Input:
  ```text
  4
  1 1
  4 9
  2 2
  8 4
  ```
1. `l=1, w=1` → bằng nhau → thêm `Square(1)` vào `list`.
2. `l=4, w=9` → khác nhau → thêm `Rectangle(4, 9)` vào `list`.
3. `l=2, w=2` → bằng nhau → thêm `Square(2)` vào `list`.
4. `l=8, w=4` → khác nhau → thêm `Rectangle(8, 4)` vào `list`.
5. Vòng lặp `for-each` in ra 4 dòng: `Square(1)`, `Rectangle(4, 9)`, `Square(2)`, `Rectangle(8, 4)`.

### Bước 6: Kiểm thử, lỗi thường gặp & Luyện tập
- **Lỗi thường gặp:** Quên `import java.util.Scanner;` hoặc `List`/`ArrayList`; dùng nhầm `Rectangle` của Bài 5.1 (kiểu `double`).
- **Câu hỏi kiểm tra:** (1) Vì sao `list.add(new Square(2))` hợp lệ khi `list` có kiểu `List<Rectangle>`? (2) Nếu `l == w == 3`, câu lệnh `System.out.println(obj)` gọi `toString()` của lớp nào?
- **Bài biến thể:** Đếm số lượng hình vuông và số lượng hình chữ nhật trong danh sách.

---

## Bài 6.4: Danh sách hình chữ nhật/hình vuông – lọc hình vuông diện tích > 10

> **Giải thích OOP lần đầu gặp — `instanceof` & Downcasting:**
> - **`obj instanceof Square`:** hỏi máy xem *"đối tượng thật đang nằm trong `obj` có đúng là `Square` không?"* (trả về `true`/`false`).
> - **Downcasting (`Square s = (Square) obj;`):** ép kiểu biến cha `Rectangle` xuống lại `Square` để dùng các đặc trưng riêng của `Square`. **Luôn** đặt bên trong `if (obj instanceof Square)` để tránh văng lỗi `ClassCastException`!

### Bước 1: Phân tích đề
- Giống hệt Bài 6.3, **khác ở bước in kết quả:**
  1. **LUÔN in dòng tiêu đề** `Nhung hinh vuong co dien tich > 10:` (kể cả khi không có hình vuông nào thỏa mãn — xem Test #1 và Test #7!).
  2. Duyệt `list`, chỉ in những đối tượng thỏa mãn **CẢ 2 điều kiện**: thuộc lớp `Square` (`obj instanceof Square`) **VÀ** có `s.area() > 10`.

### Bước 2: Xây dựng tư duy giải quyết
1. Đọc input và thêm `Square` / `Rectangle` vào `List<Rectangle>` giống Bài 6.3.
2. In dòng tiêu đề `System.out.println("Nhung hinh vuong co dien tich > 10:");` **trước** vòng lặp.
3. Trong vòng lặp: nếu `obj instanceof Square` thì ép kiểu `Square s = (Square) obj;`, nếu `s.area() > 10` thì `System.out.println(s);`.

### Bước 3: Code mẫu hoàn chỉnh

**Bản chạy thử & nộp HTT (`Main.java`)**
```java
import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;

class Rectangle {
    protected int length;
    protected int width;

    public Rectangle(int length, int width) {
        this.length = length;
        this.width = width;
    }

    public int getLength() {
        return length;
    }

    public int getWidth() {
        return width;
    }

    public int area() {
        return length * width;
    }

    @Override
    public String toString() {
        return "Rectangle(" + length + ", " + width + ")";
    }
}

class Square extends Rectangle {
    private double diagonal;

    public Square(int side) {
        super(side, side);
        this.diagonal = side * 1.4142;
    }

    public int getSide() {
        return length;
    }

    @Override
    public String toString() {
        return "Square(" + length + ")";
    }
}

public class Main {
    public static void main(String[] args) {
        List<Rectangle> list = new ArrayList<Rectangle>();
        Scanner sc = new Scanner(System.in);
        Rectangle r;

        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            int l = sc.nextInt();
            int w = sc.nextInt();
            if (l == w) {
                r = new Square(l);
            } else {
                r = new Rectangle(l, w);
            }
            list.add(r);
        }

        System.out.println("Nhung hinh vuong co dien tich > 10:");
        for (Rectangle obj : list) {
            if (obj instanceof Square) {
                Square s = (Square) obj;
                if (s.area() > 10) {
                    System.out.println(s);
                }
            }
        }
        sc.close();
    }
}
```

### Bước 4: Giải thích chi tiết code
```java
System.out.println("Nhung hinh vuong co dien tich > 10:");
for (Rectangle obj : list) {
    if (obj instanceof Square) {
        Square s = (Square) obj;
        if (s.area() > 10) {
            System.out.println(s);
        }
    }
}
```
- Vì sao bắt buộc phải có `instanceof Square`? Nhìn Test #7: `Rectangle(11, 12)` có diện tích `132 > 10`, nhưng nó **không phải** hình vuông nên phải bị loại!
- Nếu đặt `println("Nhung hinh vuong co dien tich > 10:")` bên trong `if` thì sẽ in lặp lại nhiều lần hoặc không in gì khi rỗng (sai Test #1, #7).

### Bước 5: Mô phỏng chương trình (Test #4)
- Input: `(1,1)`, `(4,9)`, `(2,2)`, `(4,4)`, `(8,4)`, `(3,3)`, `(5,5)`.
- In tiêu đề: `Nhung hinh vuong co dien tich > 10:`.
- `Square(1)` → diện tích `1` (loại).
- `Rectangle(4, 9)` → `instanceof Square` là `false` (loại dù diện tích `36 > 10`!).
- `Square(2)` → diện tích `4` (loại).
- `Square(4)` → diện tích `16 > 10` → **in `Square(4)`**.
- `Rectangle(8, 4)` → `false` (loại).
- `Square(3)` → diện tích `9` (loại).
- `Square(5)` → diện tích `25 > 10` → **in `Square(5)`**.

### Bước 6: Kiểm thử, lỗi thường gặp & Luyện tập
- **Lỗi thường gặp:** Quên dòng tiêu đề; viết `>= 10` (mặc dù cạnh nguyên không có bình phương = 10); quên kiểm tra `instanceof Square`; viết hoa nhầm `instanceOf`.
- **Câu hỏi kiểm tra:** (1) Vì sao `Rectangle(4, 9)` bị bỏ qua? (2) Điều gì xảy ra nếu bỏ `if (obj instanceof Square)` mà ép thẳng `Square s = (Square) obj;`?
- **Bài biến thể:** Đổi điều kiện lọc thành *"in các hình chữ nhật KHÔNG phải hình vuông có diện tích >= 20"*.

---

## Bài 6.5: Danh sách hình theo tên và màu – vẽ toàn bộ

### Bước 1: Phân tích đề
- **Các lớp cần có:** `Shape`, `Circle`, `Rectangle2` (giống hệt Bài 6.2) và `public class Main`.
- **Import:** `java.util.List;`, `java.util.ArrayList;`, `java.util.Scanner;`.
- **Input Format:** Dòng 1 là `n`; `n` dòng tiếp theo là `<tên hình> <màu>` (cách nhau dấu cách).
- **BẪY CỰC LỚN:** Input ghi **`"Rectangle"`** nhưng tên lớp phải tạo là **`Rectangle2`**!
- **Output Format:** Gọi `draw()` cho từng đối tượng trong `list`.

### Bước 2: Xây dựng tư duy giải quyết
1. Tái sử dụng `Shape`, `Circle`, `Rectangle2` của Bài 6.2.
2. Trong `main`, tạo `List<Shape> list = new ArrayList<Shape>();`.
3. Đọc `n = sc.nextInt();`.
4. Lặp `n` lần: đọc `String type = sc.next();`, `String color = sc.next();`.
5. So sánh bằng `.equals(...)` (**KHÔNG dùng `==`!**):
   - `"Shape"` → `new Shape(color)`
   - `"Circle"` → `new Circle(color)`
   - `"Rectangle"` → `new Rectangle2(color)`
6. Thêm vào `list` và duyệt gọi `obj.draw();`.

### Bước 3: Code mẫu hoàn chỉnh

**Bản chạy thử & nộp HTT (`Main.java`)**
```java
import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;

class Shape {
    private String color;

    public Shape(String color) {
        this.color = color;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void draw() {
        System.out.println("I'm a " + this.getColor() + " shape.");
    }
}

class Circle extends Shape {
    public Circle(String color) {
        super(color);
    }

    @Override
    public void draw() {
        System.out.println("I'm a " + super.getColor() + " circle.");
    }
}

class Rectangle2 extends Shape {
    public Rectangle2(String color) {
        super(color);
    }

    @Override
    public void draw() {
        System.out.println("I'm a " + super.getColor() + " rectangle.");
    }
}

public class Main {
    public static void main(String[] args) {
        List<Shape> list = new ArrayList<Shape>();
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            String type = sc.next();
            String color = sc.next();
            Shape s = null;
            if (type.equals("Shape")) {
                s = new Shape(color);
            } else if (type.equals("Circle")) {
                s = new Circle(color);
            } else if (type.equals("Rectangle")) {
                s = new Rectangle2(color);
            }
            if (s != null) {
                list.add(s);
            }
        }

        for (Shape obj : list) {
            obj.draw();
        }
        sc.close();
    }
}
```

### Bước 4: Giải thích chi tiết code
- **`type.equals("Rectangle")`:** Luôn dùng `.equals()` để so sánh nội dung chuỗi trong Java. Nếu dùng `type == "Rectangle"`, kết quả sẽ luôn là **`false`** khi đọc từ `Scanner`!
- **`if (s != null)`:** Bảo vệ an toàn phòng trường hợp input có dòng tên hình không hợp lệ, tránh thêm `null` vào danh sách gây `NullPointerException` khi gọi `obj.draw()`.

### Bước 5: Mô phỏng chương trình (Test #4)
- Input: `3`, rồi `Rectangle yellow`, `Shape red`, `Circle blue`.
- `list` chứa theo đúng thứ tự: `[Rectangle2("yellow"), Shape("red"), Circle("blue")]`.
- Duyệt `for-each` gọi `obj.draw()`:
  ```text
  I'm a yellow rectangle.
  I'm a red shape.
  I'm a blue circle.
  ```

### Bước 6: Kiểm thử, lỗi thường gặp & Luyện tập
- **Lỗi thường gặp:** Dùng `==` thay vì `.equals()`; kiểm tra nhầm `type.equals("Rectangle2")` (trong input là `"Rectangle"`!).
- **Câu hỏi kiểm tra:** (1) Vì sao `type == "Circle"` sai khi `type` đọc từ bàn phím? (2) Khi `s` khai báo là `Shape s`, vì sao vẫn gán được `new Rectangle2(color)`?
- **Bài biến thể:** Đếm và in số lượng từng loại hình (`Shape`, `Circle`, `Rectangle2`) ở cuối chương trình.

---

## Bài 6.6: Danh sách hình – chỉ vẽ các hình màu `"red"`

### Bước 1: Phân tích đề
- Giống hệt Bài 6.5, **khác ở bước in kết quả:**
  1. **LUÔN in dòng tiêu đề** `Nhung hinh co mau la red:` (kể cả khi không có hình màu đỏ nào — xem Test #2 và Test #3!).
  2. Duyệt `list`, nếu `obj.getColor().equals("red")` thì gọi `obj.draw();`.

### Bước 2: Xây dựng tư duy giải quyết
1. Giữ nguyên phần đọc và tạo `List<Shape>` như Bài 6.5.
2. In `System.out.println("Nhung hinh co mau la red:");` trước vòng lặp.
3. Trong vòng lặp: kiểm tra `if (obj.getColor().equals("red")) { obj.draw(); }`.

### Bước 3: Code mẫu hoàn chỉnh

**Bản chạy thử & nộp HTT (`Main.java`)**
```java
import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;

class Shape {
    private String color;

    public Shape(String color) {
        this.color = color;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void draw() {
        System.out.println("I'm a " + this.getColor() + " shape.");
    }
}

class Circle extends Shape {
    public Circle(String color) {
        super(color);
    }

    @Override
    public void draw() {
        System.out.println("I'm a " + super.getColor() + " circle.");
    }
}

class Rectangle2 extends Shape {
    public Rectangle2(String color) {
        super(color);
    }

    @Override
    public void draw() {
        System.out.println("I'm a " + super.getColor() + " rectangle.");
    }
}

public class Main {
    public static void main(String[] args) {
        List<Shape> list = new ArrayList<Shape>();
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            String type = sc.next();
            String color = sc.next();
            Shape s = null;
            if (type.equals("Shape")) {
                s = new Shape(color);
            } else if (type.equals("Circle")) {
                s = new Circle(color);
            } else if (type.equals("Rectangle")) {
                s = new Rectangle2(color);
            }
            if (s != null) {
                list.add(s);
            }
        }

        System.out.println("Nhung hinh co mau la red:");
        for (Shape obj : list) {
            if (obj.getColor().equals("red")) {
                obj.draw();
            }
        }
        sc.close();
    }
}
```

### Bước 4: Giải thích chi tiết code
- `obj.getColor()` được kế thừa từ lớp cha `Shape` nên mọi `Shape`, `Circle`, `Rectangle2` đều gọi được bình thường mà **không** cần dùng `instanceof`.
- Khi lọc màu `"red"`, nếu đúng mới gọi `obj.draw()` — tính đa hình tự in đúng `"shape."`, `"circle."` hoặc `"rectangle."`.

### Bước 5: Mô phỏng chương trình (Test #4)
- Input: `Rectangle yellow`, `Shape red`, `Circle blue`.
- In tiêu đề: `Nhung hinh co mau la red:`.
- `Rectangle2("yellow")`: `"yellow".equals("red")` → `false` (bỏ qua).
- `Shape("red")`: `"red".equals("red")` → `true` → in `I'm a red shape.`.
- `Circle("blue")`: `"blue".equals("red")` → `false` (bỏ qua).

### Bước 6: Kiểm thử, lỗi thường gặp & Luyện tập
- **Lỗi thường gặp:** Dùng `obj.getColor() == "red"`; quên in tiêu đề khi danh sách lọc rỗng (trượt Test #2, #3!).
- **Câu hỏi kiểm tra:** (1) Vì sao ở Bài 6.6 không cần `instanceof` như Bài 6.4? (2) Nếu viết `obj.getColor().equals("Red")` chữ `R` hoa thì kết quả có giống không?
- **Bài biến thể:** Đọc thêm 1 màu cần lọc `targetColor` ở dòng cuối cùng của input thay vì cố định `"red"`.

---

## Bài 6.7 (Mở rộng): Quản lý tài liệu thư viện

### Bước 1: Phân tích đề
- **5 lớp cần xây dựng** (theo UML trang 36):
  1. **`TaiLieu` (lớp cha):**
     - `protected String maTaiLieu, tenTaiLieu, tenNXB; protected int soBanPhatHanh;`
     - Constructor không tham số + đầy đủ 4 tham số + getter/setter đầy đủ.
     - `public void hienThiThongTin()`: in 4 thông tin trên 1 dòng, cách nhau **đúng 1 dấu phẩy không khoảng trắng** và **không xuống dòng** (để lớp con bọc trong `Sach(...)` / `TapChi(...)` / `Bao(...)`!).
  2. **`Sach extends TaiLieu`:** thêm `private String tenTacGia; private int soTrang;`, 2 constructor, getter/setter, ghi đè `hienThiThongTin()`.
  3. **`TapChi extends TaiLieu`:** thêm `private int soPhatHanh, thangPhatHanh;`, 2 constructor, getter/setter, ghi đè `hienThiThongTin()`.
  4. **`Bao extends TaiLieu`:** thêm `private int ngayPhatHanh;`, 2 constructor, getter/setter, ghi đè `hienThiThongTin()`.
  5. **`QuanLySach`:**
     - `private ArrayList<TaiLieu> dsTaiLieu;`
     - `public QuanLySach()`
     - `public void nhapDanhSach(Scanner scanner)` *(theo đúng UML & Test case trang 36–37!)* — đọc `n` dòng, tách bằng `"\t"`.
     - `public void themTaiLieu(TaiLieu tl)`
     - `public void timKiemTheoLoai(String loai)` (`"Sach"` / `"TapChi"` / `"Bao"`)
     - `public void timKiemTheoMa(String maTaiLieu)`
     - `public void hienThiDanhSach()`
- **Nộp HTT:** Chỉ nộp **5 lớp yêu cầu** (`TaiLieu`, `Sach`, `TapChi`, `Bao`, `QuanLySach`), không nộp `Main`.

### Bước 2: Xây dựng tư duy giải quyết
1. Cài đặt `TaiLieu` với `hienThiThongTin()` dùng `System.out.print(...)` (không xuống dòng, không khoảng trắng sau dấu phẩy).
2. Cài đặt `Sach`, `TapChi`, `Bao`: constructor gọi `super(...)`; `hienThiThongTin()` thực hiện đúng 4 bước đề nêu: `(1) print("Sach("); (2) super.hienThiThongTin(); (3) print("," + ...); (4) println(")");`.
3. Cài đặt `QuanLySach` dùng `ArrayList<TaiLieu>`:
   - `nhapDanhSach`: đọc `n = Integer.parseInt(scanner.nextLine().trim())`, mỗi dòng tách `tokens = line.split("\t")`, dựa vào `tokens[0]` tạo đúng `Sach`/`TapChi`/`Bao` rồi gọi `themTaiLieu(...)`.
   - `timKiemTheoLoai`: dùng `instanceof` kết hợp `.equals(...)`.
   - `timKiemTheoMa`: dùng `tl.getMaTaiLieu().equals(maTaiLieu)`.

### Bước 3: Code mẫu hoàn chỉnh

**Phiên bản 1: Bản chạy thử (`Main.java`)**
```java
import java.util.ArrayList;
import java.util.Scanner;

class TaiLieu {
    protected String maTaiLieu;
    protected String tenTaiLieu;
    protected String tenNXB;
    protected int soBanPhatHanh;

    public TaiLieu() {
        this.maTaiLieu = "";
        this.tenTaiLieu = "";
        this.tenNXB = "";
        this.soBanPhatHanh = 0;
    }

    public TaiLieu(String maTaiLieu, String tenTaiLieu, String tenNXB, int soBanPhatHanh) {
        this.maTaiLieu = maTaiLieu;
        this.tenTaiLieu = tenTaiLieu;
        this.tenNXB = tenNXB;
        this.soBanPhatHanh = soBanPhatHanh;
    }

    public String getMaTaiLieu() {
        return maTaiLieu;
    }

    public void setMaTaiLieu(String maTaiLieu) {
        this.maTaiLieu = maTaiLieu;
    }

    public String getTenTaiLieu() {
        return tenTaiLieu;
    }

    public void setTenTaiLieu(String tenTaiLieu) {
        this.tenTaiLieu = tenTaiLieu;
    }

    public String getTenNXB() {
        return tenNXB;
    }

    public void setTenNXB(String tenNXB) {
        this.tenNXB = tenNXB;
    }

    public int getSoBanPhatHanh() {
        return soBanPhatHanh;
    }

    public void setSoBanPhatHanh(int soBanPhatHanh) {
        this.soBanPhatHanh = soBanPhatHanh;
    }

    public void hienThiThongTin() {
        System.out.print(maTaiLieu + "," + tenTaiLieu + "," + tenNXB + "," + soBanPhatHanh);
    }
}

class Sach extends TaiLieu {
    private String tenTacGia;
    private int soTrang;

    public Sach() {
        super();
        this.tenTacGia = "";
        this.soTrang = 0;
    }

    public Sach(String maTaiLieu, String tenTaiLieu, String tenNXB, int soBanPhatHanh,
                String tenTacGia, int soTrang) {
        super(maTaiLieu, tenTaiLieu, tenNXB, soBanPhatHanh);
        this.tenTacGia = tenTacGia;
        this.soTrang = soTrang;
    }

    public String getTenTacGia() {
        return tenTacGia;
    }

    public void setTenTacGia(String tenTacGia) {
        this.tenTacGia = tenTacGia;
    }

    public int getSoTrang() {
        return soTrang;
    }

    public void setSoTrang(int soTrang) {
        this.soTrang = soTrang;
    }

    @Override
    public void hienThiThongTin() {
        System.out.print("Sach(");
        super.hienThiThongTin();
        System.out.print("," + tenTacGia + "," + soTrang);
        System.out.println(")");
    }
}

class TapChi extends TaiLieu {
    private int soPhatHanh;
    private int thangPhatHanh;

    public TapChi() {
        super();
        this.soPhatHanh = 0;
        this.thangPhatHanh = 0;
    }

    public TapChi(String maTaiLieu, String tenTaiLieu, String tenNXB, int soBanPhatHanh,
                  int soPhatHanh, int thangPhatHanh) {
        super(maTaiLieu, tenTaiLieu, tenNXB, soBanPhatHanh);
        this.soPhatHanh = soPhatHanh;
        this.thangPhatHanh = thangPhatHanh;
    }

    public int getSoPhatHanh() {
        return soPhatHanh;
    }

    public void setSoPhatHanh(int soPhatHanh) {
        this.soPhatHanh = soPhatHanh;
    }

    public int getThangPhatHanh() {
        return thangPhatHanh;
    }

    public void setThangPhatHanh(int thangPhatHanh) {
        this.thangPhatHanh = thangPhatHanh;
    }

    @Override
    public void hienThiThongTin() {
        System.out.print("TapChi(");
        super.hienThiThongTin();
        System.out.print("," + soPhatHanh + "," + thangPhatHanh);
        System.out.println(")");
    }
}

class Bao extends TaiLieu {
    private int ngayPhatHanh;

    public Bao() {
        super();
        this.ngayPhatHanh = 0;
    }

    public Bao(String maTaiLieu, String tenTaiLieu, String tenNXB, int soBanPhatHanh,
               int ngayPhatHanh) {
        super(maTaiLieu, tenTaiLieu, tenNXB, soBanPhatHanh);
        this.ngayPhatHanh = ngayPhatHanh;
    }

    public int getNgayPhatHanh() {
        return ngayPhatHanh;
    }

    public void setNgayPhatHanh(int ngayPhatHanh) {
        this.ngayPhatHanh = ngayPhatHanh;
    }

    @Override
    public void hienThiThongTin() {
        System.out.print("Bao(");
        super.hienThiThongTin();
        System.out.print("," + ngayPhatHanh);
        System.out.println(")");
    }
}

class QuanLySach {
    private ArrayList<TaiLieu> dsTaiLieu;

    public QuanLySach() {
        this.dsTaiLieu = new ArrayList<TaiLieu>();
    }

    public void nhapDanhSach(Scanner scanner) {
        int n = Integer.parseInt(scanner.nextLine().trim());
        for (int i = 0; i < n; i++) {
            String line = scanner.nextLine();
            String[] t = line.split("\t");
            String loai = t[0].trim();
            String ma = t[1];
            String ten = t[2];
            String nxb = t[3];
            int soBan = Integer.parseInt(t[4].trim());

            if (loai.equals("Sach")) {
                String tacGia = t[5];
                int soTrang = Integer.parseInt(t[6].trim());
                themTaiLieu(new Sach(ma, ten, nxb, soBan, tacGia, soTrang));
            } else if (loai.equals("TapChi")) {
                int soPH = Integer.parseInt(t[5].trim());
                int thangPH = Integer.parseInt(t[6].trim());
                themTaiLieu(new TapChi(ma, ten, nxb, soBan, soPH, thangPH));
            } else if (loai.equals("Bao")) {
                int ngayPH = Integer.parseInt(t[5].trim());
                themTaiLieu(new Bao(ma, ten, nxb, soBan, ngayPH));
            }
        }
    }

    public void themTaiLieu(TaiLieu tl) {
        dsTaiLieu.add(tl);
    }

    public void timKiemTheoLoai(String loai) {
        for (TaiLieu tl : dsTaiLieu) {
            if (loai.equals("Sach") && tl instanceof Sach) {
                tl.hienThiThongTin();
            } else if (loai.equals("TapChi") && tl instanceof TapChi) {
                tl.hienThiThongTin();
            } else if (loai.equals("Bao") && tl instanceof Bao) {
                tl.hienThiThongTin();
            }
        }
    }

    public void timKiemTheoMa(String maTaiLieu) {
        for (TaiLieu tl : dsTaiLieu) {
            if (tl.getMaTaiLieu().equals(maTaiLieu)) {
                tl.hienThiThongTin();
            }
        }
    }

    public void hienThiDanhSach() {
        for (TaiLieu tl : dsTaiLieu) {
            tl.hienThiThongTin();
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        QuanLySach ql = new QuanLySach();
        ql.nhapDanhSach(scanner);
        ql.hienThiDanhSach();
        scanner.close();
    }
}
```

**Phiên bản 2: Bản nộp HTT**
*(Copy đúng 5 lớp `TaiLieu`, `Sach`, `TapChi`, `Bao`, `QuanLySach` ở trên — không copy `public class Main`. Nhớ giữ `import java.util.ArrayList; import java.util.Scanner;` nếu HTT không tự import.)*

### Bước 4: Giải thích chi tiết code
- **`super.hienThiThongTin()`** trong `Sach`: tránh viết lại việc in 4 thuộc tính chung và giữ toàn bộ trên **1 dòng** vì `TaiLieu.hienThiThongTin()` dùng `print`, còn `Sach` mới kết thúc bằng `println(")")`.
- **`timKiemTheoLoai(String loai)`:** kết hợp `.equals(...)` để xét yêu cầu tìm kiếm và `instanceof` để kiểm tra đúng loại đối tượng thật trong `dsTaiLieu`.

### Bước 5: Mô phỏng chương trình (Test 1)
- Input: 3 dòng (1 `Sach`, 1 `TapChi`, 1 `Bao`), các cột cách nhau bởi dấu Tab `\t`.
- Output:
  ```text
  Sach(S03,Toi Thay Hoa Vang Tren Co Xanh,NXB Tre,1500,Nguyen Nhat Anh,378)
  TapChi(TC02,Tap Chi Hang Hai,NXB Giao Duc,300,5,10)
  Bao(B01,Bao Hai Phong,NXB Thanh Nien,3000,15)
  ```

### Bước 6: Kiểm thử, lỗi thường gặp & Luyện tập
- **Lỗi thường gặp:** Quên tham số `Scanner scanner` ở `nhapDanhSach`; thêm dấu cách sau dấu phẩy khi in; dùng `println` trong `TaiLieu.hienThiThongTin()`; tách nhầm bằng `" "` thay vì `"\t"`.
- **Câu hỏi kiểm tra:** (1) Vì sao `TaiLieu.hienThiThongTin()` không dùng `println`? (2) Nếu `Sach` gọi `hienThiThongTin()` mà quên chữ `super.` thì chuyện gì xảy ra?
- **Bài biến thể:** Viết thêm phương thức `xoaTheoMa(String maTaiLieu)` trong `QuanLySach` (dùng vòng `for (int i = 0; ...)` an toàn).

---

## Bài GF-1 (Google Form Bài 1): Hệ thống tính tiền thuê xe

> **Giải thích OOP lần đầu gặp — Lớp trừu tượng (`abstract class`) & Phương thức trừu tượng (`abstract method`):**
> - **Vì sao cần `abstract`?** Trong thực tế không có công thức tính tiền chung cho "một chiếc xe chung chung" — chỉ có công thức cho xe tự lái theo ngày (`DailyVehicle`) và xe có tài xế theo giờ (`HourlyVehicle`).
> - Đặt `abstract class Vehicle` giúp: (1) **chặn** tạo nhầm `new Vehicle(...)`, và (2) **bắt buộc** mọi lớp con phải cài đặt phương thức `calculateFee()` và `getVehicleType()`.
> - **Phương thức trừu tượng:** kết thúc bằng dấu `;`, **không có `{ ... }`**.
> - **Trong sơ đồ UML:** lớp và phương thức trừu tượng được đánh dấu `<<abstract>>` (hoặc in nghiêng).

### Bước 1: Phân tích đề
- **Lớp cha trừu tượng `Vehicle`:**
  - Thông tin chung theo đề: `name` (tên xe, `String`), `manufactureDate` (ngày sản xuất, `String`), `vehicleCode` (mã số xe, `String`).
  - *Lưu ý input mẫu:* Dòng input ngắn chỉ có tên xe và các số phí (`D Toyota Camry 1500 200 50`), nên ta cung cấp thêm constructor ngắn `Vehicle(String name)` bên cạnh constructor đầy đủ 3 tham số.
  - Phương thức trừu tượng: `public abstract double calculateFee();` và `public abstract String getVehicleType();`.
- **Lớp con `DailyVehicle extends Vehicle`:**
  - Thuộc tính riêng: `baseRate`, `extraFee`, `discount` (`double`).
  - `calculateFee()` = `baseRate + extraFee - discount`.
  - `getVehicleType()` = `"Daily"`.
- **Lớp con `HourlyVehicle extends Vehicle`:**
  - Thuộc tính riêng: `rentHours`, `hourlyRate` (`double`).
  - `calculateFee()` = `rentHours * hourlyRate`.
  - `getVehicleType()` = `"Hourly"`.
- **Sơ đồ lớp UML:**

```mermaid
classDiagram
    class Vehicle {
        <<abstract>>
        # name: String
        # manufactureDate: String
        # vehicleCode: String
        + Vehicle(name: String)
        + Vehicle(name: String, manufactureDate: String, vehicleCode: String)
        + getName(): String
        + calculateFee()* double
        + getVehicleType()* String
    }
    class DailyVehicle {
        - baseRate: double
        - extraFee: double
        - discount: double
        + DailyVehicle(name: String, baseRate: double, extraFee: double, discount: double)
        + calculateFee(): double
        + getVehicleType(): String
    }
    class HourlyVehicle {
        - rentHours: double
        - hourlyRate: double
        + HourlyVehicle(name: String, rentHours: double, hourlyRate: double)
        + calculateFee(): double
        + getVehicleType(): String
    }
    Vehicle <|-- DailyVehicle
    Vehicle <|-- HourlyVehicle
```

### Bước 2: Xây dựng tư duy giải quyết
1. Thiết kế `abstract class Vehicle` và 2 lớp con `DailyVehicle`, `HourlyVehicle`.
2. **Xử lý bẫy tên xe có khoảng trắng** (ví dụ `D Toyota Camry 1500 200 50`):
   - Đọc cả dòng rồi gọi `line.trim().split("\\s+")` → mảng `tokens`.
   - `tokens[0]` là `"D"` hoặc `"H"`.
   - Nếu `"D"`: **3 phần tử cuối** là `baseRate`, `extraFee`, `discount` → tên xe nằm từ chỉ số `1` đến `tokens.length - 4`.
   - Nếu `"H"`: **2 phần tử cuối** là `rentHours`, `hourlyRate` → tên xe nằm từ chỉ số `1` đến `tokens.length - 3`.
3. Lưu vào mảng `Vehicle[] vehicles = new Vehicle[n];`.
4. Duyệt mảng bằng `for-each`, in `<Tên xe> - <Loại xe> - <Phí thuê>`.

### Bước 3: Code mẫu hoàn chỉnh (`Main.java` — dùng để chạy thử và trình bày bài làm)
```java
import java.util.Scanner;

abstract class Vehicle {
    protected String name;
    protected String manufactureDate;
    protected String vehicleCode;

    public Vehicle(String name) {
        this(name, "", "");
    }

    public Vehicle(String name, String manufactureDate, String vehicleCode) {
        this.name = name;
        this.manufactureDate = manufactureDate;
        this.vehicleCode = vehicleCode;
    }

    public String getName() {
        return name;
    }

    public String getManufactureDate() {
        return manufactureDate;
    }

    public String getVehicleCode() {
        return vehicleCode;
    }

    public abstract double calculateFee();

    public abstract String getVehicleType();
}

class DailyVehicle extends Vehicle {
    private double baseRate;
    private double extraFee;
    private double discount;

    public DailyVehicle(String name, double baseRate, double extraFee, double discount) {
        super(name);
        this.baseRate = baseRate;
        this.extraFee = extraFee;
        this.discount = discount;
    }

    public DailyVehicle(String name, String manufactureDate, String vehicleCode,
                        double baseRate, double extraFee, double discount) {
        super(name, manufactureDate, vehicleCode);
        this.baseRate = baseRate;
        this.extraFee = extraFee;
        this.discount = discount;
    }

    @Override
    public double calculateFee() {
        return baseRate + extraFee - discount;
    }

    @Override
    public String getVehicleType() {
        return "Daily";
    }
}

class HourlyVehicle extends Vehicle {
    private double rentHours;
    private double hourlyRate;

    public HourlyVehicle(String name, double rentHours, double hourlyRate) {
        super(name);
        this.rentHours = rentHours;
        this.hourlyRate = hourlyRate;
    }

    public HourlyVehicle(String name, String manufactureDate, String vehicleCode,
                         double rentHours, double hourlyRate) {
        super(name, manufactureDate, vehicleCode);
        this.rentHours = rentHours;
        this.hourlyRate = hourlyRate;
    }

    @Override
    public double calculateFee() {
        return rentHours * hourlyRate;
    }

    @Override
    public String getVehicleType() {
        return "Hourly";
    }
}

public class Main {
    // Hàm ghép các từ tên xe từ chỉ số start đến end (bao gồm cả end)
    private static String joinWords(String[] tokens, int start, int end) {
        String result = "";
        for (int i = start; i <= end; i++) {
            if (i > start) {
                result += " ";
            }
            result += tokens[i];
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        Vehicle[] vehicles = new Vehicle[n];

        for (int i = 0; i < n; i++) {
            String[] tokens = sc.nextLine().trim().split("\\s+");
            String type = tokens[0];

            if (type.equals("D")) {
                int len = tokens.length;
                double baseRate = Double.parseDouble(tokens[len - 3]);
                double extraFee = Double.parseDouble(tokens[len - 2]);
                double discount = Double.parseDouble(tokens[len - 1]);
                String name = joinWords(tokens, 1, len - 4);
                vehicles[i] = new DailyVehicle(name, baseRate, extraFee, discount);
            } else if (type.equals("H")) {
                int len = tokens.length;
                double rentHours = Double.parseDouble(tokens[len - 2]);
                double hourlyRate = Double.parseDouble(tokens[len - 1]);
                String name = joinWords(tokens, 1, len - 3);
                vehicles[i] = new HourlyVehicle(name, rentHours, hourlyRate);
            }
        }

        for (Vehicle v : vehicles) {
            if (v != null) {
                System.out.println(v.getName() + " - " + v.getVehicleType() + " - " + v.calculateFee());
            }
        }
        sc.close();
    }
}
```

### Bước 4: Giải thích chi tiết code
- **`abstract class Vehicle`:** không viết được `new Vehicle(...)`, nhưng tạo được **mảng tham chiếu** `Vehicle[] vehicles = new Vehicle[n];` để chứa cả `DailyVehicle` và `HourlyVehicle`.
- **Tách từ cuối dòng về bằng `joinWords`:**
  - Với `["D", "Toyota", "Camry", "1500", "200", "50"]` (`len = 6`):
    - `tokens[3] = "1500"` (`baseRate`), `tokens[4] = "200"` (`extraFee`), `tokens[5] = "50"` (`discount`).
    - Ghép `tokens[1..2]` → `"Toyota Camry"`.
  - Cách này chạy đúng cả khi tên xe có **1 từ**, **2 từ** hay **5 từ**!

### Bước 5: Mô phỏng chương trình (Input mẫu)
1. `D Toyota Camry 1500 200 50` → `1500 + 200 - 50 = 1650.0` → in `Toyota Camry - Daily - 1650.0`.
2. `H Honda Civic 80 10` → `80 * 10 = 800.0` → in `Honda Civic - Hourly - 800.0`.
3. `D Ford Ranger 1400 100 50` → `1400 + 100 - 50 = 1450.0` → in `Ford Ranger - Daily - 1450.0`.

### Bước 6: Kiểm thử, lỗi thường gặp & Luyện tập
- **Lỗi thường gặp:** Giả định tên xe luôn 1 từ (`tokens[1]`) hoặc luôn 2 từ → gãy ngay khi test đổi sang `"VinFast VF 8"`! Quên `abstract` ở `class Vehicle`; viết `{}` cho phương thức `abstract`.
- **Câu hỏi kiểm tra:** (1) Vì sao `new Vehicle("Test")` bị lỗi biên dịch nhưng `new Vehicle[3]` lại hợp lệ? (2) Nếu có dòng `H Mazda CX 5 10 20`, hàm `joinWords` sẽ trả về gì?
- **Bài biến thể:** Tính và in tổng tiền thuê của tất cả các xe ở dòng cuối, và thêm loại xe thứ 3 `WeeklyVehicle` (thuê theo tuần).

---

## Bài GF-2 (Google Form Bài 2): Quản lý vé tham quan công viên

### Bước 1: Phân tích đề
- **Lớp cha trừu tượng `Ticket`:**
  - `protected String ticketId, serviceName; protected double basePrice;`
  - Constructor 3 tham số, getter cho `ticketId`, `serviceName`, `basePrice`.
  - Phương thức trừu tượng: `public abstract double getFinalPrice();` và `public abstract String getTicketType();`.
- **Lớp con `VIPGameTicket extends Ticket`:**
  - Thuộc tính riêng: `private double safetyFee;`
  - `getFinalPrice()` = `basePrice + basePrice * 0.1 + safetyFee` *(10% VAT!)*.
  - `getTicketType()` = `"VIP Game"`.
- **Lớp con `EventTicket extends Ticket`:**
  - Thuộc tính riêng: `private double serviceFee;`
  - `getFinalPrice()` = `basePrice + serviceFee`.
  - `getTicketType()` = `"Event"`.
- **Lớp `Booking`:**
  - `private ArrayList<Ticket> tickets;`
  - `addTicket(Ticket t)`, `printInvoice()`, `getTotalPrice()`, `removeTicketById(String id)`.
- **Sơ đồ lớp UML:**

```mermaid
classDiagram
    class Ticket {
        <<abstract>>
        # ticketId: String
        # serviceName: String
        # basePrice: double
        + Ticket(ticketId: String, serviceName: String, basePrice: double)
        + getTicketId(): String
        + getServiceName(): String
        + getBasePrice(): double
        + getFinalPrice()* double
        + getTicketType()* String
    }
    class VIPGameTicket {
        - safetyFee: double
        + VIPGameTicket(ticketId: String, serviceName: String, basePrice: double, safetyFee: double)
        + getFinalPrice(): double
        + getTicketType(): String
    }
    class EventTicket {
        - serviceFee: double
        + EventTicket(ticketId: String, serviceName: String, basePrice: double, serviceFee: double)
        + getFinalPrice(): double
        + getTicketType(): String
    }
    class Booking {
        - tickets: ArrayList~Ticket~
        + Booking()
        + addTicket(t: Ticket): void
        + printInvoice(): void
        + getTotalPrice(): double
        + removeTicketById(id: String): boolean
    }
    Ticket <|-- VIPGameTicket
    Ticket <|-- EventTicket
    Booking o-- Ticket
```

### Bước 2: Xây dựng tư duy giải quyết
1. Cài đặt `abstract class Ticket` và 2 lớp con `VIPGameTicket`, `EventTicket`.
2. Cài đặt `Booking` quản lý `ArrayList<Ticket>`.
3. Trong `main`, đọc `n` dòng; dùng mẹo tách từ cuối dòng về:
   - `tokens[0]` là `"V"` hoặc `"E"`, `tokens[1]` là mã vé.
   - `tokens[len - 2]` là `basePrice`, `tokens[len - 1]` là `safetyFee` / `serviceFee`.
   - Phần giữa `tokens[2 .. len - 3]` ghép lại là `serviceName`.
4. In bảng kê + `Total = ...`.
5. Đọc dòng cuối là `removeId`, gọi `booking.removeTicketById(removeId)`, in **1 dòng trống**, rồi in `After removing <removeId>:`, bảng kê mới và `Total = ...`.

### Bước 3: Code mẫu hoàn chỉnh (`Main.java` — dùng để chạy thử và trình bày bài làm)
```java
import java.util.ArrayList;
import java.util.Scanner;

abstract class Ticket {
    protected String ticketId;
    protected String serviceName;
    protected double basePrice;

    public Ticket(String ticketId, String serviceName, double basePrice) {
        this.ticketId = ticketId;
        this.serviceName = serviceName;
        this.basePrice = basePrice;
    }

    public String getTicketId() {
        return ticketId;
    }

    public String getServiceName() {
        return serviceName;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public abstract double getFinalPrice();

    public abstract String getTicketType();
}

class VIPGameTicket extends Ticket {
    private double safetyFee;

    public VIPGameTicket(String ticketId, String serviceName, double basePrice, double safetyFee) {
        super(ticketId, serviceName, basePrice);
        this.safetyFee = safetyFee;
    }

    @Override
    public double getFinalPrice() {
        return basePrice + basePrice * 0.1 + safetyFee;
    }

    @Override
    public String getTicketType() {
        return "VIP Game";
    }
}

class EventTicket extends Ticket {
    private double serviceFee;

    public EventTicket(String ticketId, String serviceName, double basePrice, double serviceFee) {
        super(ticketId, serviceName, basePrice);
        this.serviceFee = serviceFee;
    }

    @Override
    public double getFinalPrice() {
        return basePrice + serviceFee;
    }

    @Override
    public String getTicketType() {
        return "Event";
    }
}

class Booking {
    private ArrayList<Ticket> tickets;

    public Booking() {
        this.tickets = new ArrayList<Ticket>();
    }

    public void addTicket(Ticket t) {
        tickets.add(t);
    }

    public double getTotalPrice() {
        double total = 0.0;
        for (Ticket t : tickets) {
            total += t.getFinalPrice();
        }
        return total;
    }

    public void printInvoice() {
        for (Ticket t : tickets) {
            System.out.println(t.getServiceName() + " - " + t.getTicketType() + " - " + t.getFinalPrice());
        }
        System.out.println("Total = " + getTotalPrice());
    }

    public boolean removeTicketById(String id) {
        // Dùng vòng for theo chỉ số i (KHÔNG xóa trực tiếp trong for-each!)
        for (int i = 0; i < tickets.size(); i++) {
            if (tickets.get(i).getTicketId().equals(id)) {
                tickets.remove(i);
                return true;
            }
        }
        return false;
    }
}

public class Main {
    private static String joinWords(String[] tokens, int start, int end) {
        String result = "";
        for (int i = start; i <= end; i++) {
            if (i > start) {
                result += " ";
            }
            result += tokens[i];
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        Booking booking = new Booking();

        for (int i = 0; i < n; i++) {
            String[] tokens = sc.nextLine().trim().split("\\s+");
            int len = tokens.length;
            String type = tokens[0];
            String ticketId = tokens[1];
            double basePrice = Double.parseDouble(tokens[len - 2]);
            double fee = Double.parseDouble(tokens[len - 1]);
            String serviceName = joinWords(tokens, 2, len - 3);

            if (type.equals("V")) {
                booking.addTicket(new VIPGameTicket(ticketId, serviceName, basePrice, fee));
            } else if (type.equals("E")) {
                booking.addTicket(new EventTicket(ticketId, serviceName, basePrice, fee));
            }
        }

        String removeId = sc.nextLine().trim();

        booking.printInvoice();
        System.out.println();
        booking.removeTicketById(removeId);
        System.out.println("After removing " + removeId + ":");
        booking.printInvoice();

        sc.close();
    }
}
```

### Bước 4: Giải thích chi tiết code
- **`basePrice + basePrice * 0.1 + safetyFee`:**
  - Tuyệt đối không viết `basePrice * (10 / 100)` vì `10 / 100` chia nguyên ra `0`!
  - Với `Roller Coaster` (`1000`, `50`): `1000 + 100.0 + 50 = 1150.0`.
- **`removeTicketById`:** dùng vòng lặp `for (int i = 0; i < tickets.size(); i++)` và so sánh bằng `.equals(id)`. Sau khi xóa xong gọi `return true;` ngay để dừng vòng lặp an toàn.
- **Dòng trống trước `After removing`:** `System.out.println();` tạo đúng dòng trắng giống Output mẫu trong `googlehomework.txt`.

### Bước 5: Mô phỏng chương trình (Input mẫu)
1. Đọc 5 vé → tổng ban đầu = `1150.0 + 35.0 + 23.0 + 570.0 + 50.0 = 1828.0`.
2. Đọc `removeId = "E002"`.
3. Xóa phần tử tại chỉ số `2` (`Magic Show`, giá `23.0`).
4. In `After removing E002:`, bảng kê còn 4 vé, `Total = 1805.0`.

### Bước 6: Kiểm thử, lỗi thường gặp & Luyện tập
- **Lỗi thường gặp:** Viết `10 / 100` (mất sạch VAT); xóa trực tiếp trong `for-each` gây `ConcurrentModificationException`; so sánh `ticketId == id` thay vì `.equals(id)`; quên dòng trống giữa `Total = 1828.0` và `After removing E002:`.
- **Trường hợp biên:** Xóa mã không tồn tại (chương trình không lỗi, tổng giữ nguyên); tên dịch vụ 3–4 từ vẫn tách đúng.
- **Câu hỏi kiểm tra:** (1) Vì sao không được gọi `tickets.remove(t)` bên trong `for (Ticket t : tickets)`? (2) Quan hệ giữa `Booking` và `Ticket` trong UML là kế thừa hay kết tập (chứa)?
- **Bài biến thể:** Thêm phương thức `countVIPTickets()` trong `Booking` sử dụng `instanceof VIPGameTicket`.
