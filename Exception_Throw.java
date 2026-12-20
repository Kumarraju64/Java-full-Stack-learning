package AAA_TELUSKO_JAVA;

class RajuException extends Exception {
    public RajuException (String str){
        super(str);
    }
}
public class Exception_Throw {
    static void main(String[] args) {
        int i=20;
        int j=0;

        try{
            j=18/i;
            if(j==0){
//                throw new ArithmeticException("i don't want to print zero ");
                throw new RajuException("i don't want to print zero ");
            }
        }
        catch (RajuException r){
            j=18/1;
            System.out.println("thats the default output "+r);
        }
        catch (ArithmeticException a){
            j=18/1;
            System.out.println("thats the default output "+ a);
        }

        catch (Exception e){
            System.out.println("Something went wrong "+ e);
        }

        System.out.println(j);

        System.out.println("Bye");
    }
}
