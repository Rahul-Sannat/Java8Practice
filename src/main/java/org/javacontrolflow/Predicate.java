package org.javacontrolflow;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@FunctionalInterface
 interface Summation {
    public String car();
}

class Aggregation {
    public static void main(String args[]){
        Summation sum = () -> "Car";
        System.out.println(sum.car());
//        String str = "rahul sannat";
//        Map<Character, Long> frequency = str.chars().mapToObj(ch -> (char) ch).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
//        System.out.println(frequency);
    }




}
