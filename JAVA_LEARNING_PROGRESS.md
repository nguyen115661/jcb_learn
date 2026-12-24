# Tiến Độ Học Java Từ Gốc (Bám Sát Đề Cương BKT2)

> **Mục tiêu cuối cùng:** Hiểu bản chất Java từ nền tảng, tự phân tích, vẽ sơ đồ lớp UML và tự viết code giải trọn vẹn Đề cương BKT tư cách số 2 (`Đề Cương_BKT2_Java.docx`) và bài tập Google Form (`googlehomework.txt`) mà không phụ thuộc vào AI.

**Quy tắc chuyển bài:**
- Thang điểm mỗi buổi (**10 điểm**):
  - Hiểu lý thuyết: **2 điểm**
  - Đọc và phân tích code: **2 điểm**
  - Tự viết code: **4 điểm**
  - Xử lý trường hợp biên: **2 điểm**
- Chỉ chuyển sang kiến thức mới khi đạt **>= 7/10** và không còn lỗ hổng nền tảng quan trọng.

**Tài liệu học đi kèm:**
- Trang chủ học tập: [HOC_JAVA_TU_GOC.md](./HOC_JAVA_TU_GOC.md)
- Giai đoạn 1: [docs/01_JAVA_CAN_BAN.md](./docs/01_JAVA_CAN_BAN.md)
- Giai đoạn 2: [docs/02_LAP_TRINH_HUONG_DOI_TUONG.md](./docs/02_LAP_TRINH_HUONG_DOI_TUONG.md)
- Giai đoạn 3: [docs/03_KE_THUA_VA_DA_HINH.md](./docs/03_KE_THUA_VA_DA_HINH.md)
- Giai đoạn 4: [docs/04_HUONG_DAN_LUYEN_DE_BKT2.md](./docs/04_HUONG_DAN_LUYEN_DE_BKT2.md)

---

## 1. Trình độ đầu vào & Lỗ hổng ban đầu

- **Trạng thái kiểm tra đầu vào:** `Chưa làm (4 câu hỏi đầu vào đang chờ bạn trả lời)`
- **Nền tảng tự đánh giá:** Biết biến, kiểu dữ liệu, câu lệnh điều kiện, vòng lặp, mảng cơ bản, một chút tư duy C/C++.
- **Lỗ hổng phát hiện:** *(Sẽ cập nhật sau khi chấm 4 câu đầu vào)*

---

## 2. Tổng quan tiến độ 4 giai đoạn

| Giai đoạn | Nội dung | Tiến độ | Trạng thái |
| :--- | :--- | :---: | :--- |
| **Giai đoạn 1** | Java căn bản (15 bài + 5 bài thực hành tổng hợp) | 0 / 15 | Chưa bắt đầu |
| **Giai đoạn 2** | Lập trình hướng đối tượng (15 bài) | 0 / 15 | Chưa bắt đầu |
| **Giai đoạn 3** | Kế thừa, Trừu tượng và Đa hình (11 bài) | 0 / 11 | Chưa bắt đầu |
| **Giai đoạn 4** | Luyện đề BKT2 (GF-1, GF-2, 5.1–5.10, 6.1–6.6, 6.7) | 0 / 19 | Chưa bắt đầu |

---

## 3. Checklist kiến thức chi tiết

### Giai đoạn 1: Java căn bản (`docs/01_JAVA_CAN_BAN.md`)
- [ ] 1.1 Java là gì? JVM, JDK, JRE và cách Java chạy
- [ ] 1.2 Cấu trúc chương trình Java
- [ ] 1.3 Class `Main` và `main()`
- [ ] 1.4 In dữ liệu với `System.out.println()`, `print()`, `printf()`
- [ ] 1.5 Biến và kiểu dữ liệu (`int`, `double`, `float`, `char`, `boolean`)
- [ ] 1.6 Ép kiểu (ngầm định & tường minh)
- [ ] 1.7 Toán tử (số học, chia nguyên/thực, gán, so sánh, logic, 3 ngôi)
- [ ] 1.8 `if/else` và `switch`
- [ ] 1.9 Vòng lặp `for`, `while`, `do-while`
- [ ] 1.10 Mảng một chiều (và `for-each`)
- [ ] 1.11 `String` và xử lý chuỗi (`.equals()`, `.split()`, `String.format()`, `parse...`)
- [ ] 1.12 `Scanner` và nhập dữ liệu (xử lý trôi dòng)
- [ ] 1.13 Phương thức (Method)
- [ ] 1.14 Tham số, `return` và `void`
- [ ] 1.15 `static` ở mức nhập môn
- [ ] TH1 – TH5: Hoàn thành 5 bài thực hành tổng hợp Giai đoạn 1

