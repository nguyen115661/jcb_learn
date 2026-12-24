# Giai Đoạn 2: Lập Trình Hướng Đối Tượng — OOP (15 Bài)

> **Điều kiện trước khi học:** Đã nắm vững Giai đoạn 1 (`01_JAVA_CAN_BAN.md`), đặc biệt là `if/else`, vòng lặp, mảng, `String`, `Scanner`, và phương thức.
>
> **Lưu ý:** Mọi ví dụ trong tài liệu này dùng bối cảnh độc lập (`Phone`, `Book`, `Product`, `BankCard`, `Dog`, `Laptop`...) — **không** giải sẵn các lớp trong đề thi BKT2.

---

## Bài 2.1: Tại sao cần OOP? (+ Đọc/vẽ nhanh sơ đồ lớp UML cơ bản)

### 1. Nó là gì?
**OOP** (*Object-Oriented Programming* — Lập trình hướng đối tượng) là cách tổ chức code bằng cách mô phỏng **những thực thể có thật** (một chiếc điện thoại, một quyển sách, một tài khoản, một sinh viên...) thành các đơn vị độc lập gom chung **dữ liệu** và **hành vi**.

### 2. Dùng để làm gì?
Quản lý chương trình có nhiều dữ liệu liên quan với nhau và nhiều quy tắc kiểm tra an toàn.

### 3. Tại sao cần nó?
Trong Giai đoạn 1 (ví dụ bài TH4), để lưu 50 sinh viên bạn phải tạo mảng rời rạc: `id[]`, `ten[]`, `diem[]`, `isMale[]`. Chỉ cần sắp xếp nhầm 1 mảng là toàn bộ dữ liệu lệch nhau! OOP gom 4 thông tin đó vào **1 gói duy nhất** gọi là đối tượng.

### 4. Cách sử dụng? — Phụ lục đọc & vẽ nhanh sơ đồ lớp UML
Đề cương BKT2 (đặc biệt Câu 1 + 2 Google Form và phần 5.3, 6.1, 6.2, 6.7) dùng **sơ đồ lớp UML**. Một ô lớp gồm **3 ngăn**:

```text
┌──────────────────────────────┐
│          TenLop              │  ← Ngăn 1: Tên lớp
├──────────────────────────────┤
│ - ten: String                │  ← Ngăn 2: Thuộc tính
│ # soLuong: int               │
├──────────────────────────────┤
│ + TenLop(String, int)        │  ← Ngăn 3: Constructor & Phương thức
│ + getTen(): String           │
│ + setSoLuong(int): void      │
└──────────────────────────────┘
```
Ý nghĩa ký hiệu đứng trước tên:
- `+` : `public` (ai cũng truy cập được)
- `-` : `private` (chỉ bên trong chính lớp đó truy cập được)
- `#` : `protected` (cùng gói và lớp con truy cập được — học ở Giai đoạn 3)
- Định dạng: `kýHiệu tên: Kiểu` (với phương thức: `kýHiệu tên(KiểuThamSố): KiểuTrảVề`).

### 5. Ví dụ thực tế
Một chiếc điện thoại gồm:
- **Dữ liệu (thuộc tính):** hãng (`brand`), giá (`price`), pin (`battery`).
- **Hành vi (phương thức):** sạc pin (`charge()`), hiển thị thông tin (`showInfo()`).

### 6. Những lỗi người mới thường gặp
- Nhồi hết mọi logic vào trong `main` thay vì đặt hành vi đúng vào lớp chứa dữ liệu đó.
- Nhầm ký hiệu UML: `-` là `private`, `+` là `public`, `#` là `protected`.

---

## Bài 2.2: Class (Lớp) là gì?

### 1. Nó là gì?
**Class** giống như **bản thiết kế** (hoặc cái khuôn làm bánh). Nó mô tả một thực thể sẽ có những dữ liệu nào và làm được những việc gì — nhưng bản thân cái bản vẽ chưa phải là đồ vật thật.

### 2. Dùng để làm gì?
Định nghĩa một kiểu dữ liệu mới do chính bạn thiết kế (bên cạnh `int`, `double`, `String`).

### 3. Tại sao cần nó?
Java không thể biết sẵn mô hình "Hóa đơn", "Vé công viên" hay "Xe cho thuê". `class` giúp bạn tự định nghĩa khuôn mẫu phù hợp với bài toán.

