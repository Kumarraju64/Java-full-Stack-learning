package AAA_TELUSKO_JAVA;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Optional_class {
    static void main(String[] args) {
        List<String> names = Arrays.asList("Navin","Laxmi","John","Kishor");

        String name = names.stream()
                .filter(str-> str.contains("x"))
                .findFirst()
                .orElse("not found");

        System.out.println(name);
    }
}
