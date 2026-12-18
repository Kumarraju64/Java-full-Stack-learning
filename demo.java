package AAA_TELUSKO_JAVA;

class computer {
    public void playMusic(){
        System.out.println("music playing..");
    }

    public String getMePen(int cost){
        if(cost>=10)
            return "pen";
        return "nothing";
    }
}
public class demo {
    static void main(String [] args) {
        computer obj = new computer();
        obj.playMusic();
        String str=obj.getMePen(3);
        System.out.println(str);
    }
}