### 4. Cách sử dụng?
```java
class TenLop {
    // Khai báo các thuộc tính (dữ liệu)
    // Khai báo các phương thức (hành vi)
}
```
Quy ước đặt tên class: **PascalCase** (viết hoa chữ cái đầu mỗi từ, ví dụ `BankCard`, `Book`).

### 5. Ví dụ thực tế
```java
class Phone {
    String brand;
    double price;
}
```
- `class Phone`: tạo một bản thiết kế tên là `Phone`.
- Hai dòng bên trong cho biết **mọi** chiếc điện thoại tạo từ khuôn này sẽ đều có `brand` và `price`.

### 6. Những lỗi người mới thường gặp
- Nghĩ khai báo `class Phone { ... }` là đã tạo ra 1 chiếc điện thoại có sẵn trong bộ nhớ (chưa hề có!).
- Đặt tên class viết thường (`class phone`) làm code khó phân biệt với tên biến.
- Viết `public class` cho nhiều lớp trong **cùng 1 file** → Java chỉ cho tối đa 1 `public class` và phải trùng tên file.

---

## Bài 2.3: Object (Đối tượng) là gì?

### 1. Nó là gì?
**Object** là một **sản phẩm cụ thể** được tạo ra từ bản thiết kế (`class`), có vùng nhớ riêng và giá trị dữ liệu riêng.

### 2. Dùng để làm gì?
Lưu trữ dữ liệu cụ thể (ví dụ `p1` là Samsung giá 15 triệu, `p2` là iPhone giá 25 triệu — cả hai đều cùng khuôn `Phone`).

### 3. Tại sao cần nó?
Một bản vẽ nhà có thể xây ra 100 căn nhà có màu sơn và chủ nhà khác nhau. Một class `Phone` cũng tạo ra bao nhiêu đối tượng độc lập tùy ý.

### 4. Cách sử dụng?
Khai báo biến mang kiểu tên lớp và tạo đối tượng (dùng `new` — chi tiết ở Bài 2.5). Truy cập thành viên bên trong bằng dấu chấm `.`.

### 5. Ví dụ thực tế
```java
public class TestPhone {
    public static void main(String[] args) {
        Phone p1 = new Phone();
        p1.brand = "Samsung";
        p1.price = 15000000;

        Phone p2 = new Phone();
        p2.brand = "iPhone";
        p2.price = 25000000;

        System.out.println(p1.brand + " - " + p1.price);
        System.out.println(p2.brand + " - " + p2.price);
    }
}
```
- `p1` và `p2` là 2 đối tượng hoàn toàn riêng biệt: sửa `p1.price` không ảnh hưởng gì tới `p2.price`.

### 6. Những lỗi người mới thường gặp
- Nhầm lẫn `Phone p1;` (mới chỉ khai báo cái "tay cầm" đang rỗng = `null`) với `new Phone()` (tạo ra vật thật).
- Nghĩ hai biến gán cho nhau `Phone p2 = p1;` sẽ copy ra 2 cái điện thoại riêng — thực tế cả hai đang cùng chỉ vào **1** chiếc điện thoại!

---

## Bài 2.4: Thuộc tính (Field) và Phương thức (Method)

### 1. Nó là gì?
- **Thuộc tính (field):** các biến nằm trực tiếp trong `class` (bên ngoài mọi phương thức), mô tả **trạng thái / thông tin** của đối tượng.
- **Phương thức (method):** các hàm nằm trong `class`, mô tả **hành động** của đối tượng (thường không có `static` — gọi là phương thức đối tượng).

### 2. Dùng để làm gì?
Thuộc tính giữ dữ liệu lâu dài của đối tượng; phương thức xử lý và tính toán trên chính dữ liệu đó.

### 3. Tại sao cần nó?
Mỗi đối tượng tự biết cách tính toán hoặc hiển thị thông tin của riêng mình thay vì bắt `main` phải đọc lẻ từng biến ra tính hộ.

### 4. Cách sử dụng?
- Thuộc tính tự có giá trị mặc định nếu không gán (`int` → `0`, `double` → `0.0`, `boolean` → `false`, `String` → `null`).
- Bên trong phương thức của class, gọi thẳng tên thuộc tính của chính đối tượng đó.

