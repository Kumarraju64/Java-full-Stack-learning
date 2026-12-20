package AAA_TELUSKO_JAVA;

@FunctionalInterface
interface A9 {
    void show(int i);
}

public class Diff_Type_Of_Interface {
    static void main(String[] args) {
//        A9 obj = (int i) -> System.out.println("in show "+ i);  // Lambda Expression

        A9 obj = i -> System.out.println("in show "+ i);
        obj.show(5);
    }
}
