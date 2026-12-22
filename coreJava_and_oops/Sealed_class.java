package AAA_TELUSKO_JAVA.coreJava_and_oops;

sealed class AA permits BB , CC {

}
non-sealed class BB extends AA{

}
final class CC extends AA{

}
class DD extends BB {

}


public class Sealed_class {
    static void main(String[] args) {

    }
}
