package AAA_TELUSKO_JAVA;


class Laptop {
    String model;
    int price;

    public String toString(){
        return model+ " : " + price;
    }
}

public class obj_class {
    static void main(String[] args) {
        Laptop obj = new Laptop();
        obj.model = "hp";
        obj.price = 1000;
        System.out.println(obj);
    }
}
