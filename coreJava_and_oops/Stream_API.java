package AAA_TELUSKO_JAVA;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class Stream_API {
    static void main(String[] args) {
        List<Integer> list = Arrays.asList(4,5,7,8,3,2);

//        Stream<Integer> s1 = list.stream();
//
//        Stream<Integer> s2 = s1.filter(n->n%2==0);
//
//        Stream<Integer> s3 = s2.map(n->n*2);
//
//        int result = s3.reduce(0,(c,e)->c+e);

        int result = list.stream()
                         .filter(n -> n%2==0)
                         .map(n-> n*2)
                         .reduce(0,(c,e)->c+e);

//        s1.forEach(n-> System.out.println(n));

//        s3.forEach(n-> System.out.println(n)); // we can use s1, s2, s3 only one time

        System.out.println(result);

    }
}
