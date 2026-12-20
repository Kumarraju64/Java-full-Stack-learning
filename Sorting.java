package AAA_TELUSKO_JAVA;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Sorting {
    static void main(String[] args) {

        Comparator<Integer> com = new Comparator<Integer>() {

            public int compare(Integer i, Integer j) {
                if(i%10 > j%10) return 1;
                else return -1;
            }
        };

        List<Integer> nums = new ArrayList<>();
        nums.add(43);
        nums.add(31);
        nums.add(28);
        nums.add(56);

        Collections.sort(nums,com);
        System.out.println(nums);
    }
}
