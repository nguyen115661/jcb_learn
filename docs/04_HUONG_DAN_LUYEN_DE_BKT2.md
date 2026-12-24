# Giai Đoạn 4: Hướng Dẫn Luyện Đề BKT2 (Không Lời Giải Mẫu)

Tài liệu này là **bản đồ rà soát yêu cầu và bẫy mất điểm** cho toàn bộ các bài trong `Đề Cương_BKT2_Java.docx` và `googlehomework.txt`.

> **Nguyên tắc:** Không có code lời giải mẫu ở đây. Với mỗi bài, bạn hãy tự vẽ sơ đồ (nếu đề yêu cầu), tự viết code, tự chạy hết các test trong đề **và** tự nghĩ thêm trường hợp biên trước khi nhờ gia sư review.
>
> **Nhớ quy tắc chấm HTT:** Sai 1 lần Check mất 5% điểm tối đa của câu. Đừng vội bấm Check khi chưa test kỹ dấu cách, dấu phẩy, dấu chấm và dòng xuống dòng!

---

## 1. Nhóm Google Form (Tương tự Câu 1 + Câu 2 trong đề thi)

### GF-1: Hệ thống tính tiền thuê xe (`googlehomework.txt` – Bài 1)
- **Mục tiêu:** Lớp trừu tượng (`abstract class`), kế thừa, đa hình, mảng `Vehicle[]`, vẽ sơ đồ lớp UML.
- **Cấu trúc lớp cần thiết kế:**
  - Lớp cha trừu tượng `Vehicle`: thông tin chung (tên xe, ngày sản xuất, mã số xe) + phương thức trừu tượng tính phí thuê (và/hoặc trả về tên loại xe).
    - *Lưu ý:* Input mẫu chỉ truyền tên xe và các số phí; bạn có thể thiết kế thêm constructor phù hợp để không bắt buộc truyền ngày sản xuất/mã số xe khi đọc test ngắn, nhưng trong sơ đồ lớp UML vẫn phải thể hiện đầy đủ thuộc tính đề nêu.
  - Lớp con `DailyVehicle`: phí thuê = `baseRate + extraFee - discount`. Nhãn loại xe in ra: `Daily`.
  - Lớp con `HourlyVehicle`: phí thuê = `rentHours * hourlyRate`. Nhãn loại xe in ra: `Hourly`.
- **Format Output:** `<Tên xe> - <Loại xe> - <Phí thuê>` (chú ý ví dụ in số thực `.0` như `1650.0`, `800.0`, `1450.0`).
- **Bẫy nhập liệu quan trọng:**
  - Dòng đầu là `n`.
  - Ví dụ dòng xe theo ngày: `D Toyota Camry 1500 200 50` → tên xe **`Toyota Camry` có khoảng trắng!**
  - Ví dụ dòng xe theo giờ: `H Honda Civic 80 10` → tên xe có thể có 1 hoặc nhiều từ.
  - **Mẹo tư duy:** Đọc cả dòng bằng `nextLine()`, gọi `.trim().split("\\s+")` để tách thành mảng từ `tokens`:
    - `tokens[0]` là mã loại (`"D"` hoặc `"H"`).
    - Với `"D"`: **3 phần tử cuối** luôn là `baseRate`, `extraFee`, `discount`. Toàn bộ phần từ chỉ số `1` đến `tokens.length - 4` ghép lại (cách nhau 1 dấu cách) chính là **tên xe**.
    - Với `"H"`: **2 phần tử cuối** luôn là `rentHours`, `hourlyRate`. Phần từ chỉ số `1` đến `tokens.length - 3` ghép lại là **tên xe**.
- **Gợi ý vẽ UML:** Đánh dấu `<<abstract>>` (hoặc ghi nghiêng) cho tên lớp `Vehicle` và phương thức tính phí trừu tượng. Mũi tên kế thừa đầu tam giác rỗng chỉ từ `DailyVehicle` và `HourlyVehicle` lên `Vehicle`.

### GF-2: Quản lý vé tham quan công viên (`googlehomework.txt` – Bài 2)
- **Mục tiêu:** Lớp trừu tượng, kế thừa, đa hình, `ArrayList<Ticket>`, lớp quản lý `Booking`, vẽ sơ đồ lớp UML.
- **Cấu trúc lớp cần thiết kế:**
  - Lớp cha trừu tượng `Ticket`: mã vé, tên dịch vụ, giá gốc; phương thức trừu tượng `getFinalPrice()` (và nên có phương thức trả về loại vé hoặc mã vé/tên dịch vụ).
  - Lớp con `VIPGameTicket`: giá vé = `giá gốc + 10% * giá gốc + phí phụ thu an toàn`. Nhãn loại vé: `VIP Game`.
  - Lớp con `EventTicket`: giá vé = `giá gốc + phí dịch vụ`. Nhãn loại vé: `Event`.
  - Lớp `Booking`: chứa `ArrayList<Ticket>` và các thao tác thêm vé, in bảng kê, tính tổng tiền, xóa vé theo mã vé.
