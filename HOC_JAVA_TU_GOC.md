# Học Java Từ Gốc — Trang Chủ Ôn Thi BKT2

Chào bạn! Đây là trang chủ cho toàn bộ bộ tài liệu học Java từ gốc trong thư mục `/home/meomeoo/Java-Learn`, được biên soạn bám sát **Đề cương bài kiểm tra tư cách số 2** (Trường ĐH Hàng hải Việt Nam – GV Trần Trọng Khánh) và **2 bài Google Form**.

---

## 1. Mục lục tài liệu

| Tài liệu | Nội dung chính | Khi nào dùng |
| :--- | :--- | :--- |
| [JAVA_LEARNING_PROGRESS.md](./JAVA_LEARNING_PROGRESS.md) | Checklist kiến thức, bảng điểm từng buổi, lỗi thường mắc | Mở mỗi buổi để theo dõi tiến độ |
| [docs/01_JAVA_CAN_BAN.md](./docs/01_JAVA_CAN_BAN.md) | Giai đoạn 1: 15 bài nền tảng + 5 bài thực hành tổng hợp | Đọc & làm trước khi chạm vào OOP |
| [docs/02_LAP_TRINH_HUONG_DOI_TUONG.md](./docs/02_LAP_TRINH_HUONG_DOI_TUONG.md) | Giai đoạn 2: 15 bài OOP + đọc/vẽ UML cơ bản | Khi đã vững Giai đoạn 1 |
| [docs/03_KE_THUA_VA_DA_HINH.md](./docs/03_KE_THUA_VA_DA_HINH.md) | Giai đoạn 3: 11 bài kế thừa, `abstract`, đa hình | Khi đã vững Giai đoạn 2 |
| [docs/04_HUONG_DAN_LUYEN_DE_BKT2.md](./docs/04_HUONG_DAN_LUYEN_DE_BKT2.md) | Giai đoạn 4: Bản đồ luyện đề, chữ ký UML & các bẫy mất điểm (không lời giải mẫu) | Khi tự tay giải đề cương & Google Form |

---

## 2. Giải mã cấu trúc đề thi BKT2

Dựa trên `Đề Cương_BKT2_Java.docx` và `googlehomework.txt`:

| Câu thi | Nguồn đề | Dạng bài & yêu cầu chính |
| :--- | :--- | :--- |
| **Câu 1 + 2** | Tương tự 2 bài trong Google Form (`googlehomework.txt`), đổi số liệu/bối cảnh | Phân tích nghiệp vụ, **vẽ sơ đồ lớp UML**, cài đặt **lớp trừu tượng (`abstract class`)**, kế thừa, đa hình, mảng hoặc `ArrayList`, nhập dữ liệu có tên nhiều từ, in bảng kê/tổng tiền/xóa theo mã |
| **Câu 3 + 4** | Chọn ngẫu nhiên **2 bài khác nhau** trong `5.1 → 5.10` *(trang 1 có chỗ ghi 5.1→5.11, thực tế đề cương có 10 bài từ 5.1 đến 5.10)* | Lớp, constructor, getter/setter có kiểm tra hợp lệ (5.1–5.7), `static` (5.8), mảng đối tượng `Student[]` & tách chuỗi `\t` (5.9–5.10) |
| **Câu 5** | Chọn ngẫu nhiên trong `6.1 → 6.6` *(Bài 6.7 là bài tổng hợp tự luyện mở rộng, không có trong đề thi)* | Kế thừa (6.1–6.2), đa hình với `List`/`ArrayList`, `instanceof` & ép kiểu xuống, lọc phần tử (6.3–6.6) |

> **Cảnh báo cơ chế chấm trên HTT (hoctructuyen):**
> - Đúng ngay **lần Check 1**: tối đa **100%**.
> - Đúng lần **2**: tối đa **95%**; lần **3**: **90%**... (mỗi lần Check sai mất **5%**).
> - Điểm tính là điểm cao nhất trong các lần Check.
> - **Chiến lược bắt buộc:** Luôn tự viết lớp test `Main` / `*Test`, chạy và đối chiếu từng ký tự khoảng trắng, dấu chấm, xuống dòng trên máy **trước khi** copy đúng lớp đề yêu cầu nộp lên HTT.

> **Điểm quan trọng vừa phát hiện từ `googlehomework.txt`:**
> Cả 2 bài Google Form (tương ứng Câu 1 + 2) đều dùng **`abstract class` (lớp trừu tượng)** và yêu cầu **vẽ sơ đồ lớp UML**. Vì vậy bộ tài liệu đã bổ sung sẵn phần UML cơ bản ở Giai đoạn 2 và bài `abstract class` / `abstract method` ở Giai đoạn 3.

