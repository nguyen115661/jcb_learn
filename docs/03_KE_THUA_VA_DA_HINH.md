# Giai Đoạn 3: Kế Thừa, Trừu Tượng Và Đa Hình (11 Bài)

> **Điều kiện trước khi học:** Đã nắm vững Giai đoạn 2 (`02_LAP_TRINH_HUONG_DOI_TUONG.md`): Class/Object, constructor, `this`, access modifier, getter/setter, `toString()`, `ArrayList`.
>
> **Lưu ý:** Toàn bộ ví dụ trong tài liệu này dùng lớp độc lập (`Animal`/`Dog`/`Cat`, `Staff`/`FullTimeStaff`/`PartTimeStaff`, `Appliance`...) — **không** giải sẵn các bài trong đề thi BKT2.
>
> **Điểm bổ sung quan trọng:** Bài **3.7 (`abstract class` & `abstract method`)** được thêm vào để bạn xử lý trọn vẹn Câu 1 + Câu 2 trong `googlehomework.txt`.

---

## Bài 3.1: Tại sao cần kế thừa? (+ Ký hiệu UML `—▷`)

### 1. Nó là gì?
**Kế thừa** (*Inheritance*) là cơ chế cho phép một class mới **thừa hưởng** lại các thuộc tính và phương thức đã có của một class khác, rồi chỉ cần viết thêm hoặc chỉnh sửa phần khác biệt của riêng nó.

### 2. Dùng để làm gì?
Tái sử dụng code chung và thể hiện mối quan hệ **"là một"** (*is-a*): `Dog` **là một** `Animal`; `FullTimeStaff` **là một** `Staff`.

### 3. Tại sao cần nó?
Giả sử có 3 loại nhân sự đều có mã, tên, năm sinh và phương thức in thông tin cơ bản. Không có kế thừa, bạn phải copy-paste code chung đó sang cả 3 class — lúc cần sửa 1 chỗ phải sửa cả 3.

### 4. Cách sử dụng? — Ký hiệu kế thừa trong sơ đồ UML
Mũi tên có **đầu tam giác rỗng** chỉ từ **lớp con lên lớp cha**:

```text
          ┌───────────────┐
          │    Animal     │  ← Lớp cha (Superclass)
          ├───────────────┤
          │ # name: String│
          ├───────────────┤
          │ + speak():void│
          └───────────────┘
                  △
                  │
        ┌─────────┴─────────┐
   ┌─────────┐         ┌─────────┐
   │   Dog   │         │   Cat   │  ← Lớp con (Subclass)
   └─────────┘         └─────────┘
```

### 5. Ví dụ thực tế
Mọi con vật (`Animal`) đều có `name` và biết ăn (`eat()`). `Dog` chỉ cần thêm hành vi sủa (`bark()`), không phải khai báo lại `name` hay `eat()`.

### 6. Những lỗi người mới thường gặp
- Lạm dụng kế thừa khi không có quan hệ *"là một"* (ví dụ bắt `Order` kế thừa `Product` — sai bản chất! Khi một lớp **chứa** lớp kia thì dùng thuộc tính/danh sách, không dùng kế thừa).
- Vẽ ngược chiều mũi tên UML (phải trỏ **từ con lên cha**!).

---

## Bài 3.2: Từ khóa `extends`

### 1. Nó là gì?
`extends` là từ khóa trong Java dùng để khai báo mối quan hệ kế thừa giữa lớp con và lớp cha.

### 2. Dùng để làm gì?
Kết nối lớp con với lớp cha để lớp con thừa hưởng các thành viên `public` và `protected` (và default nếu cùng package).

### 3. Tại sao cần nó?
Cho trình biên dịch biết class nào kế thừa class nào.

### 4. Cách sử dụng?
```java
class LopCon extends LopCha {
    // chỉ viết thêm thuộc tính/phương thức riêng hoặc ghi đè phương thức cha
}
```
> **Quy tắc của Java:** Java chỉ cho **đơn kế thừa** (1 lớp con chỉ được `extends` tối đa **1** lớp cha trực tiếp).

### 5. Ví dụ thực tế
```java
class Animal {
    protected String name;

    public Animal(String name) {
        this.name = name;
    }

    public void eat() {
        System.out.println(name + " dang an.");
    }
}

class Dog extends Animal {
    public Dog(String name) {
        super(name); // gọi constructor lớp cha (giải thích ở Bài 3.4)
    }

    public void bark() {
        System.out.println(name + " sua: Gau gau!");
    }
}
```
- `Dog` không cần viết lại thuộc tính `name` hay phương thức `eat()`, vẫn dùng được bình thường nhờ `extends Animal`.

