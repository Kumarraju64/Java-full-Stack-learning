package AAA_TELUSKO_JAVA;

public class stringBuffer {
    static void main(String[] args) {
        StringBuffer sb = new StringBuffer("Navin ");
        sb.append("Raddy ");
        System.out.println(sb);

        sb.insert(6," raj ");
        System.out.println(sb);

        String s = sb.toString();
        System.out.println(s);
    }
}
