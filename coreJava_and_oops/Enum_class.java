package AAA_TELUSKO_JAVA;

enum Status {
    Running, Failed, Pending, Success; // named constant
}

public class Enum_class {
    static void main(String[] args) {
//        int i=5;
//        Status s = Status.Pending;
//        System.out.println(s);
////
//        System.out.println(s.ordinal());
//
//        Status[] ss = Status.values();
//        System.out.println(ss[3]);
//
//        for(Status st : ss){
//            System.out.print(st+" ");
//        }


//        Status s = Status.Failed;
//        System.out.println(s);
//
//        if(s==Status.Running){
//            System.out.println(" All Good");
//        }
//        else if(s== Status.Failed){
//            System.out.println("Try Aganin");
//        }
//        else if(s== Status.Pending){
//            System.out.println("Please wait");
//        }
//        else{
//            System.out.println("Done");
//        }

        Status s = Status.Success;

        switch(s){
            case Running:
                System.out.println("All good");
                break;

            case Failed:
                System.out.println("Try Again");
                break;

            case Pending:
                System.out.println("Please Wait");
                break;

            default:
                System.out.println("Done");
                break;
        }

    }
}
