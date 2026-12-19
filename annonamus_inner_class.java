package AAA_TELUSKO_JAVA;

class A6{
    public void show(){
        System.out.println("in A show");
    }
}

public class annonamus_inner_class {
    static void main(String[] args) {

        A6 obj = new A6(){
            public void show(){
                System.out.println("in new show");
            }
        };

        obj.show();
    }
}
