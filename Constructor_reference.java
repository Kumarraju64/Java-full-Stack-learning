package AAA_TELUSKO_JAVA;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Student11 {
    private String name;
    private int age;

    public Student11() {

    }

    public Student11(String name){
        this.name=name;
        this.age=age;
    }

    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name=name;
    }

    @Override
    public String toString() {
        return "Name: " + name + ", Age: " + age;
    }
}
public class Constructor_reference {
    static void main(String[] args) {

        List<String> list  = Arrays.asList("Navin","Amit","Rahul");

        List<Student11> students = new ArrayList<>();

//        for(String name : list){
//            students.add(new Student11(name));
//        }
//        System.out.println(students);

        students=list.stream()
                .map(name -> new Student11(name))
                .toList();
        System.out.println(students);
    }
}
