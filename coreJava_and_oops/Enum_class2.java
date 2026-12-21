package AAA_TELUSKO_JAVA;

enum Laptop1{
    Macbook(2000), XPS(2200), Surface, ThinkPad(1800);

    private int price;

    private Laptop1(){
        price=500;
    }
    private Laptop1(int price){
        this.price=price;
    }

    public int getPrice(){
        return price;
    }
    public void setPrice(){
        this.price=price;
    }
}
public class Enum_class2 {
    static void main(String[] args) {

//        Laptop1 lap = Laptop1.Macbook;
//        System.out.println(lap + " : "+ lap.getPrice());

        for(Laptop1 l : Laptop1.values()){
            System.out.println(l +" : "+l.getPrice());
        }
    }
}
