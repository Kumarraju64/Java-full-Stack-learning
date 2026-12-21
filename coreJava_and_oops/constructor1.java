package AAA_TELUSKO_JAVA;
class A1{
    public A1 (){
        super();
        System.out.println("in A1");
    }

    public A1 (int n){
        super();
        System.out.println("in A1 int");
    }
}

class B1 extends A1 {
    public B1() {
        super();
        System.out.println("in B1");
    }

    public B1 (int n){
        this();
       // super(); // to call paramerised constructor
        System.out.println("in B1 int");
    }
}
public class constructor1 {
    static void main(String[] args) {
        B1 obj = new B1(6);
    }
}
