package AAA_TELUSKO_JAVA;

class A3{
    public void show(){
        System.out.println("in A3 show");
    }
}
class B3 extends A3 {
    public void show(){
        System.out.println("in B3 show");
    }
}
class C3 extends A3{
    public void show(){
        System.out.println("in C3 show");
    }
}

public class Dynamic_method_Dispath {
    static void main(String[] args) {
        A3 obj = new A3();
        obj.show();

        obj=new B3();
        obj.show();

        obj = new C3();
        obj.show();
    }
}
