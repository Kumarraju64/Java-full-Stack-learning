package AAA_TELUSKO_JAVA;

class A11 {
    public void show() throws ClassNotFoundException{
        Class.forName("AAA_TELUSKO_JAVA.constructor");
    }
}

public class Exception_Throws {
    static {
        System.out.println("class loaded");
    }
    static void main(String[] args)  {
        A11 obj = new A11();
        try {
            obj.show();
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
}