### 5. Ví dụ thực tế
```java
class Book {
    String title;
    int pages;
    int currentPage = 0; // giá trị mặc định tự chọn

    void readMore(int numPages) {
        if (numPages > 0 && currentPage + numPages <= pages) {
            currentPage += numPages;
        }
    }

    double getProgressPercent() {
        if (pages == 0) return 0.0;
        return (double) currentPage / pages * 100.0;
    }
}
```
- Dòng 2–4: 3 thuộc tính của mỗi quyển sách.
- Dòng 6–10: Phương thức thay đổi trạng thái `currentPage` có kiểm tra hợp lệ.
- Dòng 12–15: Phương thức trả về phần trăm đã đọc (chú ý tránh chia cho `0` và ép `(double)` để không chia nguyên).

### 6. Những lỗi người mới thường gặp
- Viết nhầm `static` cho thuộc tính hoặc phương thức xử lý dữ liệu riêng của từng đối tượng.
- Nghĩ thuộc tính chưa gán sẽ báo lỗi như biến cục bộ — thực ra Java tự gán mặc định (`0`, `0.0`, `false`, `null`), nhưng `null` dễ gây lỗi nếu gọi `.length()` hay `.equals()`.

---

## Bài 2.5: Tạo đối tượng bằng từ khóa `new`

### 1. Nó là gì?
`new` là toán tử cấp phát bộ nhớ trên vùng nhớ *Heap* để tạo ra một đối tượng thật sự từ class, sau đó trả về địa chỉ tham chiếu cho biến.

### 2. Dùng để làm gì?
Khởi sinh đối tượng để bạn có thể gán thuộc tính và gọi phương thức.

### 3. Tại sao cần nó?
Không có `new`, biến đối tượng chỉ có giá trị `null` (không trỏ tới đâu cả).

### 4. Cách sử dụng?
```java
TenLop tenBien = new TenLop();
```
(Hoặc có truyền tham số nếu class có constructor có tham số.)

### 5. Ví dụ thực tế
```java
public class TaoDoiTuong {
    public static void main(String[] args) {
        Book b1 = new Book();     // Tạo quyển sách thật thứ 1
        b1.title = "Lap trinh Java";
        b1.pages = 200;
        b1.readMore(50);
        System.out.printf("Da doc: %.1f%%%n", b1.getProgressPercent());

        Book b2 = null;           // Chưa tạo đối tượng!
        // b2.readMore(10);       // Nếu mở dòng này -> NullPointerException!
    }
}
```
- Dòng 3: `Book b1` khai báo biến tham chiếu; `new Book()` tạo vùng nhớ thật; `=` nối `b1` tới đối tượng vừa tạo.
- Dòng 9–10: Gọi phương thức trên biến `null` sẽ làm chương trình crash ngay lúc chạy.

### 6. Những lỗi người mới thường gặp
- Quên `new`, để biến bằng `null` rồi chấm gọi phương thức → `NullPointerException`.
- Dùng dấu `new` nhưng quên cặp ngoặc tròn `()` ở cuối.

---

## Bài 2.6: Constructor (Phương thức khởi tạo)

### 1. Nó là gì?
**Constructor** là một phương thức đặc biệt chạy **tự động đúng 1 lần** ngay khoảnh khắc bạn viết `new TenLop(...)`.

### 2. Dùng để làm gì?
Khởi tạo giá trị ban đầu hợp lệ cho các thuộc tính của đối tượng ngay lúc nó vừa "chào đời".

### 3. Tại sao cần nó?
Nếu không có constructor, tạo 1 đối tượng có 4 thuộc tính bạn phải viết 5 dòng (1 dòng `new` + 4 dòng gán), rất dễ quên gán 1 trường nào đó.

### 4. Cách sử dụng? (2 quy tắc bắt buộc)
1. Tên constructor **giống hệt tên class** (phân biệt hoa/thường).
2. **Không có kiểu trả về** — thậm chí không được viết `void`!

### 5. Ví dụ thực tế
```java
class Product {
    String code;
    double price;

    // Constructor: trùng tên Product, KHÔNG có void hay kiểu trả về
    Product(String c, double p) {
        code = c;
        if (p > 0) {
            price = p;
        }
    }
}
```
Khi gọi `Product pr = new Product("P01", 50.0);`:
- Java tạo vùng nhớ cho `Product`, rồi chạy ngay constructor để gán `code = "P01"` và `price = 50.0`.

### 6. Những lỗi người mới thường gặp
- Viết nhầm `void Product(...)` → biến nó thành method thường chứ **không còn là constructor**!
- Viết tên constructor sai chữ hoa/thường so với tên class.
- Tưởng có thể gọi lại constructor như hàm thường (`pr.Product(...)`) — không được! Nó chỉ chạy qua `new` (hoặc `this(...)`/`super(...)`).

---

