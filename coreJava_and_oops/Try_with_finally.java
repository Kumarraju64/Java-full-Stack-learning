package AAA_TELUSKO_JAVA;

public class Try_with_finally {
    static void main(String[] args) {
        int i=3;
        int j=0;

        try{
            j=18/i;
            System.out.println("Done");
        }
        catch (Exception e){
            System.out.println("can't devided");
        }
        finally {
            System.out.println("Bye");
        }
        System.out.println(j);
    }
}