### 6. Những lỗi người mới thường gặp
- Cố `extends A, B` (Java không cho đa kế thừa class).
- Viết ngược thứ tự `class Animal extends Dog`.

---

## Bài 3.3: Lớp cha (Superclass) và Lớp con (Subclass)

### 1. Nó là gì?
- **Lớp cha:** chứa những đặc điểm và hành vi **chung nhất**.
- **Lớp con:** cụ thể hóa lớp cha, chứa thêm đặc điểm/hành vi **riêng**.

### 2. Dùng để làm gì?
Phân tách rõ phần dùng chung (ở cha) và phần chuyên biệt (ở con) khi thiết kế sơ đồ lớp.

### 3. Tại sao cần nó?
Thiết kế đúng giúp hệ thống dễ mở rộng: sau này thêm 1 loại mới (`Bird extends Animal`), bạn không cần đụng vào `Animal`, `Dog`, hay `Cat`.

### 4. Cách sử dụng? — Quy tắc truy cập giữa cha và con
- Lớp con **được** truy cập trực tiếp thành viên `public` và `protected` (`#`) của cha.
- Lớp con **không được** truy cập trực tiếp thành viên `private` (`-`) của cha — phải đi qua **getter/setter** của cha!
- Constructor **không** được kế thừa tự động.

### 5. Ví dụ thực tế
Nếu `Animal` đổi `private String name;` kèm `public String getName()`:
- Trong `Dog`, viết `System.out.println(name);` sẽ **báo lỗi biên dịch**.
- Phải viết `System.out.println(getName());` hoặc `super.getName()`.

### 6. Những lỗi người mới thường gặp
- Truy cập thẳng thuộc tính `private` của lớp cha trong lớp con.
- Quên rằng lớp con **không** tự có constructor có tham số của lớp cha.

---

## Bài 3.4: Từ khóa `super`

### 1. Nó là gì?
`super` là từ khóa giúp lớp con tham chiếu lên **lớp cha trực tiếp** của nó.

### 2. Dùng để làm gì?
- `super(...)`: gọi **constructor của lớp cha** để khởi tạo các thuộc tính chung.
- `super.tenPhuongThuc(...)`: gọi phiên bản gốc của phương thức ở lớp cha (rất hữu ích khi ghi đè mà vẫn muốn tái sử dụng phần in/tính của cha).

### 3. Tại sao cần nó?
Trước khi khởi tạo phần riêng của lớp con, Java bắt buộc phải khởi tạo xong phần chung của lớp cha.

### 4. Cách sử dụng?
- **`super(...)` bắt buộc phải nằm ở dòng đầu tiên** trong constructor của lớp con.
- Nếu bạn không tự viết `super(...)`, Java sẽ âm thầm chèn `super();` (gọi constructor rỗng của cha). Nếu cha không có constructor rỗng → báo lỗi biên dịch ngay!

### 5. Ví dụ thực tế
```java
class Device {
    protected String brand;

    public Device(String brand) {
        this.brand = brand;
    }

    public void showInfo() {
        System.out.print("Hang: " + brand);
    }
}

class SmartWatch extends Device {
    private boolean hasGPS;

    public SmartWatch(String brand, boolean hasGPS) {
        super(brand);       // PHẢI là dòng đầu tiên!
        this.hasGPS = hasGPS;
    }

    @Override
    public void showInfo() {
        super.showInfo();   // gọi lại phần in của lớp cha
        System.out.println(", GPS: " + hasGPS);
    }
}
```
- Khi gọi `new SmartWatch("Garmin", true).showInfo();` → in ra: `Hang: Garmin, GPS: true`.

### 6. Những lỗi người mới thường gặp
- Quên gọi `super(...)` khi lớp cha **chỉ có constructor có tham số** → lỗi `constructor Device in class Device cannot be applied to given types`.
- Đặt `this.hasGPS = hasGPS;` trước `super(brand);` → lỗi biên dịch (`call to super must be first statement`).
- Quên `super.` khi gọi lại phương thức cùng tên ở cha (viết `showInfo()` thay vì `super.showInfo()` sẽ tự gọi lại chính nó vô tận → `StackOverflowError`!).