## Bài 2.7: Constructor không tham số và có tham số (+ gọi nhau bằng `this(...)`)

### 1. Nó là gì?
Một class có thể có **nhiều constructor** khác nhau về số lượng hoặc kiểu tham số (ví dụ 1 cái không tham số để tạo mặc định, 1 cái có đủ tham số để tạo nhanh).

### 2. Dùng để làm gì?
Tạo linh hoạt đối tượng theo nhiều tình huống: lúc chưa có dữ liệu thì dùng constructor rỗng, lúc có sẵn dữ liệu thì truyền thẳng vào constructor đầy đủ.

### 3. Tại sao cần nó?
**Quy tắc cực quan trọng của Java:**
- Nếu bạn **không viết** constructor nào → Java tự tặng 1 constructor mặc định rỗng `TenLop() {}`.
- Nếu bạn **đã viết** ít nhất 1 constructor có tham số → Java **tắt** constructor mặc định rỗng! Muốn dùng `new TenLop()` bạn **phải tự viết thêm**.

### 4. Cách sử dụng?
- Constructor này có thể gọi lại constructor khác **trong cùng class** bằng `this(...)`.
- **`this(...)` bắt buộc phải đứng ở dòng đầu tiên** trong constructor.

### 5. Ví dụ thực tế
```java
class Laptop {
    String brand;
    int ramGB;
    double price;

    // 1. Constructor không tham số (giá trị mặc định)
    Laptop() {
        brand = "Unknown";
        ramGB = 8;
        price = 0.0;
    }

    // 2. Constructor 2 tham số
    Laptop(String b, int r) {
        brand = b;
        ramGB = r;
    }

    // 3. Constructor 3 tham số, gọi lại constructor 2 tham số
    Laptop(String b, int r, double p) {
        this(b, r); // PHẢI đứng ở dòng đầu tiên!
        if (p > 0) {
            price = p;
        }
    }
}
```
- `new Laptop()` → chạy cái (1).
- `new Laptop("Dell", 16)` → chạy cái (2).
- `new Laptop("Asus", 16, 20000)` → chạy cái (3), dòng `this(b, r)` nhảy qua (2) gán `brand` và `ramGB`, rồi quay về gán `price`.

### 6. Những lỗi người mới thường gặp
- Viết constructor có tham số xong gọi `new Laptop()` bị báo lỗi biên dịch (vì quên tự viết constructor không tham số!).
- Đặt `this(...)` ở dòng thứ 2 → lỗi biên dịch (`call to this must be first statement in constructor`).
- Gọi vòng lặp vô tận (constructor A gọi `this(...)` B, B gọi lại `this(...)` A).

---

## Bài 2.8: Từ khóa `this`

### 1. Nó là gì?
`this` nghĩa là **"chính đối tượng hiện tại đang gọi đoạn code này"**.

### 2. Dùng để làm gì?
- Phân biệt giữa **thuộc tính của class** và **tham số trùng tên** (`this.name = name;`).
- Gọi constructor khác trong cùng class (`this(...)` như Bài 2.7).
- Gọi phương thức của chính đối tượng (`this.getPrice()`).

### 3. Tại sao cần nó?
Khi viết constructor hoặc setter, đặt tên tham số giống hệt thuộc tính (như `name`, `price`) rất tự nhiên và dễ đọc. Nếu không có `this.`, Java hiểu bạn đang gán tham số cho chính nó!

### 4. Cách sử dụng?
`this.tenThuocTinh` luôn chỉ về thuộc tính của đối tượng; `tenThuocTinh` đứng một mình (khi bị trùng tên) sẽ chỉ về tham số gần nhất.

### 5. Ví dụ thực tế
```java
class Dog {
    String name;
    int age;

    Dog(String name, int age) {
        this.name = name; // thuộc tính name = tham số name
        this.age = age;   // thuộc tính age = tham số age
    }

    void bark() {
        System.out.println(this.name + " sua: Gau gau!");
    }
}
```
- Nếu viết nhầm `name = name;`, thuộc tính `this.name` vẫn là `null`!

### 6. Những lỗi người mới thường gặp
- Quên `this.` khi tham số trùng tên với thuộc tính → chương trình vẫn biên dịch bình thường nhưng dữ liệu toàn `null` hoặc `0`!
- Dùng `this` bên trong phương thức **`static`** → lỗi biên dịch (vì `static` không gắn với đối tượng cụ thể nào).

---

## Bài 2.9: Access Modifier — `private`, `public`, `protected` (và mặc định)

