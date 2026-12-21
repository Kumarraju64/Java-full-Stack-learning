package AAA_TELUSKO_JAVA;

class A5 {
    int age;

    public void show(){
        System.out.println("in A5 show");
    }

    // class B5 {
    class B5 {
        public void config(){
            System.out.println("in B5 config");
        }
    }
}

public class inner_class {
    static void main(String[] args) {

        A5 obj = new A5();
        obj.show();

        A5.B5 obj1 = obj.new B5(); // in class calling
        //A5.B5 obj1 = new A5.B5(); // inner class  is static
        obj1.config();
    }
}
