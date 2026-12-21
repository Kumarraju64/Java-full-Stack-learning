package AAA_TELUSKO_JAVA;

import java.util.*;

public class collection {
    static void main(String[] args) {
//        Collection<Integer> nums  = new ArrayList<Integer>();
//        nums.add(6);
//        nums.add(5);
//        nums.add(8);
//        nums.add(2);
//
//        for (int n : nums) {
//            System.out.println(n);
//        }
//
//        System.out.println();
//
//        for (Object n : nums) {
//            int num =(Integer)n;
//            System.out.println(num);
//        }

//        List<Integer> nums  = new ArrayList<Integer>();
//        nums.add(6);
//        nums.add(5);
//        nums.add(8);
//        nums.add(2);
//
//        System.out.println(nums.indexOf(8));
//        System.out.println(nums.get(2));

//        for (int n : nums) {
//            System.out.println(n);
//        }

        Set<Integer> h = new HashSet<Integer>();
        h.add(6);
        h.add(5);
        h.add(8);
        h.add(2);
        h.add(8);

        for (int n : h) {
            System.out.println(n);
        }

    }
}
