import java.util.*;
abstract class Appliance {
    protected String name;
    public Appliance (String name){
        this.name = name;
    }

    abstract double getPowerCost (int hours);
    abstract String getCategory ();
}

class Fan extends Appliance{
    protected  float watt;
    protected float pricePerKwh;

    public Fan (String name, float watt, float pricePerKwh){
        super(name);
        this.watt = watt;
        this.pricePerKwh = pricePerKwh;

    }

    @Override
    double getPowerCost(int hours) {
        return (float)hours * watt / 1000.0 * pricePerKwh;
    }
    @Override
    String getCategory(){
        return name;
    }
    
}
class AirConditional extends Appliance{
    protected float watt;
    protected float pricePerKwh;
    protected float maintainFee;

    public AirConditional (String name, float watt, float pricePerKwh, float maintainFee){
        super(name);
        this.watt = watt;
        this.pricePerKwh = pricePerKwh;
        this.maintainFee = maintainFee;
    }
    @Override
    double getPowerCost(int hours){
        return hours * watt / 1000.0 * pricePerKwh + maintainFee;
    }
    @Override
    String getCategory(){
        return name;
    }
}

public class B3a{
    public static void main (String[] args){
        Appliance f = new Fan ("OnlyFan", 50, 100);
        Appliance f1 = new AirConditional("Dieu Hoa", 300, 200, 3000);
        System.out.println(f.getCategory() + ":" + f.getPowerCost(30));
        System.out.println(f1.getCategory() + ":" +f.getPowerCost(500));
    }
}