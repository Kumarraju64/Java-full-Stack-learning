package AAA_TELUSKO_JAVA;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class StreamAPI_class {
    static void main(String[] args) {
        List<Integer> list  = Arrays.asList(4,5,7,3,2,6);

//        list.forEach(n-> System.out.println(n));  // new each loop using lambda

        list.forEach(System.out::println); // new each loop

//        int sum =0;
//        for(int n : list){
//            if(n%2==0){
//                n=n*2;
//                sum=sum+n;
//            }
//        }
//        System.out.println(sum);
    }
}
