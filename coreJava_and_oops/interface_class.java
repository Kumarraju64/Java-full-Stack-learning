package AAA_TELUSKO_JAVA;

// class - class -> extends
// class - interface -> implements
// interface - interface  -> extends

interface A7{
    int age=23; // static and final
    String area="Delhi";

    void show();  // public abstract
    void config();
}

interface X {
    void run();
}

interface Y extends X {

}

class B7 implements A7 , Y {

    public void show(){
        System.out.println("in show");
    }

    public void config(){
        System.out.println("in config");
    }

    public void run(){
        System.out.println("running..");
    }
}

public class interface_class {
    static void main(String[] args) {

        A7 obj = new B7() ;
        obj.show();
        obj.config();

        X obj1 = new B7();
        obj1.run();

        //A7.area="Noida";  can not change because it is final

//        System.out.println(A7.age +" "+A7.area);
    }
}