- **Format Output:**
  - Từng dòng: `<Tên dịch vụ> - <Loại vé> - <Giá vé>` (ví dụ `Roller Coaster - VIP Game - 1150.0`).
  - Dòng tổng: `Total = <tổng>`
  - Dòng trống, sau đó `After removing <mã vé cần xóa>:`, in lại danh sách và `Total = <tổng mới>`.
- **Bẫy cần tránh:**
  - Tên dịch vụ có khoảng trắng (`Roller Coaster`, `Music Show`).
  - Dùng lại mẹo tách từ `tokens`: `tokens[0]` là `"V"`/`"E"`, `tokens[1]` là mã vé, **2 phần tử cuối** là `giá gốc` và `phí phụ thu / phí dịch vụ`, phần ở giữa (`2` đến `tokens.length - 3`) là **tên dịch vụ**.
  - Kiểm tra công thức VAT 10%: `1000 + 1000 * 0.1 + 50 = 1150.0`. (Đừng viết `10 / 100` kiểu số nguyên vì ra `0`!)
  - Khi xóa vé theo mã trong `ArrayList`: so sánh mã bằng `.equals()`, và **không** xóa trực tiếp trong vòng lặp `for-each`.
  - Nhớ ký hiệu quan hệ chứa/kết tập (`Booking` chứa `ArrayList<Ticket>`) trong sơ đồ UML (hình thoi rỗng hoặc mũi tên kèm bội số `1` — `0..*`).

---

## 2. Nhóm 5.1 – 5.7: Lớp, Constructor, Getter/Setter có kiểm tra

> **Quy tắc nộp chung:** Chỉ nộp mã của **lớp được yêu cầu** lên HTT (không nộp `Main` hay `*Test`).

### Bài 5.1: `Rectangle` có kích thước mặc định
- **Thuộc tính:** `length`, `width` kiểu `double`, mặc định `1.0`.
- **Phương thức:** `getPerimeter()`, `getArea()`, `setLength(double)`, `getLength()`, `setWidth(double)`, `getWidth()`.
- **Điều kiện hợp lệ:** Lớn hơn `0.0` và nhỏ hơn `20.0` (nghiêm ngặt: `0 < x && x < 20`).
- **Bẫy thường gặp:**
  - Dùng `<=` hoặc `>=` là **sai** (test có truyền `0.0` và `20.0`, phải bị từ chối và giữ nguyên `1.0`!).
  - Nếu tham số không hợp lệ: **không thay đổi** giá trị cũ của thuộc tính.

### Bài 5.2: `Rectangle` với 2 constructor
- Giống 5.1, thêm:
  - `Rectangle()` → khởi tạo `length` và `width` về `1.0`.
  - `Rectangle(double l, double w)` → **gọi lại** `setLength(l)` và `setWidth(w)`.
- **Bẫy thường gặp:** Quên giữ lại constructor không tham số khi đã viết constructor 2 tham số (Java sẽ không tự tạo nữa!). Hoặc gán thẳng `length = l;` trong constructor thay vì gọi `setLength(l)` nên bỏ lọt kiểm tra biên.

### Bài 5.3: `Account` – bổ sung `withdraw`
- Giữ nguyên phần code đề đã cho, chỉ viết thêm phần xử lý trong `public void withdraw(double amount)`.
- **Quy tắc xử lý 3 nhánh:**
  - `amount <= 0`: không đổi `balance`, in `"So tien rut khong hop le."`
  - `amount > balance`: không đổi `balance`, in `"So tien rut vuot qua so du."`
  - Ngược lại: `balance -= amount;`
- **Bẫy thường gặp:** Thiếu **dấu chấm cuối câu** trong 2 thông báo, viết có dấu tiếng Việt, hoặc dùng `>= balance` (rút hết đúng bằng số dư vẫn là hợp lệ!).

