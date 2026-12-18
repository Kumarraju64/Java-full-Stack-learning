package AAA_TELUSKO_JAVA;

class clac1{   // final class calc1
    public void show(){ //    public final void show(){

        System.out.println("in Raju");
    }
    public void add(int a, int b){
        System.out.println(a+b);
    }
}
class Advcalc extends clac1{
    public void show(){
        System.out.println("int John");
    }
}

public class final_keyword {
    static void main(String[] args) {
//        final int num=9;
//        System.out.println(num);

        Advcalc obj = new Advcalc();
        obj.show();
        obj.add(4,6);
    }
}
