package AAA_TELUSKO_JAVA;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class students {
    int age;
    String name;

    public students(int age , String name){
        this.age=age;
        this.name=name;
    }
    @Override
    public String toString() {
        return name + " (" + age + ")";
    }
}

public class Sorting_Students {
    static void main(String[] args) {

        Comparator<students> com = (students i, students j) -> (i.age> j.age) ? 1:-1;


        List<students> list = new ArrayList<>();
        list.add(new students(23,"Raju"));
        list.add(new students(21,"Amit"));
        list.add(new students(25,"Ranjan"));
        list.add(new students(24,"Abhinav"));

        Collections.sort(list,com);

        for(students s : list){
            System.out.println(s);
        }
    }
}
