package Java.Streams;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.stream.Stream;

public class Basic {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(List.of(5,14,25,43,1,54,21,53,56,7));

        // simple way
        System.out.println("=== Basic ===");
        Stream<Integer> stream=list.stream();
        stream=stream.filter(x->x>10);
        stream=stream.filter(x->x%2==0);
        stream=stream.map(x->x*x);
        stream.forEach(System.out::println);

        list.stream().filter(x->x>10).filter(x->x%2==0).map(x->x*x).forEach(System.out::println);

        // processing happens per element, ie, each element passes through entire pipeline before picking up next
        // this is helpful in short circuiting

        List<String> names=List.of("a","bb","ccc","dd","eee");

        // Proof of per element flow
        System.out.println("=== per-element processing ===");
        List<String> result=names.stream().filter(n-> {
            System.out.println("filter: "+n);
            return n.length()>1;
        }).map(n->{
            System.out.println("map: "+n);
            return n.toUpperCase();
        }).toList();
        System.out.println(result);

        // proof of short-curcuit
        System.out.println("=== short-circuit with limit(2) ===");
        names.stream().filter(n->{
            System.out.println("Checking: "+n);
            return n.length()>1;
        }).limit(2).forEach(System.out::println);
    }
}