---

## Bài 3.5: Override (Ghi đè phương thức)

### 1. Nó là gì?
**Override** là việc lớp con viết lại **một phiên bản mới** cho phương thức đã có sẵn ở lớp cha (với **cùng tên, cùng danh sách tham số, cùng kiểu trả về**).

### 2. Dùng để làm gì?
Cho phép mỗi lớp con thể hiện hành vi **theo cách riêng của nó** (cùng lệnh `speak()` nhưng `Dog` sủa, `Cat` kêu meo meo).

### 3. Tại sao cần nó?
Là nền tảng trực tiếp của tính đa hình (Bài 3.8).

### 4. Cách sử dụng?
- Đặt `@Override` ngay phía trên phương thức ở lớp con.
- Mức truy cập của bản ghi đè không được chặt hơn bản ở lớp cha (ví dụ cha là `public` thì con cũng phải `public`).

### 5. Ví dụ thực tế
```java
class Animal {
    public void speak() {
        System.out.println("...");
    }
}

class Cat extends Animal {
    @Override
    public void speak() {
        System.out.println("Meo meo");
    }
}
```
- Dù cùng tên `speak()`, đối tượng `Cat` luôn phát ra `"Meo meo"`.

### 6. Những lỗi người mới thường gặp
- Đánh máy sai tên hàm hoặc sai kiểu tham số mà **không gắn `@Override`** → Java tưởng bạn viết 1 hàm mới hoàn toàn, không hề ghi đè!
- Hạ quyền truy cập từ `public` xuống default/private khi override.

---

## Bài 3.6: Overload (Nạp chồng phương thức)

### 1. Nó là gì?
**Overload** là việc trong **cùng một class** (hoặc kế thừa) có nhiều phương thức **cùng tên** nhưng **khác nhau về số lượng hoặc kiểu tham số**.

### 2. Dùng để làm gì?
Cho phép dùng chung 1 tên phương thức trực quan cho nhiều dạng đầu vào khác nhau (ví dụ `add(int, int)` và `add(double, double)`).

### 3. Tại sao cần nó?
Không phải đặt nhiều tên rườm rà kiểu `addTwoInts`, `addTwoDoubles`. Bạn thực ra đã gặp Overload khi viết nhiều constructor ở Bài 2.7!

### 4. Cách sử dụng? — Phân biệt nhanh Override vs Overload

| Tiêu chí | Override (Ghi đè) | Overload (Nạp chồng) |
| :--- | :--- | :--- |
| Vị trí | Ở **lớp con** ghi đè lớp cha | Thường ở **cùng 1 lớp** |
| Tên phương thức | Giống nhau | Giống nhau |
| Danh sách tham số | **Giống hệt nhau** | **Phải khác nhau** (số lượng hoặc kiểu) |
| Kiểu trả về | Giống nhau (hoặc kiểu con) | Có thể khác (nhưng *chỉ khác kiểu trả về* là không hợp lệ!) |
| Gắn `@Override`? | Nên có | Không |

### 5. Ví dụ thực tế
```java
class Calculator {
    public int add(int a, int b) {
        return a + b;
    }

    public int add(int a, int b, int c) {
        return a + b + c;
    }

    public double add(double a, double b) {
        return a + b;
    }
}
```
Java tự chọn đúng phiên bản dựa vào đối số bạn truyền khi gọi.

### 6. Những lỗi người mới thường gặp
- Tưởng chỉ cần đổi **kiểu trả về** (`int calc(int x)` và `double calc(int x)`) là Overload → **lỗi biên dịch!** Tham số phải khác nhau.
- Nhầm lẫn định nghĩa giữa Override và Overload khi trả lời lý thuyết.

---

## Bài 3.7: Lớp trừu tượng (`abstract class`) và phương thức trừu tượng (`abstract method`)

> *Kiến thức này cực kỳ quan trọng để giải **Câu 1 & Câu 2 trong Google Form**.*

### 1. Nó là gì?
- **`abstract class` (lớp trừu tượng):** là lớp cha mang tính khái quát, **không thể tạo đối tượng trực tiếp bằng `new`**.
- **`abstract method` (phương thức trừu tượng):** là phương thức chỉ có **khai báo tên/tham số/kiểu trả về**, **không có thân `{ ... }`** — kết thúc bằng dấu `;`.

