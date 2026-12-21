package AAA_TELUSKO_JAVA;

class A4{
    public void show1(){
        System.out.println("int A4 show1");
    }
}

class B4 extends A4 {
    public void show2(){
        System.out.println("int B4 show2");
    }
}

public class type_casting {
    static void main(String[] args) {
//        double d = 4.9;
//        int i=(int)d;
//        System.out.println(i);

        A4 obj = (A4)new B4(); // Upcasting
        obj.show1();

        B4 obj1 = (B4)obj;  // Downcasting
        obj1.show2();
    }
}
