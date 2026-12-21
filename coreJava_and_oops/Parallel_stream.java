package AAA_TELUSKO_JAVA;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Parallel_stream {
    static void main(String[] args) {

        int size =1000;
        List<Integer> list = new ArrayList<>(size);
        Random ran = new Random();

        for (int i=0;i<size;i++){
            list.add(ran.nextInt(100));
        }


//        int sum1 = list.stream()
//                .map(n->n*2)
//                .reduce(0,(c,e)->c+e);

        long startSeq = System.currentTimeMillis();

        int sum2 = list.stream()
                .map(i-> {
                    try {
                        Thread.sleep(1);
                    } catch (Exception e) {

                    }
                    return i * 2;
                })
                .mapToInt(i->i)
                .sum();

        long endSeq = System.currentTimeMillis();

        long startPara = System.currentTimeMillis();

        int sum3 = list.parallelStream()
                .map(i-> {
                    try {
                        Thread.sleep(1);
                    } catch (Exception e) {

                    }
                    return i * 2;
                })
                .mapToInt(i->i)
                .sum();

        long endPara = System.currentTimeMillis();


        System.out.println(sum2+ " : " +sum3);

        System.out.println("seq : "+(endSeq-startSeq));
        System.out.println("seq : "+(endPara-startPara));

    }
}