### Giai đoạn 2: Lập trình hướng đối tượng (`docs/02_LAP_TRINH_HUONG_DOI_TUONG.md`)
- [ ] 2.1 Tại sao cần OOP? (+ Đọc/vẽ nhanh sơ đồ lớp UML cơ bản)
- [ ] 2.2 Class là gì?
- [ ] 2.3 Object là gì?
- [ ] 2.4 Thuộc tính và phương thức
- [ ] 2.5 Tạo đối tượng bằng `new`
- [ ] 2.6 Constructor
- [ ] 2.7 Constructor không tham số và có tham số (+ gọi constructor cùng lớp `this(...)`)
- [ ] 2.8 Từ khóa `this`
- [ ] 2.9 `private`, `public`, `protected` (và mặc định package-private)
- [ ] 2.10 Getter và Setter (kèm kiểm tra dữ liệu đầu vào - validation)
- [ ] 2.11 Encapsulation (Tính đóng gói)
- [ ] 2.12 `static` trong class
- [ ] 2.13 `toString()` và `@Override`
- [ ] 2.14 Mảng đối tượng (`ClassName[]`)
- [ ] 2.15 `ArrayList` và `List`

### Giai đoạn 3: Kế thừa, Trừu tượng và Đa hình (`docs/03_KE_THUA_VA_DA_HINH.md`)
- [ ] 3.1 Tại sao cần kế thừa? (+ Ký hiệu UML `—▷`)
- [ ] 3.2 `extends`
- [ ] 3.3 Lớp cha và lớp con
- [ ] 3.4 `super` (`super(...)` và `super.method()`)
- [ ] 3.5 Override (`@Override`)
- [ ] 3.6 Overload (nạp chồng phương thức)
- [ ] 3.7 Lớp trừu tượng (`abstract class`) và phương thức trừu tượng (`abstract method`)
- [ ] 3.8 Polymorphism (Đa hình)
- [ ] 3.9 Upcasting và Downcasting
- [ ] 3.10 `instanceof`
- [ ] 3.11 `ArrayList` / `List` chứa đối tượng thuộc nhiều lớp khác nhau

### Giai đoạn 4: Luyện đề BKT2 (`docs/04_HUONG_DAN_LUYEN_DE_BKT2.md`)

**Google Form (tương tự Câu 1 + Câu 2 trong đề thi):**
- [ ] GF-1: Hệ thống tính tiền thuê xe (`Vehicle`, `DailyVehicle`, `HourlyVehicle` + UML)
- [ ] GF-2: Quản lý vé tham quan công viên (`Ticket`, `VIPGameTicket`, `EventTicket`, `Booking` + UML)

**Phần 5 (Câu 3 + Câu 4 random trong đề thi):**
- [ ] 5.1 Hình chữ nhật có kích thước mặc định (`Rectangle`)
- [ ] 5.2 Hình chữ nhật với hai phương thức khởi tạo (`Rectangle`)
- [ ] 5.3 Tài khoản ngân hàng – bổ sung `withdraw` (`Account`)
- [ ] 5.4 Hóa đơn bán thiết bị vi tính (`Invoice`)
- [ ] 5.5 Nhân viên và lương tháng (`Employee`)
- [ ] 5.6 Ngày tháng năm – `displayDate()` (`Date`)
- [ ] 5.7 Ngày tháng năm – `toString()` (`Date`)
- [ ] 5.8 Tên trường dùng chung cho mọi sinh viên (`Student`, `static`)
- [ ] 5.9 Đọc danh sách sinh viên vào mảng `Student[]`
- [ ] 5.10 Mảng `Student[]` với phương thức `inputData()`

**Phần 6 (Câu 5 random trong đề thi: 6.1–6.6; mở rộng: 6.7):**
- [ ] 6.1 Hình chữ nhật và hình vuông (`Rectangle`, `Square`)
- [ ] 6.2 Hình, hình tròn và hình chữ nhật (`Shape`, `Circle`, `Rectangle2`)
- [ ] 6.3 Danh sách hình chữ nhật/hình vuông – in toàn bộ
- [ ] 6.4 Danh sách hình chữ nhật/hình vuông – lọc hình vuông `area() > 10`
- [ ] 6.5 Danh sách hình theo tên và màu – vẽ toàn bộ
- [ ] 6.6 Danh sách hình – chỉ vẽ các hình màu `"red"`
- [ ] 6.7 *(Mở rộng)* Quản lý tài liệu thư viện (`TaiLieu`, `Sach`, `TapChi`, `Bao`, `QuanLySach`)

---

## 4. Bảng điểm từng buổi

| Buổi | Ngày | Kiến thức | Lý thuyết (/2) | Đọc code (/2) | Tự viết code (/4) | Trường hợp biên (/2) | Tổng (/10) | Đạt (>=7)? | Ghi chú |
| :---: | :---: | :--- | :---: | :---: | :---: | :---: | :---: | :---: | :--- |
| 0 | — | Kiểm tra đầu vào (4 câu) | — | — | — | — | — | — | Đang chờ trả lời |

---

## 5. Lỗi thường mắc

*(Chưa có dữ liệu — sẽ ghi lại mỗi khi bạn làm bài để tránh lặp lại khi thi trên HTT.)*

---

## 6. Bài tập đã hoàn thành

*(Chưa có dữ liệu.)*

---

## 7. Nội dung cần ôn lại

*(Chưa có dữ liệu.)*
