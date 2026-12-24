# Tiến Độ Học Java OOP — Đề Cương BKT2

> **Mục tiêu:** Hiểu bản chất OOP trong Java và tự giải trọn vẹn các bài trong `Đề Cương_BKT2_Java.docx` (ưu tiên `5.1 → 5.10` và `6.1 → 6.6`; `6.7` để mở rộng nếu còn thời gian).

**Phương pháp học hiện tại:**
*Xem code mẫu → Hiểu code → Chạy code → Tự viết lại → Làm bài tương tự.*

**Quy tắc đánh giá:**
- Thang điểm mỗi bài: **10 điểm**.
- Chỉ đánh dấu **Hoàn thành** khi bạn giải thích được code và tự viết lại được những phần quan trọng.

**Ghi chú về đề cương `Đề Cương_BKT2_Java.docx`:**
- Trang 1 ghi *"Câu 3, Câu 4: Random trong 5.1 → 5.11"* (và bảng cấu trúc ghi `5.1 → 5.10`), nhưng thực tế nội dung đề cương chỉ có **10 bài** từ `5.1` đến `5.10`.
- Phần 6 có **6 bài thi** (`6.1 → 6.6`) và **1 bài mở rộng** (`6.7`).
- Ngoài ra có thư mục tài liệu tra cứu [docs/](./docs/) và trang chủ [HOC_JAVA_TU_GOC.md](./HOC_JAVA_TU_GOC.md).

---

## 1. Phân loại bài & Thứ tự học từ dễ đến khó

Thứ tự đề xuất: **`5.1 → 5.2 → 5.5 → 5.4 → 5.3 → 5.6 → 5.7 → 5.8 → 5.9 → 5.10 → 6.1 → 6.2 → 6.3 → 6.4 → 6.5 → 6.6`** *(mở rộng: `6.7`)*.

*(Lý do xếp `5.5 → 5.4 → 5.3` trước `5.6–5.7`: Bài 5.5 chỉ có 3 thuộc tính và kiểm tra lương đơn giản; Bài 5.4 thêm phương thức tính tiền `getInvoiceAmount()`; Bài 5.3 thêm xử lý 3 nhánh điều kiện & thông báo lỗi trong `withdraw()`; Bài 5.6–5.7 cần kiểm tra cả trong constructor lẫn setter và hiểu khác biệt giữa `displayDate()` và `toString()`.)*