---

## 3. Ánh xạ: Học giai đoạn nào để giải câu thi nào?

| Giai đoạn | Kiến thức cốt lõi | Giải quyết trực tiếp |
| :--- | :--- | :--- |
| **Giai đoạn 1** | `println`/`printf`, kiểu dữ liệu, ép kiểu, toán tử, `if/else`, vòng lặp, mảng, `String` (`.equals`, `.split`, `format`, `parse...`), `Scanner`, method | Đọc/ghi input-output, tính toán, kiểm tra điều kiện, tách dòng `\t` / khoảng trắng cho **mọi bài** |
| **Giai đoạn 2** | Class, Object, constructor, `this`, access modifier, getter/setter validation, `static`, `toString()`, `Class[]`, `ArrayList`, UML cơ bản | **5.1 – 5.10** (Câu 3 + 4) và phần `Booking` / `Student` / mảng đối tượng |
| **Giai đoạn 3** | `extends`, `super`, `@Override`, Overload, **`abstract`**, đa hình, upcasting/downcasting, `instanceof`, `List<LopCha>` | **6.1 – 6.6** (Câu 5), **6.7** và **Google Form Bài 1 & 2** (Câu 1 + 2) |
| **Giai đoạn 4** | Tự tay giải toàn bộ đề mà không nhìn lời giải, rà soát bẫy định dạng & trường hợp biên | Sẵn sàng đi thi BKT2 đạt điểm cao ngay lần Check đầu |

---

## 4. Cách biên dịch và chạy Java trên máy của bạn

Máy bạn đã cài sẵn **OpenJDK 25** (`javac 25.0.4` và `java 25.0.4`).

1. Mở terminal tại thư mục `/home/meomeoo/Java-Learn` (nên tạo thư mục con `practice/` để giữ gọn).
2. Tạo file code, ví dụ `Hello.java`. **Quy tắc bắt buộc:** Nếu file có `public class Hello`, tên file phải chính xác là `Hello.java` (phân biệt chữ hoa/thường).
3. Biên dịch sang bytecode (`.class`):
   ```bash
   javac Hello.java
   ```
   - Không in gì ra màn hình = biên dịch thành công (sẽ xuất hiện file `Hello.class`).
   - Có lỗi đỏ = đọc kỹ dòng số lỗi và sửa trong file `.java`.
4. Chạy chương trình:
   ```bash
   java Hello
   ```
   *(Lưu ý: KHÔNG thêm đuôi `.class` hay `.java` sau lệnh `java` khi chạy theo cách biên dịch này.)*

5. **Khi test bài có nhiều lớp trong 1 file** (giống mẫu trên HTT):
   - Các lớp phụ (ví dụ `Rectangle`, `Square`) để `class TenLop { ... }` (không có chữ `public`).
   - Chỉ duy nhất lớp chứa `main` để `public class Main { ... }` và đặt tên file là `Main.java` (hoặc `StudentTest.java` nếu lớp `public` là `StudentTest`).
   - Khi nộp lên HTT: **chỉ copy phần mã các lớp đề yêu cầu**, không nộp lớp test `Main` / `*Test` (trừ bài đề yêu cầu viết cả `Main`).

---

## 5. Cách học hiệu quả cùng gia sư

Tài liệu trong `docs/` dùng để bạn **đọc hiểu & tra cứu**. Còn khi học cùng gia sư trong khung chat, mỗi buổi đi đúng 5 bước:

1. **Giải thích:** Một kiến thức nhỏ, ví dụ trực quan.
2. **Kiểm tra:** Vài câu hỏi ngắn kiểm tra hiểu bản chất.
3. **Bài tập có hướng dẫn:** Làm bài dễ, tăng dần.
4. **Bài tập độc lập:** Tự viết code, không có lời giải mẫu.
5. **Review & chấm điểm:** Phân tích lỗi, chấm trên thang 10, cập nhật [JAVA_LEARNING_PROGRESS.md](./JAVA_LEARNING_PROGRESS.md). Đạt **>= 7/10** mới qua bài mới.

> **Lời khuyên:** Đừng đọc lướt cả file 1 mạch rồi tưởng mình hiểu. Đọc đến đâu, tự gõ lại ví dụ và tự làm bài tập đến đó.
