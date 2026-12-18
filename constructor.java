package AAA_TELUSKO_JAVA;

class Human1 {
    private int age;
    private String name;

    // CONSTRUCTOR
    public Human1(){  // DEFAULT CONSTRUCTOR
        age=12;
        name="john";
    }

    public Human1(int a, String n){  // PARAMETRISED CONSTRUCTOR
        age=a;
        name=n;
    }



    public int getAge(){
        return age;
    }
    public void setAge(int age){
        this.age=age;
    }

    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name=name;
    }
}

public class constructor {
    static void main() {
        Human1 obj = new Human1();

        Human1 obj1 = new Human1(23,"Gupta");
//        obj.setAge(34);
//        obj.setName("Rajan");

        System.out.println(obj.getAge());
        System.out.println(obj.getName());

        System.out.println(obj1.getAge());
        System.out.println(obj1.getName());
    }
}
