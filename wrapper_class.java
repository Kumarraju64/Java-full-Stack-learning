package AAA_TELUSKO_JAVA;

public class wrapper_class {
    static void main(String[] args) {

        int num = 7;
        Integer num1 = num;  // autoboxing

        int num2 = num1.intValue();  // unboxing

        int num3 = num1; // auto-unboxing

        System.out.println(num2);

        String str = "12";
        int num4 = Integer.parseInt(str);
        System.out.println(num4*2);
    }
}
