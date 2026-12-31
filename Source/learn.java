import java.util.*;
    class device{
        protected String name;
        public device (String name){
            this.name = name;
        }
        public void showinfor(){
            System.out.println("Hang: " + name);
        }
    }
    class Smartwatch extends device{
        private boolean hasGPS;
        public Smartwatch (String name, boolean hasGPS){
            super(name);
            this.hasGPS = hasGPS;
        }

        @Override
        public void showinfor(){
            super.showinfor();
            System.out.println("Has GPS: " + hasGPS);
        }
    }
public class learn{

    public static void main(String[] args){
        Smartwatch s1 = new Smartwatch("Samsung", false);
        s1.showinfor();
    }

}