### 1. Nó là gì?
Là từ khóa **kiểm soát quyền truy cập** đứng trước class, thuộc tính, constructor hoặc phương thức.

### 2. Dùng để làm gì?
Quyết định "ai được phép nhìn thấy và sửa đổi" dữ liệu/phương thức của class.

### 3. Tại sao cần nó?
Không phải dữ liệu nào cũng nên cho bên ngoài sửa trực tiếp (ví dụ: không được để code bên ngoài gán thẳng `soDu = -999999;`).

### 4. Cách sử dụng? (Bảng quyền truy cập — từ chặt đến lỏng)

| Từ khóa | Ký hiệu UML | Cùng class | Cùng thư mục/package | Lớp con (khác gói) | Nơi khác bất kỳ |
| :--- | :---: | :---: | :---: | :---: | :---: |
| `private` | `-` | Có | Không | Không | Không |
| *(không ghi gì — default)* | `~` | Có | Có | Không | Không |
| `protected` | `#` | Có | Có | Có | Không |
| `public` | `+` | Có | Có | Có | Có |

### 5. Ví dụ thực tế
```java
class BankCard {
    private double balance;      // Che giấu: bên ngoài KHÔNG được sửa trực tiếp
    protected String owner;      // Lớp con kế thừa có thể truy cập
    public String bankName;      // Ai cũng đọc/ghi được

    public BankCard(String owner, double balance) {
        this.owner = owner;
        if (balance >= 0) {
            this.balance = balance;
        }
    }
}
```
Nếu ở `main` (lớp khác) viết `card.balance = -500;` → trình biên dịch **chặn ngay** vì `balance` là `private`.

### 6. Những lỗi người mới thường gặp
- Đặt thuộc tính `public` theo thói quen làm mất an toàn dữ liệu.
- Đặt constructor là `private` khiến `new TenLop()` bên ngoài báo lỗi.
- Khi dùng sơ đồ UML trong đề thi, quên dùng đúng `protected` (ký hiệu `#`) khi đề yêu cầu lớp con truy cập trực tiếp thuộc tính cha.

---

## Bài 2.10: Getter và Setter (kèm kiểm tra dữ liệu — Validation)

### 1. Nó là gì?
- **Getter (`get...()`):** phương thức `public` để **đọc** giá trị của thuộc tính `private`.
- **Setter (`set...(giaTri)`):** phương thức `public` để **gán / thay đổi** giá trị của thuộc tính `private`, thường kèm `if` kiểm tra hợp lệ.

### 2. Dùng để làm gì?
Làm "người gác cổng" cho thuộc tính `private`: cho phép bên ngoài đọc/ghi nhưng phải đi qua luật kiểm tra do bạn đặt ra.

### 3. Tại sao cần nó?
Trong đề thi BKT2 (các bài 5.1–5.7), gần như bài nào cũng chấm rất kỹ các trường hợp biên của **setter**.

### 4. Cách sử dụng? — Hai mẫu kiểm tra dữ liệu rất hay gặp!

Hãy **đọc kỹ từng chữ của đề bài** để chọn đúng 1 trong 2 mẫu sau:
- **Mẫu A — Sai thì GIỮ NGUYÊN giá trị cũ (không làm gì cả):**
  ```java
  public void setScore(double score) {
      if (score >= 0.0 && score <= 10.0) {
          this.score = score;
      }
      // Không có else -> giá trị cũ được giữ nguyên!
  }
  ```
- **Mẫu B — Sai thì ĐẶT VỀ giá trị mặc định (ví dụ `0` hoặc `0.0`):**
  ```java
  public void setQuantity(int quantity) {
      if (quantity > 0) {
          this.quantity = quantity;
      } else {
          this.quantity = 0; // đặt lại về 0
      }
  }
  ```
*(Ngoài ra, nên gọi lại setter ngay bên trong constructor để tránh viết lặp lại điều kiện kiểm tra!)*

### 5. Ví dụ thực tế
```java
class Thermostat {
    private double temp = 25.0; // mặc định 25 độ C

    public Thermostat(double temp) {
        setTemp(temp); // gọi lại setter để kiểm tra hợp lệ ngay từ đầu
    }

    public double getTemp() {
        return this.temp;
    }

    public void setTemp(double temp) {
        if (temp >= 16.0 && temp <= 32.0) {
            this.temp = temp;
        }
    }
}
```
- Nếu gọi `t.setTemp(100.0);`, điều kiện sai nên nhiệt độ vẫn an toàn ở `25.0`.

