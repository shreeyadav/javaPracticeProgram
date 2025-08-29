package org.example;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

       int[] ar = {1,2,2,3,3,4,7,8,8,9};
        Set<Integer> collect = Arrays.stream(ar)
                .boxed()
                .collect(Collectors.toSet());
        List<Integer> list = IntStream.rangeClosed(0, 9)
                .filter(i -> !collect.contains(i))
                .boxed()
                .toList();
        System.out.println(list);
    }
}