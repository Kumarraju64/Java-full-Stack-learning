package AAA_TELUSKO_JAVA;

class A12 extends Thread {
    public void run(){
        for(int i=1;i<=10;i++){
            System.out.println("Hii");
            try {
                Thread.sleep(10);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}

class B12 extends Thread {
    public void run(){
        for(int i=1;i<=10;i++){
            System.out.println("Hello");
        }
    }
}

public class Thread1_class {
    static void main(String[] args) {

        A12 obj1 = new A12();

        try{
            Thread.sleep(10);
        }
        catch (InterruptedException e){
            throw new RuntimeException(e);
        }
        B12 obj2 = new B12();

//        System.out.println(obj1.getPriority());

        obj2.setPriority(Thread.MAX_PRIORITY);

        obj1.start();
        obj2.start();


    }
}
