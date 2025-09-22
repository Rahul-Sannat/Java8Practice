package org.javacontrolflow;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ComparatorMain {
    public static void main(String args[]) {
        List<Integer> li = new ArrayList<>();
        li.add(2);
        li.add(33);
        li.add(50);
        Collections.sort(li, (a,b) -> (b-a));
        System.out.println(li);
    }
}