### 6. Những lỗi người mới thường gặp
- **Đọc nhầm đề** giữa Mẫu A (*không đổi giá trị*) và Mẫu B (*đặt về 0 / 0.0*).
- Quên gọi `set...()` trong constructor (viết `this.temp = temp;` thẳng nên dữ liệu sai lọt qua cửa constructor!).
- Sai dấu `<` / `>` thành `<=` / `>=` ở giá trị biên.
- Viết sai quy tắc đặt tên getter/setter (đề yêu cầu `getPrice()` nhưng viết `getprice()`).

---

## Bài 2.11: Encapsulation (Tính đóng gói)

### 1. Nó là gì?
**Encapsulation** là nguyên lý đầu tiên trong 4 tính chất OOP: **che giấu dữ liệu bên trong (`private`)** và chỉ cho phép tương tác qua **giao diện công khai có kiểm soát (`public` constructor, getter, setter, phương thức nghiệp vụ)**.

### 2. Dùng để làm gì?
Bảo vệ tính toàn vẹn dữ liệu của đối tượng (như nhiệt độ không vượt quá giới hạn, số tiền nạp/rút không âm).

### 3. Tại sao cần nó?
Giúp thay đổi cách lưu trữ bên trong lớp mà không làm hỏng code ở nơi khác đang gọi getter/setter của lớp.

### 4. Cách sử dụng?
Tổng hợp 3 bước đã học ở Bài 2.8 – 2.10:
1. Đặt thuộc tính là `private`.
2. Cung cấp constructor / getter / setter / phương thức nghiệp vụ `public`.
3. Đặt kiểm tra tính hợp lệ ngay trong setter (và gọi setter từ constructor).

### 5. Ví dụ thực tế
Một chiếc ví điện tử `Wallet`: thuộc tính `private double money;` — không ai có thể tự sửa `wallet.money = -1000;`. Mọi thao tác cộng/trừ tiền bắt buộc phải đi qua phương thức `addMoney(double amount)` và `pay(double amount)` có kiểm tra số dương và đủ số dư.

### 6. Những lỗi người mới thường gặp
- Tưởng cứ có `private` là xong đóng gói, nhưng lại viết hàm `setMoney` gán thẳng không kiểm tra bất kỳ điều kiện nào.

---

## Bài 2.12: `static` trong Class

### 1. Nó là gì?
- **Thuộc tính `static` (biến lớp):** chỉ có **1 bản duy nhất** dùng chung cho **tất cả** các đối tượng tạo ra từ class đó.
- **Phương thức `static` (phương thức lớp):** phương thức làm việc chung của cả lớp, gọi thẳng qua `TenLop.tenPhuongThuc(...)` mà không cần đối tượng.

### 2. Dùng để làm gì?
Lưu thông tin chung (ví dụ: tên cửa hàng chung cho mọi hóa đơn, lãi suất chung, bộ đếm số đối tượng đã tạo).

### 3. Tại sao cần nó?
Nếu có 1000 sản phẩm cùng chung 1 tên cửa hàng, thay đổi 1 lần biến `static` là cả 1000 sản phẩm đều tự động cập nhật theo.

### 4. Cách sử dụng?
```java
class TenLop {
    static String thongTinChung = "GiaTriBanDau";

    static void doiThongTinChung(String giaTriMoi) {
        thongTinChung = giaTriMoi;
    }
}
```
Khi gọi từ ngoài: `TenLop.doiThongTinChung("Moi");`

### 5. Ví dụ thực tế
```java
class Member {
    private String name;
    static String clubName = "IT Club"; // Dùng chung cho MỌI Member

    Member(String name) {
        this.name = name;
    }

    static void changeClub(String newClub) {
        clubName = newClub;
    }

    void show() {
        System.out.println(name + " - " + clubName);
    }
}
```
Khi chạy:
```java
Member m1 = new Member("An");
Member m2 = new Member("Binh");
m1.show();                    // An - IT Club
m2.show();                    // Binh - IT Club
Member.changeClub("Java Club");
m1.show();                    // An - Java Club
m2.show();                    // Binh - Java Club
```
- Thay đổi qua `Member.changeClub(...)` **đồng loạt** đổi tên câu lạc bộ của cả `m1` lẫn `m2`!

### 6. Những lỗi người mới thường gặp
- Trong phương thức `static`, cố dùng `this.clubName` hoặc truy cập thuộc tính **không `static`** (như `this.name`) → lỗi biên dịch!
- Quên từ khóa `static` trên thuộc tính hoặc phương thức khi đề yêu cầu dùng chung cho cả lớp.

