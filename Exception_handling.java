package AAA_TELUSKO_JAVA;

public class Exception_handling {
    static void main(String[] args) {
        int i=3;
        int j=0;
        String str = null;

        int [] nums = new int[5];

        try{
            j=18/i;
            System.out.println(str.length());
            System.out.println(nums[1]);
            System.out.println(nums[4]);
        }
        catch (ArithmeticException a){
            System.out.println("can't devide by zero...");
        }
        catch (ArrayIndexOutOfBoundsException e){
            System.out.println("Stay in your limit...");
        }
        catch (Exception e){
            System.out.println("Something went wrong "+ e);
        }

        System.out.println(j);

        System.out.println("Bye");
    }
}