| Thứ tự | Bài | Tên bài | Nhóm kiến thức | Đã học | Tự code được | Điểm (/10) | Trạng thái |
| :---: | :---: | :--- | :--- | :---: | :---: | :---: | :--- |
| 1 | **5.1** | Hình chữ nhật mặc định (`Rectangle`) | Class, `private`, Getter/Setter có kiểm tra | [x] | [ ] | — | Đang học |
| 2 | **5.2** | Hình chữ nhật 2 constructor (`Rectangle`) | Constructor (không & có tham số), gọi lại setter | [ ] | [ ] | — | Chưa học |
| 3 | **5.5** | Nhân viên và lương tháng (`Employee`) | Constructor, `this`, `toString()`, validation giữ nguyên | [ ] | [ ] | — | Chưa học |
| 4 | **5.4** | Hóa đơn thiết bị vi tính (`Invoice`) | Constructor, validation đặt về 0/0.0, `getInvoiceAmount()` | [ ] | [ ] | — | Chưa học |
| 5 | **5.3** | Tài khoản ngân hàng (`Account`) | Phương thức nghiệp vụ `withdraw()`, xử lý 3 nhánh | [ ] | [ ] | — | Chưa học |
| 6 | **5.6** | Ngày tháng năm – `displayDate()` (`Date`) | Validation trong constructor & setter, `print` vs `println` | [ ] | [ ] | — | Chưa học |
| 7 | **5.7** | Ngày tháng năm – `toString()` (`Date`) | Ghi đè `toString()` trả chuỗi ngày Việt Nam | [ ] | [ ] | — | Chưa học |
| 8 | **5.8** | Tên trường dùng chung (`Student`) | Thành viên `static` (biến & phương thức lớp) | [ ] | [ ] | — | Chưa học |
| 9 | **5.9** | Mảng sinh viên `Student[]` | Mảng đối tượng, `Scanner`, `split("\t")`, `parse...` | [ ] | [ ] | — | Chưa học |
| 10 | **5.10** | Mảng `Student[]` với `inputData()` | Truyền `Scanner` vào phương thức, định dạng `"Nam"`/`"Nu"` | [ ] | [ ] | — | Chưa học |
| 11 | **6.1** | Hình chữ nhật & hình vuông (`Rectangle`, `Square`) | Kế thừa (`extends`), `protected`, `super`, `@Override` | [ ] | [ ] | — | Chưa học |
| 12 | **6.2** | `Shape`, `Circle`, `Rectangle2` | Kế thừa nhiều lớp con, `super.getColor()`, `draw()` | [ ] | [ ] | — | Chưa học |
| 13 | **6.3** | Danh sách `Rectangle`/`Square` – in toàn bộ | Đa hình với `List<Rectangle>` / `ArrayList` | [ ] | [ ] | — | Chưa học |
| 14 | **6.4** | Danh sách `Rectangle`/`Square` – lọc vuông > 10 | `instanceof`, downcasting, in tiêu đề khi rỗng | [ ] | [ ] | — | Chưa học |
| 15 | **6.5** | Danh sách `Shape` – vẽ toàn bộ | Đa hình `List<Shape>`, so sánh chuỗi `.equals()` | [ ] | [ ] | — | Chưa học |
| 16 | **6.6** | Danh sách `Shape` – lọc màu `"red"` | Lọc theo thuộc tính trên danh sách đa hình | [ ] | [ ] | — | Chưa học |
| 17 | **6.7** | *(Mở rộng)* Quản lý tài liệu thư viện | Tổng hợp: kế thừa, `ArrayList<TaiLieu>`, tìm kiếm | [ ] | [ ] | — | Chưa học |

---

## 2. Mức độ thành thạo từng chủ đề OOP

| Chủ đề | Mức độ hiện tại | Ghi chú |
| :--- | :--- | :--- |
| Class và Object | Mới bắt đầu | Đang học ở Bài 5.1 |
| Constructor | Chưa thực hành | Mặc định ở 5.1, tự viết ở 5.2 |
| Getter và Setter | Mới bắt đầu | Đang học ở Bài 5.1 |
| Encapsulation (Đóng gói) | Mới bắt đầu | Đang học ở Bài 5.1 |
| Từ khóa `this` | Chưa thực hành | Sẽ gặp ở Bài 5.5, 5.4, 5.3 |
| Từ khóa `static` | Chưa thực hành | Sẽ gặp ở Bài 5.8 |
| `toString()` | Chưa thực hành | Sẽ gặp ở Bài 5.5, 5.4, 5.3, 5.7 |
| Inheritance (`extends`) | Chưa học | Bắt đầu ở Bài 6.1 |
| Từ khóa `super` | Chưa học | Bắt đầu ở Bài 6.1 |
| Method Overriding (`@Override`) | Chưa học | Bắt đầu ở `toString()` và Bài 6.1 |
| Polymorphism (Đa hình) | Chưa học | Bắt đầu ở Bài 6.3 |
| `ArrayList` / `List` | Chưa học | Bắt đầu ở Bài 6.3 |
| `instanceof` & Downcasting | Chưa học | Bắt đầu ở Bài 6.4 |

---

## 3. Kiến thức đã hiểu

- Biến, kiểu dữ liệu cơ bản (`int`, `double`, ...).
- Toán tử.
- Câu lệnh điều kiện `if/else`.
- Vòng lặp `for`, `while`.
- Mảng cơ bản.
- Viết chương trình Java đơn giản.

---

## 4. Kiến thức còn yếu

*(Sẽ cập nhật sau khi bạn trả lời câu hỏi kiểm tra và nộp code bài tương tự.)*

---

## 5. Lỗi thường mắc

*(Sẽ ghi lại dần theo từng bài để tránh lặp lại khi thi trên HTT — nhớ mỗi lần Check sai mất 5%!)*
