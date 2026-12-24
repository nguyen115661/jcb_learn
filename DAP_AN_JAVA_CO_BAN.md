# ĐÁP ÁN ĐỀ CƯƠNG JAVA CƠ BẢN

## PHẦN I - BÀI TẬP 5.1 ĐẾN 5.11

### Bài 5.1 - Hình chữ nhật có kích thước mặc định

- **Đề bài:** Tạo lớp `Rectangle` có hai thuộc tính `length`, `width` kiểu `double` mặc định `1.0`, các phương thức `getPerimeter()`, `getArea()`, getter/setter cho hai thuộc tính với kiểm tra `0.0 < giá trị < 20.0`.
- **Ghi chú nộp bài:** Chỉ nộp lớp `Rectangle` lên HTT (không nộp lớp `Main`).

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

### Bài 5.2 - Hình chữ nhật với hai phương thức khởi tạo

- **Đề bài:** Định nghĩa lớp `Rectangle` gồm `length`, `width` (`double`), `getPerimeter()`, `getArea()`, getter/setter có kiểm tra `0.0 < giá trị < 20.0`, constructor không tham số khởi tạo về `1.0`, và constructor `Rectangle(double l, double w)` gọi lại `setLength(l)` và `setWidth(w)`.
- **Ghi chú nộp bài:** Chỉ nộp lớp `Rectangle` lên HTT (không nộp lớp `Main`).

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

### Bài 5.3 - Tài khoản ngân hàng – bổ sung chức năng rút tiền

- **Đề bài:** Hoàn thiện phương thức `withdraw(double amount)` trong lớp `Account`: nếu `amount <= 0` thì không đổi số dư và in `"So tien rut khong hop le."`; nếu `amount > balance` thì không đổi số dư và in `"So tien rut vuot qua so du."`; ngược lại trừ `amount` khỏi `balance`.
- **Ghi chú nộp bài:** Chỉ nộp lớp `Account` lên HTT (không nộp lớp `AccountTest`).

```java
class Account {
    private String name;
    private double balance;

    public Account(String name, double balance) {
        this.name = name;
        if (balance > 0.0) {
            this.balance = balance;
        }
    }

    public void deposit(double depositAmount) {
        if (depositAmount > 0.0) {
            balance = balance + depositAmount;
        }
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

### Bài 5.4 - Hóa đơn bán thiết bị vi tính

- **Đề bài:** Hoàn thiện lớp `Invoice` với 4 thuộc tính `private` (`partNumber`, `description`, `quantity`, `price`), constructor 4 tham số, getter/setter (nếu `quantity <= 0` đặt về `0`; nếu `price <= 0` đặt về `0.0`), `getInvoiceAmount()` trả `quantity * price`, và `toString()`.
- **Ghi chú nộp bài:** Chỉ nộp lớp `Invoice` lên HTT (không nộp lớp `InvoiceTest`).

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

### Bài 5.5 - Nhân viên và lương tháng

- **Đề bài:** Hoàn thiện lớp `Employee` với 3 thuộc tính `private` (`firstName`, `lastName`, `monthlySalary`), constructor 3 tham số, getter/setter (nếu `monthlySalary <= 0` thì không đặt lại giá trị), và `toString()`.
- **Ghi chú nộp bài:** Chỉ nộp lớp `Employee` lên HTT (không nộp lớp `EmployeeTest`).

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

### Bài 5.6 - Ngày tháng năm – hiển thị kiểu Việt Nam

- **Đề bài:** Hoàn thiện lớp `Date` với 3 thuộc tính `private` (`day`, `month`, `year` kiểu `int`), constructor 3 tham số, getter/setter (không khởi tạo/không set nếu tham số không hợp lệ), và `displayDate()` hiển thị dạng `day/month/year`.
- **Ghi chú nộp bài:** Chỉ nộp lớp `Date` lên HTT (không nộp lớp `DateTest`). `displayDate()` dùng `System.out.print` để khớp các lệnh `System.out.println()` trong test.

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

### Bài 5.7 - Ngày tháng năm – phương thức toString()

- **Đề bài:** Giống Bài 5.6, thay `displayDate()` bằng phương thức `toString()` trả về chuỗi `day/month/year`.
- **Ghi chú nộp bài:** Chỉ nộp lớp `Date` lên HTT (không nộp lớp `DateTest`).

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

### Bài 5.8 - Tên trường dùng chung cho mọi sinh viên

- **Đề bài:** Thêm thuộc tính dùng chung `college` (`static String`, khởi tạo `"VIMARU"`) và phương thức dùng chung `static void changeCollege(String newCollege)` vào lớp `Student`.
- **Ghi chú nộp bài:** Chỉ nộp lớp `Student` lên HTT (không nộp lớp `StudentTest`).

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

### Bài 5.9 - Đọc danh sách sinh viên vào mảng Student[]

- **Đề bài:** Hoàn thiện chương trình đọc `n` sinh viên (các trường cách nhau bằng dấu Tab `\t`) vào mảng `Student[]` và in theo định dạng `Student(<id>, <name>, <isMale>, <email>)`.
- **Ghi chú nộp bài:** Lưu với tên file `StudentTest.java` và nộp toàn bộ chương trình.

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
        int n = Integer.parseInt(line.trim());
        Student[] arr = new Student[n];

        for (int i = 0; i < n; i++) {
            line = sc.nextLine();
            String[] tokens = line.split("\t");
            int id = Integer.parseInt(tokens[0].trim());
            String name = tokens[1];
            boolean isMale = Boolean.parseBoolean(tokens[2].trim());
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

### Bài 5.10 - Mảng Student[] với phương thức inputData()

- **Đề bài:** Hoàn thiện `toString()` (in giới tính là `Nam` hoặc `Nu`) và `inputData(Scanner sc)` (đọc 1 dòng tách bằng `\t`) trong lớp `Student`, lưu mảng `Student[]` và in ra màn hình.
- **Ghi chú nộp bài:** Lưu với tên file `StudentTest.java` và nộp toàn bộ chương trình.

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
        this.id = Integer.parseInt(tokens[0].trim());
        this.name = tokens[1];
        this.isMale = Boolean.parseBoolean(tokens[2].trim());
        this.email = tokens[3];
    }
}

public class StudentTest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine();
        int n = Integer.parseInt(line.trim());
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

### Bài 5.11

- **Tình trạng:** Không tồn tại trong tài liệu `Đề Cương_BKT2_Java.docx`. Tiêu đề trang 1 ghi *"Random trong 5.1 → 5.11"*, nhưng bảng cấu trúc ghi `5.1 → 5.10` và nội dung tài liệu chỉ có 10 bài từ `5.1` đến `5.10`.

---

## PHẦN II - BÀI TẬP 6.1 ĐẾN 6.7

### Bài 6.1 - Hình chữ nhật và hình vuông

- **Đề bài:** Cài đặt lớp cha `Rectangle` (`protected int length, width`, constructor, `getLength()`, `getWidth()`, `area()`, `toString()` dạng `Rectangle(<length>, <width>)`) và lớp con `Square extends Rectangle` (`private double diagonal`, constructor `Square(int side)` gọi `super(side, side)` và `diagonal = side * 1.4142`, `getSide()`, `toString()` dạng `Square(<length>)`).
- **Ghi chú nộp bài:** Chỉ nộp `Rectangle` và `Square` lên HTT (không nộp `Main`). Giữ `import java.util.List; import java.util.ArrayList;` khi test với test case dùng `List`/`ArrayList`.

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
```

