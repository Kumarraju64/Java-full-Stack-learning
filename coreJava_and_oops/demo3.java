package AAA_TELUSKO_JAVA;

class Human {
    private int age;
    private String name;

    public int getAge(){

        return age;
    }

    public void setAge(int age){
//        age=a;
        this.age=age;
    }

    public String getName(){

        return name;
    }

    public void setName(String name){
        this.name=name;
    }

}
public class demo3{
    static void main(String[] args) {
        Human obj = new Human();

        obj.setAge(40);
        obj.setName("raju");

        System.out.println(obj.getAge());
        System.out.println(obj.getName());
    }
}
