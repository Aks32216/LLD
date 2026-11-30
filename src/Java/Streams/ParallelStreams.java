package Java.Streams;

import java.util.List;

public class ParallelStreams {
    public static void main(String[] args) {
        List<Integer> list=List.of(10,9,8,7,6,5,4,3,2,1,0);

        System.out.println("=== Sequential Acess ===");
        list.stream().map(x->x*2).forEach(System.out::println);

        System.out.println("=== parallel stream ===");

        list.parallelStream().map(x->x*2).forEach(System.out::println);
    }
}
