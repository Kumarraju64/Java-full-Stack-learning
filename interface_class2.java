package AAA_TELUSKO_JAVA;

interface Mycomputer {
    void code();
}

class laptop1 implements Mycomputer {
    public void code(){
        System.out.println("code, compile, run");
    }
}

class Desktop implements Mycomputer {
    public void code(){
        System.out.println("code, compile, run, Faster");
    }
}

class developer {
    public void devApp(Mycomputer lap){
        lap.code();
    }
}

public class interface_class2 {
    static void main(String[] args) {

        Mycomputer lap  = new laptop1();

        Mycomputer desk = new Desktop();

        developer raju = new developer();
        raju.devApp(desk);
    }
}