### Bài 6.2 - Hình (Shape), hình tròn và hình chữ nhật

- **Đề bài:** Cài đặt `Shape` (`private String color`, `Shape(String)`, `getColor()`, `setColor(String)`, `draw()` in `"I'm a " + this.getColor() + " shape."`), `Circle extends Shape` (`draw()` in `"I'm a " + super.getColor() + " circle."`), và `Rectangle2 extends Shape` (`draw()` in `"I'm a " + super.getColor() + " rectangle."`).
- **Ghi chú nộp bài:** Chỉ nộp ba lớp `Shape`, `Circle`, `Rectangle2` lên HTT (không nộp `Main`). Giữ `import java.util.List; import java.util.ArrayList;` khi test với test case dùng `List`/`ArrayList`.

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
```

### Bài 6.3 - Danh sách hình chữ nhật/hình vuông – in toàn bộ

- **Đề bài:** Cài đặt `Rectangle`, `Square` và `Main` nhập `n` cặp số nguyên dương `l w`; nếu `l == w` tạo `Square(l)` ngược lại tạo `Rectangle(l, w)`, lưu vào `List<Rectangle>` và in toàn bộ.
- **Ghi chú nộp bài:** Lưu với tên file `Main.java`.

```java
import java.util.*;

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

### Bài 6.4 - Danh sách hình chữ nhật/hình vuông – lọc hình vuông diện tích > 10

- **Đề bài:** Tương tự Bài 6.3, nhưng in dòng tiêu đề `"Nhung hinh vuong co dien tich > 10:"` và chỉ in các đối tượng thuộc lớp `Square` có `area() > 10`.
- **Ghi chú nộp bài:** Lưu với tên file `Main.java`. Luôn in dòng tiêu đề kể cả khi không có hình vuông nào thỏa mãn.

```java
import java.util.*;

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

### Bài 6.5 - Danh sách hình theo tên và màu – vẽ toàn bộ

- **Đề bài:** Cài đặt `Shape`, `Circle`, `Rectangle2` và `Main` nhập `n` cặp chuỗi `<tên hình> <màu>` (`"Shape"`, `"Circle"`, `"Rectangle"`), lưu vào `List<Shape>` và gọi `draw()` cho từng đối tượng.
- **Ghi chú nộp bài:** Lưu với tên file `Main.java`. Khi input là `"Rectangle"` thì khởi tạo đối tượng lớp `Rectangle2`.

```java
import java.util.*;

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

### Bài 6.6 - Danh sách hình – chỉ vẽ các hình màu đỏ

