package AAA_TELUSKO_JAVA;

abstract class car{ // abstract class may or may not contain abstract method
    public abstract void drive();  // we can not create a object car (abstract)

    public abstract void fly();

    public void playmusic(){
        System.out.println("play Music");
    }
}

abstract class wagonR extends car{
    public void drive(){    // is compulsary to  declare
        System.out.println("driveing");
    }
}

class UpdatedWagonR extends wagonR{   // concrete class
    public void fly(){
        System.out.println("flying...");
    }
}

public class Abstract_keyword {
    static void main(String[] args) {

        car obj = new UpdatedWagonR();
        obj.drive();
        obj.playmusic();
        obj.fly();
    }
}
