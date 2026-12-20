package AAA_TELUSKO_JAVA;

//class A13 implements Runnable {
//    public void run(){
//        for(int i=1;i<=5;i++){
//            System.out.println("Hii");
//            try {
//                Thread.sleep(10);
//            } catch (InterruptedException e) {
//                throw new RuntimeException(e);
//            }
//        }
//    }
//}
//
//class B13 implements Runnable {
//    public void run(){
//        for(int i=1;i<=5;i++){
//            System.out.println("Hello");
//        }
//    }
//}
public class Thread_Runnable {
    static void main(String[] args) {
        Runnable obj1 = ()->
        {
            for(int i=1;i<=5;i++){
                System.out.println("Hii");
                try {
                    Thread.sleep(10);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        };
        Runnable obj2 = () -> {
            for(int i=1;i<=5;i++){
                System.out.println("Hello");
                try {
                    Thread.sleep(10);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        };

        Thread t1 = new Thread(obj1);
        Thread t2 = new Thread(obj2);

        t1.start();
        t2.start();
    }
}
