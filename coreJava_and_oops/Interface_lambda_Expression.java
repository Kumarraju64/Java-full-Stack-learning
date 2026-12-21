package AAA_TELUSKO_JAVA;

interface A10 {
    int add(int i , int j);
}

public class Interface_lambda_Expression {
    static void main(String[] args) {
//        A10 obj = (int i, int j) ->
//        {
//                return i+j;
//        };
//        int result = obj.add(5,6);
//        System.out.println(result);
//    }

        A10 obj = (i, j) ->  i+j;

        int result = obj.add(5,7);
        System.out.println(result);
    }
}
