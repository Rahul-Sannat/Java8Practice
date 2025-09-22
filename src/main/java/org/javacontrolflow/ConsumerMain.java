package org.javacontrolflow;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class ConsumerMain {
    public static void main(String[] args) {
        Consumer<List<Integer>> list1 = li1 -> {
            for(Integer i : li1) {
                System.out.println(i + 100);
            }
        };
        Consumer<List<Integer>> list2 = li2 -> {
            for(Integer i : li2) {
                System.out.println(i);
            }
        };
        Consumer<List<Integer>> consumerList = list2.andThen(list1);
        consumerList.accept(Arrays.asList(1,2,3,4));
        System.out.println(consumerList);
    }
}
