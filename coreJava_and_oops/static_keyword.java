package AAA_TELUSKO_JAVA;

class Mobile{
    String brand;  // Instance variable
    int price; // Instance variable
    static String name; // Instance variable

    public void show(){

        System.out.println(brand+" : "+price+" : "+name);
    }

    // static method
    public static void show1(Mobile obj){
//        System.out.println("in static method");
        System.out.println(obj.brand+" : "+obj.price+" : "+name);
    }
}

public class static_keyword {
    static void main(String[] args) {
        Mobile obj1 = new Mobile();
        obj1.brand = "Apple";
        obj1.price = 10000;
        obj1.name="phone";
//        obj1.name= "smartphone";
        Mobile.name="smartphone";


        Mobile obj2 = new Mobile();
        obj2.brand = "samsung";
        obj2.price = 11000;
        obj2.name= "smartphone";

        obj1.name="phone";
        obj1.show();
        obj2.show();

        Mobile.show1(obj1);

    }
}
