package AAA_TELUSKO_JAVA;

class A8
{
    public void showTheDetaWhichBelongsToThisClass(){
        System.out.println("in A show");
    }
}
class B8 extends A8
{
    @Override
    public void showTheDetaWhichBelongsToThisClass(){
        System.out.println("In B show");
    }
}
public class Annotation_class
{
    static void main(String[] args) {

        B8 obj  = new B8();
        obj.showTheDetaWhichBelongsToThisClass();
    }
}