### 2. Dùng để làm gì?
Đặt ra một **"bản hợp đồng"**: mọi lớp con kế thừa từ lớp trừu tượng này đều có thông tin chung, và **bắt buộc** phải tự cài đặt phương thức trừu tượng theo công thức riêng của mình.

### 3. Tại sao cần nó?
Hãy hình dung bài toán tính lương nhân sự (`Staff`). Không có công thức chung cho "một nhân viên chung chung" — chỉ có công thức cho nhân viên toàn thời gian (`FullTimeStaff`) và bán thời gian (`PartTimeStaff`). Đặt `Staff` là `abstract` ngăn người khác viết nhầm `new Staff(...)` và đảm bảo không lớp con nào "quên" viết hàm tính lương!

### 4. Cách sử dụng?
- Trong sơ đồ **UML**: tên lớp trừu tượng và phương thức trừu tượng thường được ghi **chữ nghiêng** hoặc gắn nhãn **`<<abstract>>`**.
- Trong code Java:
  ```java
  abstract class TenLopCha {
      // vẫn có thể có thuộc tính, constructor, getter/setter và phương thức thường!
      public abstract double tinhToan(); // KHÔNG có {} — kết thúc bằng ;
  }
  ```
- Lớp con **không** `abstract` kế thừa nó **bắt buộc** phải `@Override` toàn bộ các phương thức `abstract` của cha.

### 5. Ví dụ thực tế
```java
abstract class Staff {
    protected String name;

    public Staff(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    // Phương thức trừu tượng: mỗi loại nhân viên sẽ tính theo cách riêng
    public abstract double calculatePay();
    public abstract String getType();
}

class FullTimeStaff extends Staff {
    private double monthlySalary;

    public FullTimeStaff(String name, double monthlySalary) {
        super(name);
        this.monthlySalary = monthlySalary;
    }

    @Override
    public double calculatePay() {
        return monthlySalary;
    }

    @Override
    public String getType() {
        return "Full-Time";
    }
}

class PartTimeStaff extends Staff {
    private int hours;
    private double rate;

    public PartTimeStaff(String name, int hours, double rate) {
        super(name);
        this.hours = hours;
        this.rate = rate;
    }

    @Override
    public double calculatePay() {
        return hours * rate;
    }

    @Override
    public String getType() {
        return "Part-Time";
    }
}
```
- `new Staff("An")` → **lỗi biên dịch!** (không được tạo đối tượng từ lớp trừu tượng).
- Nhưng `Staff s = new FullTimeStaff("An", 1500);` → **hoàn toàn hợp lệ!** (Đa hình — Bài 3.8).

### 6. Những lỗi người mới thường gặp
- Quên từ khóa `abstract` ở dòng khai báo lớp khi bên trong có phương thức `abstract`.
- Viết nhầm dấu ngoặc `{}` cho phương thức `abstract` (phải kết thúc bằng `;`).
- Cố `new` trực tiếp lớp trừu tượng.
- Ở lớp con, quên cài đặt 1 trong các phương thức `abstract` của lớp cha.

---

## Bài 3.8: Polymorphism (Đa hình)

### 1. Nó là gì?
**Polymorphism** ("nhiều hình thái") là khả năng một **biến mang kiểu lớp cha** có thể trỏ tới bất kỳ **đối tượng lớp con** nào, và khi gọi một phương thức đã override, Java **tự chạy đúng phiên bản của đối tượng thật sự** ở thời điểm chạy (*runtime*).

### 2. Dùng để làm gì?
Viết một đoạn code duy nhất để xử lý đồng loạt nhiều loại đối tượng khác nhau mà không phải viết `if/else` phân loại thủ công.

### 3. Tại sao cần nó?
Xem ví dụ `Staff`: khi duyệt qua mảng/danh sách `Staff`, chỉ cần gọi 1 dòng `s.calculatePay()`, Java tự biết phần tử nào là `FullTimeStaff`, phần tử nào là `PartTimeStaff` để tính đúng công thức!

### 4. Cách sử dụng?
```java
LopCha bien = new LopCon(...);
bien.phuongThucDaOverride(); // Chạy code của LopCon!
```