### Bài 5.4: `Invoice` (hóa đơn bán thiết bị vi tính)
- **Thuộc tính (`private`):** `partNumber` (`String`), `description` (`String`), `quantity` (`int`), `price` (`double`).
- **Constructor:** 4 tham số đúng thứ tự `(partNumber, description, quantity, price)`.
- **Getter/Setter:** Đủ cho 4 thuộc tính.
- **Kiểm tra hợp lệ (ĐỌC KỸ):**
  - Nếu `quantity <= 0`: **đặt `quantity` về `0`**.
  - Nếu `price <= 0`: **đặt `price` về `0.0`**.
  - *(Khác hẳn Bài 5.5! Ở đây không phải "giữ nguyên", mà là đặt về `0` / `0.0`!)*
- **Phương thức khác:** `getInvoiceAmount()` trả về `double` (`quantity * price`). Giữ nguyên `toString()` đề đã cho.
- **Bẫy thường gặp:** Gán thẳng trong constructor thay vì gọi setter hoặc kiểm tra; quên kiểm tra trường hợp `== 0`.

### Bài 5.5: `Employee` (nhân viên và lương tháng)
- **Thuộc tính (`private`):** `firstName` (`String`), `lastName` (`String`), `monthlySalary` (`double`).
- **Constructor:** 3 tham số `(firstName, lastName, monthlySalary)`.
- **Getter/Setter:** Đủ cho 3 thuộc tính.
- **Kiểm tra hợp lệ:** Khi set `monthlySalary`, nếu tham số **không dương** (`<= 0`) → **không đặt lại giá trị** (giữ nguyên giá trị hiện có).
- **Bẫy thường gặp:** Nhầm với Bài 5.4 mà gán về `0.0` (test 3 sẽ sai ngay!). Giữ nguyên `toString()` đề đã cho.

### Bài 5.6: `Date` – hiển thị kiểu Việt Nam (`displayDate`)
- **Thuộc tính (`private`):** `day`, `month`, `year` (kiểu `int`).
- **Constructor:** 3 tham số `(day, month, year)`.
- **Getter/Setter:** Đủ cho 3 thuộc tính. Kiểm tra hợp lệ trong **cả constructor và setter** (nếu không hợp lệ → không khởi tạo / không set).
- **Điều kiện hợp lệ gợi ý:** Hãy nghĩ kỹ miền giá trị cho `day` (ví dụ `1..31`), `month` (`1..12`), `year` (`> 0`). Đối chiếu với các test trong đề (`0`, `13`, `-1`, `31/12/2024`).
- **Phương thức hiển thị:** `displayDate()` in theo dạng `day/month/year` (ví dụ `27/7/2024`).
- **Bẫy CỰC KỲ NGUY HIỂM:** Nhìn vào Test trong đề cương: test gọi `date.displayDate(); System.out.println(); date.displayDate();`! Do đó `displayDate()` phải dùng `System.out.print(...)` (**không** tự xuống dòng), nếu dùng `println` sẽ bị dư dòng trống và trượt test!

### Bài 5.7: `Date` – phương thức `toString()`
- Giống Bài 5.6, thay `displayDate()` bằng ghi đè `public String toString()` **trả về** chuỗi `day + "/" + month + "/" + year` (không tự in ra màn hình bên trong `toString()`).

---

## 3. Bài 5.8: Thành viên `static`

### Bài 5.8: `Student` – tên trường dùng chung
- Giữ nguyên code đề cho, thêm:
  - Thuộc tính **dùng chung của lớp**: `static String college = "VIMARU";`
  - Phương thức **dùng chung của lớp**: `static void changeCollege(String newCollege)` gán `college = newCollege;`.
- **Bẫy thường gặp:** Quên từ khóa `static` ở thuộc tính hoặc ở phương thức (khi test gọi `Student.changeCollege(newCollege)` sẽ báo lỗi biên dịch). Hoặc viết `this.college = newCollege` trong phương thức `static` (lỗi biên dịch!).
- **Lưu ý nộp:** Chỉ nộp lớp `Student`.

---

## 4. Nhóm 5.9 – 5.10: Mảng đối tượng

### Bài 5.9: Đọc danh sách sinh viên vào mảng `Student[]`
- Hoàn thiện các chỗ dấu `?` trong lớp `StudentTest`.
- **Định dạng input:** Dòng 1 là `n`; `n` dòng tiếp theo tách nhau bằng **1 dấu Tab (`"\t"`)**: `id`, `name`, `isMale`, `email`.
- **Công cụ cần dùng:** `Integer.parseInt(...)`, `Boolean.parseBoolean(...)`, `line.split("\t")`, `new Student(...)`, gán vào `arr[i]`, vòng lặp in từng `arr[i]`.
- **Bẫy thường gặp:** Tách nhầm bằng `" "` thay vì `"\t"` (tên sinh viên có dấu cách sẽ vỡ cột!). Hoặc dùng `sc.nextInt()` ở dòng 1 rồi `sc.nextLine()` sẽ bị trôi dòng (nên giữ cách đề cho: `Integer.parseInt(sc.nextLine())`).

