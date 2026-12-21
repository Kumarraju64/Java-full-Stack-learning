package AAA_TELUSKO_JAVA;

import java.util.Arrays;
import java.util.List;
import java.util.Locale;

public class method_reference {
    static void main(String[] args) {
        List<String> names = Arrays.asList("navin","ankush","Nitish");

        List<String> UName = names.stream()
//                .map(name->name.toUpperCase())
                .map(String:: toUpperCase)
                .toList();

//        System.out.println(UName);

        UName.forEach(n-> System.out.println(n));
    }
}
