package aud4.Intros;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Collectors;

public class FunctionalInterfaceIntro {
    public static void main(String[] args) {
        List<String> strings= new ArrayList<>();

        strings.add("test");
        strings.add("blabla");
        strings.add("Makedonija");
        strings.add("Napredno programiranje test");

        //Function
        //Mostly used in MAP function to convert one type into another

        Function<String, Integer> lenghtFunction = s -> s.indexOf("a");

        //Predicate
        //Moslty used in Filter stream operator

        Predicate<Integer> postiveNumber = integer -> integer > 0;

        System.out.println(strings.stream().
                map(lenghtFunction).
                filter(postiveNumber).
                collect(Collectors.toList()));

        //SUpplier
        Supplier<Integer> supplier = () -> new Random().nextInt( 10);

        for (int i = 0; i < 100; i++){
            System.out.println(supplier.get());
        }

        //Consumer
        Consumer<Integer> consumer = integer -> System.out.println(integer);

        for(int i = 0; i < 100; i++){
            consumer.accept(i);
        }
    }
}
