package Java;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class Lambdas_MethodReferences_Composition {
    public static void main(String[] args) {
        // Takes a Input of Type T and outputs type R
        Function<Integer,Integer> square=x->x*x;
        // takes input T and returns void
        Consumer<Integer> print=x-> System.out.println(x);
        // takes no input but gives output of type T
        Supplier<Double> random=() -> Math.random();
        // takes a input of type T and returns a boolean
        Predicate<Integer> isEven=(x) -> x%2==0;


        System.out.println(square.apply(5));
        print.accept(13);
        System.out.println(random.get());
        System.out.println(isEven.test(5));
    }
}