### 5. Ví dụ thực tế
```java
public class DemoDaHinh {
    public static void main(String[] args) {
        Staff[] list = new Staff[2];
        list[0] = new FullTimeStaff("Lan", 1200);
        list[1] = new PartTimeStaff("Minh", 40, 10);

        for (Staff s : list) {
            System.out.println(s.getName() + " - " + s.getType() + " - " + s.calculatePay());
        }
    }
}
```
Kết quả:
```text
Lan - Full-Time - 1200.0
Minh - Part-Time - 400.0
```
- Cùng một lệnh `s.calculatePay()`, lần 1 ra `1200.0`, lần 2 ra `400.0`!

### 6. Những lỗi người mới thường gặp
- Nghĩ kiểu biến (`Staff`) quyết định code nào chạy — thực ra **kiểu đối tượng thật tạo bằng `new`** quyết định phương thức override nào chạy!
- Cố gọi phương thức **chỉ có ở lớp con** thông qua biến kiểu lớp cha (cần kiểm tra và ép kiểu ở Bài 3.9–3.10).

---

## Bài 3.9: Upcasting và Downcasting

### 1. Nó là gì?
- **Upcasting (ép kiểu lên):** đưa đối tượng lớp con gán vào biến kiểu lớp cha (tự động, luôn an toàn).
- **Downcasting (ép kiểu xuống):** ép một biến kiểu lớp cha trở lại kiểu lớp con cụ thể (phải viết tay `(LopCon) bien`, có rủi ro nếu đoán sai kiểu!).

### 2. Dùng để làm gì?
- Upcasting: gom nhiều đối tượng con vào chung 1 mảng/danh sách kiểu lớp cha.
- Downcasting: khi cần gọi **phương thức riêng chỉ tồn tại ở lớp con**.

### 3. Tại sao cần nó?
Biến `Animal a = new Dog("Lu");` chỉ "nhìn thấy" các phương thức của `Animal`. Muốn gọi phương thức riêng `bark()` của `Dog`, bạn phải ép `a` xuống `Dog`.

### 4. Cách sử dụng?
```java
Animal a = new Dog("Lu");    // Upcasting (tự động)
Dog d = (Dog) a;             // Downcasting (thủ công)
d.bark();
```

### 5. Ví dụ thực tế
Nếu `a` thực chất đang giữ một `Cat` nhưng bạn vẫn liều ép `Dog d = (Dog) a;`:
- Lúc biên dịch không báo lỗi.
- Lúc chạy sẽ crash ngay với lỗi **`ClassCastException`**!
Do đó trước khi Downcasting **luôn kiểm tra bằng `instanceof`** (Bài 3.10).

### 6. Những lỗi người mới thường gặp
- Ép kiểu xuống mù quáng không kiểm tra `instanceof` → `ClassCastException`.
- Nhầm thứ tự dấu ngoặc: viết `(Dog) a.bark()` (sai!) thay vì `((Dog) a).bark()`.

---

## Bài 3.10: Toán tử `instanceof`

### 1. Nó là gì?
`instanceof` là toán tử kiểm tra xem một đối tượng tại thời điểm chạy có **thực sự thuộc về một class** (hoặc lớp con của class đó) hay không. Kết quả trả về là `boolean` (`true` / `false`).

### 2. Dùng để làm gì?
- Lọc riêng các đối tượng thuộc 1 lớp con cụ thể trong danh sách hỗn hợp.
- Bảo vệ an toàn trước khi Downcasting.

### 3. Tại sao cần nó?
Chặn đứng lỗi `ClassCastException` khi duyệt danh sách đa hình.

### 4. Cách sử dụng?
```java
if (obj instanceof LopCon) {
    LopCon x = (LopCon) obj;
    // an toàn gọi các phương thức riêng của LopCon trên x
}
```

### 5. Ví dụ thực tế
```java
for (Staff s : list) {
    if (s instanceof PartTimeStaff) {
        PartTimeStaff pt = (PartTimeStaff) s;
        System.out.println("Part-time: " + pt.getName() + " = " + pt.calculatePay());
    }
}
```
- Nhánh `if` chỉ chạy với những phần tử thực sự là `PartTimeStaff`, bỏ qua `FullTimeStaff`.

### 6. Những lỗi người mới thường gặp
- Viết hoa nhầm chữ `instanceOf` (phải viết thường toàn bộ: **`instanceof`**!).
- Khi cần lọc chỉ đúng lớp con (ví dụ chỉ `PartTimeStaff`), quên kiểm tra `instanceof` nên in nhầm cả lớp cha.

---

