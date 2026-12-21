package AAA_TELUSKO_JAVA;

class calc {
    public int add(int n1, int n2){
        return n1+n2;
    }
}

class Advclac extends calc {
//    public int add(int n1, int n2){
//        return n1+n2+1;
//    }
}

public class method_overridding {
    static void main(String[] args) {
        Advclac obj = new Advclac();
        int res = obj.add(4,3);
        System.out.println(res);
    }
}