### Bài 5.10: Mảng `Student[]` với phương thức `inputData()`
- Hoàn thiện 2 phương thức trong lớp `Student`:
  - `toString()`: **Chú ý định dạng khác 5.9!** Giới tính in ra `"Nam"` (khi `isMale == true`) hoặc `"Nu"` (không dấu, khi `isMale == false`). Ví dụ: `Student(23456, Vo Van Thuong, Nam, thuong23456@st.vimaru.edu.vn)`.
  - `inputData(Scanner sc)`: đọc 1 dòng bằng `sc.nextLine()`, tách theo `"\t"`, chuyển kiểu và gán vào 4 thuộc tính của `this`.
- **Bẫy thường gặp:**
  - In `"Nữ"` có dấu thay vì `"Nu"`.
  - Tạo `new Scanner(System.in)` mới bên trong `inputData` thay vì dùng tham số `sc` được truyền vào (rất dễ mất dòng dữ liệu khi HTT chấm bằng stdin!).

---

## 5. Nhóm 6.1 – 6.2: Kế thừa

> **Quy tắc nộp chung:** Nhớ `import java.util.List; import java.util.ArrayList;` khi test trên máy. Sau khi test xong, **chỉ nộp các lớp hình** theo đúng yêu cầu từng bài (không nộp `Main`).

### Bài 6.1: `Rectangle` và `Square`
- **Cẩn thận không nhầm với 5.1/5.2!** Theo UML trang 23:
  - `Rectangle`:
    - Thuộc tính `protected int length;`, `protected int width;` (**kiểu `int`, không phải `double`!**)
    - Constructor `public Rectangle(int length, int width)`
    - `getLength(): int`, `getWidth(): int`, `area(): int` (**tên là `area()`, không phải `getArea()`!**)
    - `toString(): String` → `"Rectangle(<length>, <width>)"` (ví dụ `"Rectangle(2, 4)"` — có dấu cách sau dấu phẩy!).
  - `Square extends Rectangle`:
    - Thuộc tính `private double diagonal;`
    - Constructor `public Square(int side)`: gọi `super(side, side);` và gán `diagonal = side * 1.4142;`
    - `getSide(): int` trả về 1 cạnh của lớp cha.
    - `toString(): String` → `"Square(<length>)"` (ví dụ `"Square(3)"`).
- **Bẫy thường gặp:** Quên `super(side, side)` ở dòng đầu constructor `Square`; nhầm tên phương thức `area()` thành `getArea()`; thiếu khoảng trắng sau dấu phẩy trong `Rectangle(2, 4)`.

### Bài 6.2: `Shape`, `Circle`, `Rectangle2`
- Theo UML trang 25:
  - `Shape`: `private String color;`, constructor `Shape(String)`, `getColor()`, `setColor(String)`, `draw()` in `"I'm a " + this.getColor() + " shape."` (xuống dòng).
  - `Circle extends Shape`: constructor `Circle(String)` gọi `super(...)`, ghi đè `draw()` in `"I'm a " + super.getColor() + " circle."` (xuống dòng).
  - `Rectangle2 extends Shape`: constructor `Rectangle2(String)` gọi `super(...)`, ghi đè `draw()` in `"I'm a " + super.getColor() + " rectangle."` (xuống dòng).
- **Bẫy thường gặp:** Đặt nhầm tên lớp `Rectangle` thay vì `Rectangle2`; thiếu dấu chấm cuối câu hoặc sai khoảng trắng; dùng `print` thay vì `println`.

---

## 6. Nhóm 6.3 – 6.6: Đa hình với danh sách đối tượng

> Ở nhóm này bạn viết cả `Main` (đọc input, xử lý với `List`/`ArrayList`, in output). Đọc kỹ phần nộp bài trên HTT xem nộp cả file `Main` hay phần lớp nào.

