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
public class B612 {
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
                String output = (v.getName() + " - " + v.getVehicleType() + " - " + v.calculateFee());
                System.out.println(output.replace("\"", ""));
            }
        }
        sc.close();
    }
}