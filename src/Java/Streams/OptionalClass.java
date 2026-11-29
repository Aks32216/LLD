package Java.Streams;

import java.util.List;
import java.util.Optional;

public class OptionalClass {
    public static void main(String[] args) {
        String name1="Amish";
        String name2=null;

        System.out.println("=== creating Optional ===");
        Optional<String> optionalName1=Optional.ofNullable(name1);
        Optional<String> optionalName2=Optional.ofNullable(name2);

        System.out.println(optionalName1.orElse("Anjum"));
        System.out.println(optionalName2.orElse("Anjum"));

        // ANTI-PATTERN (don't use)
        // String name=optionalName1.get(); // throws - disguised NPE
        // String name=optionalName1.isPresent() ? optionalName1.get() : "none"; // verbose

        System.out.println("=== Use with Streams ===");
        List<String> names=List.of("Ann","Bob","Cathy");

        Optional<String> firstLong=names.stream().filter(x->x.length()>4).findFirst();

        System.out.println(firstLong.orElse("none"));
        System.out.println(firstLong.isPresent());

        Optional<String> noneFound=names.stream().filter(x->x.length()>10).findFirst();

        System.out.println(noneFound.orElse("none"));
        noneFound.ifPresent(System.out::println); // skipped



    }
}
