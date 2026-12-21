package AAA_TELUSKO_JAVA;

import java.util.HashMap;
import java.util.Map;

public class Collection_map_class {
    static void main(String[] args) {
        Map<String,Integer> students = new HashMap<>();

        students.put("Raju",56);
        students.put("Navin",23);
        students.put("Aman",34);
        students.put("Monu",45);
        students.put("Navin",58);

        System.out.println(students);

        System.out.println(students.keySet());

        System.out.println(students.values());

        for(String key : students.keySet()){

            System.out.println(key+" : "+students.get(key));

        }
    }
}