### Bài 6.3: Danh sách `Rectangle`/`Square` – in toàn bộ
- Tái sử dụng cặp lớp `Rectangle` và `Square` của Bài 6.1.
- Trong `Main`: dùng `List<Rectangle> list = new ArrayList<>();`. Nhập `n`, đọc `n` cặp số nguyên `l w`. Nếu `l == w` tạo `new Square(l)`, ngược lại tạo `new Rectangle(l, w)`. Cuối cùng duyệt `list` và in từng đối tượng.
- **Bẫy thường gặp:** `Rectangle` và `Square` ở 6.3 phải dùng **kiểu `int`** giống 6.1. Chú ý không có dòng tiêu đề.

### Bài 6.4: Danh sách `Rectangle`/`Square` – lọc hình vuông `area() > 10`
- Giống 6.3, nhưng khi duyệt:
  - **Luôn in dòng tiêu đề trước vòng lặp:** `Nhung hinh vuong co dien tich > 10:` (kể cả khi không có hình vuông nào thỏa mãn — xem Test #1 và Test #7!).
  - Dùng `if (obj instanceof Square)` → ép kiểu xuống `Square s = (Square) obj;` → nếu `s.area() > 10` thì in `s`.
- **Bẫy thường gặp:** Quên in dòng tiêu đề khi danh sách lọc rỗng; lọc thiếu `instanceof Square` nên in nhầm cả `Rectangle` có diện tích > 10! (Test #7 toàn hình chữ nhật lớn.)

### Bài 6.5: Danh sách `Shape` – vẽ toàn bộ
- Tái sử dụng `Shape`, `Circle`, `Rectangle2` của Bài 6.2.
- Trong `Main`: nhập `n`, đọc `n` cặp chuỗi `<tên hình> <màu>`.
- **Bẫy CỰC LỚN:** Input nhập chữ **`"Rectangle"`**, nhưng tên lớp bạn khởi tạo là **`Rectangle2`**!
- So sánh chuỗi tên hình bằng `.equals(...)` (không dùng `==`).

### Bài 6.6: Danh sách `Shape` – chỉ vẽ hình màu `"red"`
- Giống 6.5, nhưng:
  - **Luôn in dòng tiêu đề trước vòng lặp:** `Nhung hinh co mau la red:` (kể cả khi không có hình màu đỏ nào — xem Test #2 và Test #3!).
  - Kiểm tra `obj.getColor().equals("red")` thì gọi `obj.draw();`.
- **Bẫy thường gặp:** Dùng `obj.getColor() == "red"` → trả về `false` vì so sánh địa chỉ thay vì nội dung chuỗi!

---

## 7. Bài 6.7 (Tổng hợp mở rộng — không có trong đề thi nhưng rất đáng làm)

### Quản lý tài liệu thư viện
- **5 lớp:** `TaiLieu` (cha), `Sach`, `TapChi`, `Bao` (con), `QuanLySach` (quản lý `ArrayList<TaiLieu>`).
- **Thuộc tính lớp cha `TaiLieu` (`protected`):** `maTaiLieu`, `tenTaiLieu`, `tenNXB`, `soBanPhatHanh`. Đủ constructor không tham số, đầy đủ tham số, getter/setter, `hienThiThongTin()`.
- **Lưu ý cài đặt `hienThiThongTin()`:**
  - Lớp cha in 4 thông tin trên 1 dòng, cách nhau đúng 1 dấu phẩy **không khoảng trắng**, **không xuống dòng** (để lớp con bọc trong `Sach(...)` / `TapChi(...)` / `Bao(...)` trên cùng 1 dòng).
  - Lớp con ghi đè theo đúng 4 bước đề yêu cầu: (1) in `"Sach("`, (2) gọi `super.hienThiThongTin()`, (3) in `"," + tenTacGia + "," + soTrang`, (4) in `")"` kèm xuống dòng.
  - Kết quả mong đợi ví dụ: `Sach(S03,Toi Thay Hoa Vang Tren Co Xanh,NXB Tre,1500,Nguyen Nhat Anh,378)`.
- **Lớp `QuanLySach`:**
  - `nhapDanhSach(Scanner scanner)`: chú ý tham số `Scanner scanner` (nhìn test trang 37: `ql.nhapDanhSach(scanner);`!). Đọc `n` bằng `Integer.parseInt(scanner.nextLine())`, mỗi dòng tách theo `"\t"`.
  - `themTaiLieu(TaiLieu tl)`
  - `timKiemTheoLoai(String loai)`: dùng `instanceof` kết hợp `.equals("Sach" / "TapChi" / "Bao")`.
  - `timKiemTheoMa(String maTaiLieu)`: so sánh bằng `.equals(...)`.
  - `hienThiDanhSach()`
- **Lưu ý nộp HTT:** Chỉ nộp mã các lớp yêu cầu, không nộp lớp test.