---

## Bài 2.13: Phương thức `toString()` và `@Override`

### 1. Nó là gì?
`toString()` là phương thức đặc biệt có sẵn ở mọi đối tượng trong Java, trả về **một chuỗi mô tả đối tượng đó**. Khi bạn viết `System.out.println(obj);`, Java **tự động gọi** `obj.toString()`.

### 2. Dùng để làm gì?
Thay vì in ra dòng khó hiểu kiểu `Phone@3f99bd52`, bạn tự quyết định đối tượng in ra trông đẹp và đúng định dạng đề bài.

### 3. Tại sao cần nó?
Trong đề cương BKT2 (5.3, 5.4, 5.5, 5.7, 5.8, 5.9, 5.10, 6.1, 6.3, 6.4), gần như bài nào cũng chấm bằng `System.out.println(doiTuong);`.

### 4. Cách sử dụng?
- Chữ ký **bắt buộc chính xác**: `public String toString()` (nhớ có chữ `public` và trả về `String`!).
- Nên gắn chú thích `@Override` ở dòng trên để trình biên dịch tự kiểm tra bạn gõ đúng tên phương thức (tránh gõ nhầm `tostring()` chữ `s` thường!).
- Bên trong `toString()` chỉ **`return` chuỗi**, **không** gọi `System.out.println(...)`.

### 5. Ví dụ thực tế
```java
class Item {
    private String name;
    private double price;

    public Item(String name, double price) {
        this.name = name;
        this.price = price;
    }

    @Override
    public String toString() {
        return String.format("%s: $%.2f", name, price);
    }
}
```
Khi chạy `Item it = new Item("Mouse", 12.5); System.out.println(it);` → in thẳng: `Mouse: $12.50`.

### 6. Những lỗi người mới thường gặp
- Viết `tostring()` chữ `s` thường → không được gọi tự động khi `println(obj)`! (Có `@Override` sẽ bắt lỗi này ngay.)
- Thiếu `public` trước `String toString()` → lỗi biên dịch (`attempting to assign weaker access privileges`).
- In thừa/thiếu dấu cách, dấu phẩy so với format đề bài yêu cầu.

---

## Bài 2.14: Mảng đối tượng (`ClassName[]`)

### 1. Nó là gì?
Là mảng chứa **các tham chiếu tới đối tượng** của một class (thay vì chứa `int` hay `double`).

### 2. Dùng để làm gì?
Lưu trữ danh sách nhiều đối tượng khi biết trước số lượng `n` (ví dụ `Phone[] arr = new Phone[n];`).

### 3. Tại sao cần nó?
Kết hợp giữa mảng (duyệt bằng vòng lặp) và OOP (mỗi phần tử đóng gói trọn thông tin 1 thực thể).

### 4. Cách sử dụng? (2 bước bắt buộc!)
- **Bước 1:** Tạo mảng → `Phone[] arr = new Phone[n];` *(Lúc này mọi ô `arr[0], arr[1], ...` đều đang là **`null`**, chưa có chiếc điện thoại nào!)*
- **Bước 2:** Trong vòng lặp, tạo từng đối tượng bằng `new` rồi đặt vào từng ô: `arr[i] = new Phone(...);`.

### 5. Ví dụ thực tế
```java
public class MangDoiTuong {
    public static void main(String[] args) {
        Item[] cart = new Item[2];          // Bước 1: tạo kệ 2 ngăn (còn trống/null)

        cart[0] = new Item("Pen", 1.5);     // Bước 2: đặt đối tượng vào ngăn 0
        cart[1] = new Item("Notebook", 4.0);

        for (int i = 0; i < cart.length; i++) {
            System.out.println(cart[i]);    // tự gọi Item.toString()
        }
    }
}
```

### 6. Những lỗi người mới thường gặp
- Chỉ làm Bước 1 (`Item[] cart = new Item[2];`) rồi gọi ngay `cart[0].toString()` → **`NullPointerException`!**
- Dùng `cart.length()` có ngoặc tròn (mảng luôn dùng `.length`).

---

## Bài 2.15: `ArrayList` và `List`

### 1. Nó là gì?
`ArrayList` là **danh sách động** có sẵn trong Java (`java.util.ArrayList`) — khác mảng thường ở chỗ nó **tự co giãn kích thước** khi bạn thêm hoặc xóa phần tử. `List` là kiểu giao diện cha đại diện cho danh sách (`java.util.List`).

