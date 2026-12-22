package AAA_TELUSKO_JAVA.coreJava_and_oops;

record Alien (int id , String name) { // it reduce the 40 line of code

    //    public Alien (){
//        this(0," ");
//    }


    public Alien(int id , String name){
        if(id==0) throw new IllegalArgumentException ("id can't be zero");
        this.id=id;
        this.name=name;
    }
}


public class Record_class {
    static void main(String[] args) {

        Alien a1 = new Alien(1,"Navin");
        Alien a2 = new Alien(1,"Navin");
        Alien a3 = new Alien(3,"raju");

        System.out.println(a1.equals(a2));

        System.out.println(a1);
        System.out.println(a2);
        System.out.println(a3);

    }
}