- **Đề bài:** Tương tự Bài 6.5, nhưng in dòng tiêu đề `"Nhung hinh co mau la red:"` và chỉ gọi `draw()` cho những đối tượng có màu `"red"`.
- **Ghi chú nộp bài:** Lưu với tên file `Main.java`. Luôn in dòng tiêu đề kể cả khi không có hình màu `"red"`.

```java
import java.util.*;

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

### Bài 6.7 - Quản lý tài liệu thư viện

- **Đề bài:** Xây dựng lớp cha `TaiLieu`, ba lớp con `Sach`, `TapChi`, `Bao` (ghi đè `hienThiThongTin()` theo dạng `Sach(...)`, `TapChi(...)`, `Bao(...)`, các trường cách nhau 1 dấu phẩy không khoảng trắng), và lớp `QuanLySach` dùng `ArrayList<TaiLieu>` với các phương thức `nhapDanhSach(Scanner scanner)`, `themTaiLieu(TaiLieu tl)`, `timKiemTheoLoai(String loai)`, `timKiemTheoMa(String maTaiLieu)`, `hienThiDanhSach()`.
- **Ghi chú nộp bài:** Chỉ nộp 5 lớp yêu cầu (`TaiLieu`, `Sach`, `TapChi`, `Bao`, `QuanLySach`) lên HTT, không nộp chương trình test. Phương thức `nhapDanhSach` nhận tham số `Scanner scanner` theo đúng UML và test case của đề.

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
```

---

## PHẦN III - CÁC BÀI TẬP KHÁC

Tài liệu `Đề Cương_BKT2_Java.docx` không có bài tập lập trình bổ sung nào khác ngoài Phần I (`5.1 → 5.10`), Phần II (`6.1 → 6.7`) và Câu 1–2 ở Phần IV.

---

## PHẦN IV - CÂU 1 VÀ CÂU 2

*Nguồn đề bài: đọc trực tiếp từ file `googlehomework.txt` có sẵn trong thư mục làm việc (nội dung 2 bài viết tay trên Google Form).*

### Câu 1 (Bài 1 Google Form) - Hệ thống tính tiền thuê xe

- **Đề bài:** Thiết kế lớp trừu tượng `Vehicle` (tên xe, ngày sản xuất, mã số xe) và hai lớp con `DailyVehicle` (`baseRate + extraFee - discount`) và `HourlyVehicle` (`rentHours * hourlyRate`). Vẽ sơ đồ lớp và cài đặt `main` dùng mảng `Vehicle[]` in bảng kê `<Tên xe> - <Loại xe> - <Phí thuê>`.
- **Ghi chú nộp bài:** Lưu với tên file `Main.java`.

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
        + getManufactureDate(): String
        + getVehicleCode(): String
        + calculateFee()* double
        + getVehicleType()* String
    }
    class DailyVehicle {
        - baseRate: double
        - extraFee: double
        - discount: double
        + DailyVehicle(name: String, baseRate: double, extraFee: double, discount: double)
        + DailyVehicle(name: String, manufactureDate: String, vehicleCode: String, baseRate: double, extraFee: double, discount: double)
        + calculateFee(): double
        + getVehicleType(): String
    }
    class HourlyVehicle {
        - rentHours: double
        - hourlyRate: double
        + HourlyVehicle(name: String, rentHours: double, hourlyRate: double)
        + HourlyVehicle(name: String, manufactureDate: String, vehicleCode: String, rentHours: double, hourlyRate: double)
        + calculateFee(): double
        + getVehicleType(): String
    }
    Vehicle <|-- DailyVehicle
    Vehicle <|-- HourlyVehicle
```

```java
import java.util.*;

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
            int len = tokens.length;
            String type = tokens[0];

            if (type.equals("D")) {
                double baseRate = Double.parseDouble(tokens[len - 3]);
                double extraFee = Double.parseDouble(tokens[len - 2]);
                double discount = Double.parseDouble(tokens[len - 1]);
                String name = joinWords(tokens, 1, len - 4);
                vehicles[i] = new DailyVehicle(name, baseRate, extraFee, discount);
            } else if (type.equals("H")) {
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

### Câu 2 (Bài 2 Google Form) - Quản lý vé tham quan công viên

- **Đề bài:** Thiết kế lớp trừu tượng `Ticket` (mã vé, tên dịch vụ, giá gốc), hai lớp con `VIPGameTicket` (giá gốc + 10% VAT + phí phụ thu an toàn) và `EventTicket` (giá gốc + phí dịch vụ) ghi đè `getFinalPrice()`, và lớp `Booking` chứa `ArrayList<Ticket>`. Vẽ sơ đồ lớp và cài đặt `main` nhập danh sách vé, in bảng kê, tính tổng tiền, xóa vé theo mã vé rồi in lại.
- **Ghi chú nộp bài:** Lưu với tên file `Main.java`.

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
        + getTotalPrice(): double
        + printInvoice(): void
        + removeTicketById(id: String): boolean
    }
    Ticket <|-- VIPGameTicket
    Ticket <|-- EventTicket
    Booking o-- Ticket
```

```java
import java.util.*;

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