### 2. Dùng để làm gì?
Quản lý tập hợp đối tượng khi cần **thêm mới**, **xóa theo điều kiện**, hoặc **chưa biết trước số lượng**.

### 3. Tại sao cần nó?
Trong mảng thường, muốn xóa 1 phần tử ở giữa bạn phải tự dời các phần tử sau lên rất cực. `ArrayList` làm sẵn hết bằng `.add()`, `.remove()`, `.size()`, `.get()`.

### 4. Cách sử dụng?
1. Import ở đầu file:
   ```java
   import java.util.List;
   import java.util.ArrayList;
   ```
2. Khởi tạo: `List<Item> list = new ArrayList<>();` (hoặc `ArrayList<Item> list = new ArrayList<>();`).
3. Các thao tác cốt lõi:
   - Thêm vào cuối: `list.add(item);`
   - Lấy phần tử tại vị trí `i`: `list.get(i)`
   - Số lượng phần tử: `list.size()` *(có ngoặc `()`!)*
   - Xóa theo vị trí `i`: `list.remove(i);`
   - Duyệt `for-each`: `for (Item x : list) { ... }`

*(Lưu ý: Trong ngoặc nhọn `<...>` của `ArrayList` không dùng kiểu nguyên thủy `int`, `double`, mà dùng lớp đối tượng như `Integer`, `Double`, `String`, `Item`...)*

### 5. Ví dụ thực tế
```java
import java.util.List;
import java.util.ArrayList;

public class ViDuArrayList {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>();
        names.add("An");
        names.add("Binh");
        names.add("Chi");

        System.out.println("So phan tu: " + names.size());
        System.out.println("Phan tu dau: " + names.get(0));

        // Xóa "Binh" an toàn bằng vòng lặp chỉ số i (KHÔNG xóa trong for-each!)
        for (int i = 0; i < names.size(); i++) {
            if (names.get(i).equals("Binh")) {
                names.remove(i);
                break; // nếu chỉ xóa 1 phần tử đầu tiên khớp
            }
        }

        for (String name : names) {
            System.out.println(name);
        }
    }
}
```

### 6. Những lỗi người mới thường gặp
- Quên `import java.util.List;` hoặc `import java.util.ArrayList;`.
- Dùng `list.length` (sai!) hoặc `list[i]` (sai!) thay vì `list.size()` và `list.get(i)`.
- **Xóa phần tử ngay bên trong vòng lặp `for-each`** → văng lỗi `ConcurrentModificationException`! (Khi cần xóa, dùng vòng `for (int i = 0; ...)` + `break`, hoặc duyệt ngược `for (int i = list.size() - 1; i >= 0; i--)`.)

---

## Bài tập tự luyện Giai đoạn 2 (Không lời giải mẫu)

1. **Bài tập 2A (Class, Constructor, `this`, Getter/Setter validation):**
   Tạo lớp `CircleBox` (hộp tròn) có `private double radius` (mặc định `1.0`). Viết constructor không tham số, constructor 1 tham số (gọi `setRadius`), getter/setter sao cho `0.0 < radius <= 50.0` (nếu sai giữ nguyên giá trị cũ), phương thức `getArea()`, và `toString()`. Viết `main` test biên `0.0`, `-3.0`, `50.0`, `50.1`.
2. **Bài tập 2B (`static`):**
   Tạo lớp `TicketCounter` có `private String guestName` và `static double fee = 10.0`. Viết phương thức `static void setFee(double newFee)` (chỉ đổi khi `newFee >= 0`). Tạo 2 đối tượng, đổi phí qua tên lớp rồi in cả 2 để kiểm chứng cả hai đều nhận phí mới.
3. **Bài tập 2C (Mảng đối tượng + `ArrayList`):**
   Tạo lớp `Course` (`code`, `name`, `credits`). Đọc `n` dòng cách nhau bằng `"\t"`, lưu vào `ArrayList<Course>`, in toàn bộ, tính tổng số tín chỉ, rồi xóa 1 môn học theo `code` nhập vào và in lại danh sách.

> **Sẵn sàng qua Giai đoạn 3 khi:** Bạn vẽ được sơ đồ lớp UML 3 ngăn (`+`, `-`, `#`), phân biệt rõ thuộc tính riêng vs `static`, xử lý chuẩn validation trong setter & constructor, và dùng thành thạo `ArrayList` (thêm/duyệt/xóa an toàn).
