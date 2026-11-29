package Java.Streams;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class StreamsMethods {
    public static void main(String[] args) {
        List<Integer> list=List.of(1,2,4,5,6,4,3,6,87,13,54,23,53,765,7534,234,245);
        System.out.println("=== Intermediate functions ====");

        System.out.println("=== Filter, map, Sorted ===");
        list.stream()
                .filter(x->x>10)
                .map(x->x*2)
                .sorted()
                .forEach(System.out::println);
        System.out.println();

        List<List<Integer>> list2=List.of(
                List.of(1,2),
                List.of(3,4)
        );

        System.out.println("=== Flat map ===");

        list2.stream()
                .flatMap(x->x.stream())
                .forEach(System.out::println);
        System.out.println();

        System.out.println("=== Distinct ===");

        list.stream().distinct().forEach(System.out::println);


        System.out.println("=== Terminal Operations ===");

        System.out.println("=== collecting ===");
        List<Integer> elems=list.stream().map(x->2*x*3).toList(); // toList returns immutable list.
        System.out.println(elems);

        List<Integer> st=list.stream().map(x->x^1).collect(Collectors.toList()); // collectors return a mutable list
        st.add(12);
        System.out.println(st);
        System.out.println("=== reducing (combines into a single elem) ===");
        int sum=list.stream().reduce(0,(a, b)->a+b);
        System.out.println(sum);
        long num=list.stream().filter(x->x>100).count();
        System.out.println(num);
        System.out.println("=== iterating ===");
        list.stream().map(x->x/2).forEach(System.out::println);
        System.out.println("=== searching ===");
        Optional<Integer> first=list.stream().filter(x->x>10).findFirst();
        System.out.println(first.get());
    }
}