## Bài 3.11: `ArrayList` / `List` chứa đối tượng thuộc nhiều lớp khác nhau

### 1. Nó là gì?
Là sự kết hợp mạnh nhất của OOP trong đề thi BKT2: dùng **`List<LopCha>`** (hoặc **`ArrayList<LopCha>`**) để lưu trữ, tính tổng, lọc, tìm kiếm và xóa nhiều loại đối tượng lớp con khác nhau trong cùng 1 danh sách.

### 2. Dùng để làm gì?
Đây chính là mô hình chuẩn của **Bài 6.3, 6.4, 6.5, 6.6, 6.7** và **Google Form Bài 2**.

### 3. Tại sao cần nó?
Không cần tách ra 3 danh sách riêng biệt (`listSach`, `listTapChi`, `listBao`). Chỉ cần 1 danh sách `ArrayList<TaiLieu>` là quản lý được tất cả.

### 4. Cách sử dụng? (4 mẫu thao tác vàng)
1. **Thêm linh hoạt:** `list.add(new SubClassA(...)); list.add(new SubClassB(...));`
2. **Duyệt đa hình / tính tổng:**
   ```java
   double total = 0;
   for (Staff s : list) {
       total += s.calculatePay();
   }
   ```
3. **Lọc theo loại lớp con:** dùng `if (s instanceof PartTimeStaff)`.
4. **Lọc theo thuộc tính hoặc xóa theo mã:**
   - Lọc: so sánh chuỗi bằng `.equals(...)` (không dùng `==`!).
   - Xóa theo mã: dùng vòng `for (int i = 0; i < list.size(); i++)`, khớp thì `list.remove(i); break;`.

### 5. Ví dụ thực tế
```java
import java.util.List;
import java.util.ArrayList;

public class QuanLyStaffDemo {
    public static void main(String[] args) {
        List<Staff> staffs = new ArrayList<>();
        staffs.add(new FullTimeStaff("An", 1500));
        staffs.add(new PartTimeStaff("Binh", 50, 12));
        staffs.add(new FullTimeStaff("Chi", 1800));

        double totalPay = 0;
        for (Staff s : staffs) {
            System.out.println(s.getName() + " - " + s.getType() + " - " + s.calculatePay());
            totalPay += s.calculatePay();
        }
        System.out.println("Total = " + totalPay);

        // Xóa theo tên "Binh" an toàn
        for (int i = 0; i < staffs.size(); i++) {
            if (staffs.get(i).getName().equals("Binh")) {
                staffs.remove(i);
                break;
            }
        }
        System.out.println("Con lai: " + staffs.size() + " nhan su.");
    }
}
```

### 6. Những lỗi người mới thường gặp
- Xóa phần tử ngay bên trong `for (Staff s : staffs)` → `ConcurrentModificationException`!
- So sánh mã hoặc tên bằng `==` thay vì `.equals(...)`.
- Quên `import java.util.List; import java.util.ArrayList;`.
- Quên in dòng tiêu đề khi danh sách sau khi lọc bị rỗng.

---

## Bài tập tự luyện Giai đoạn 3 (Không lời giải mẫu)

1. **Bài tập 3A (`abstract class` + đa hình):**
   Vẽ sơ đồ lớp UML rồi cài đặt:
   - Lớp trừu tượng `Appliance` (`protected String name`, phương thức trừu tượng `double getPowerCost(int hours)` và `String getCategory()`).
   - Lớp con `Fan` (chi phí = `hours * watt / 1000.0 * pricePerKwh`).
   - Lớp con `AirConditioner` (có thêm phí bảo dưỡng cố định cộng vào).
   - Trong `main`, tạo mảng `Appliance[]`, in bảng kê `<name> - <category> - <cost>`.
2. **Bài tập 3B (`List<LopCha>` + `instanceof` + xóa an toàn):**
   Dùng `ArrayList<Appliance>`:
   - In chỉ những đối tượng là `AirConditioner` có chi phí `> 50` (dùng `instanceof` và downcasting).
   - Xóa 1 thiết bị theo tên và in lại tổng chi phí.

> **Sẵn sàng bước vào Giai đoạn 4 (Luyện đề BKT2):** Mở [04_HUONG_DAN_LUYEN_DE_BKT2.md](./04_HUONG_DAN_LUYEN_DE_BKT2.md) và bắt đầu tự tay giải lần lượt các bài mà không nhìn lời giải!
