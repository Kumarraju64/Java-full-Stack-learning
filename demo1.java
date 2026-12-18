package AAA_TELUSKO_JAVA;

class calculator{

    int num=5;

    public int add(int n1, int n2, int n3){
        return n1+n2+n3;
    }

    public int add(int n1, int n2){
        return n1+n2;
    }

    public double add(double n1, int n2){
        return n1+n2;
    }

    public double add1(double n1, int n2){
        return n1+n2;
    }
}

public class demo1 {
    static void main(String[] args) {
        calculator obj = new calculator();
        calculator obj1 = new calculator();
        int res= obj.add(10,30,45);

        System.out.println(res);
        obj.num=9;

        System.out.println(obj.num);
        System.out.println(obj1.num);
    }
}
