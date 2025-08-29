package org.example.collection;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class ArrayListExample {
    public static void main(String[] args) {
        HashMap<Integer,String> map = new HashMap<>();
        map.put(1,"Shridhar");
        map.put(2,"shivek");
        map.put(3,"Rahul");
        map.put(4,"Abhishek");
        map.put(5,"Mayank");
        System.out.println("sort the hashmap based on values ");
        Map<Integer, String> collect = map.entrySet().stream().
                sorted(Map.Entry.comparingByValue()).collect(Collectors.
                toMap(Map.Entry::getKey, Map.Entry::getValue,
        (e1,e2)->e1, LinkedHashMap::new));
        System.out.println(collect);
        /*-------------------------------------------------------------------------*/


        System.out.println("sort the hashmap based on values with the help of PriorityQueue ");
        PriorityQueue<Map.Entry<Integer,String>> priorityQueue = new PriorityQueue<>(Map.Entry.comparingByValue());
        priorityQueue.addAll(map.entrySet());
        Map<Integer,String> linkedHashMap = new LinkedHashMap<>();
        while (!priorityQueue.isEmpty()){
            Map.Entry<Integer,String> entry = priorityQueue.poll();
            linkedHashMap.put(entry.getKey(), entry.getValue());
        }
        System.out.println(linkedHashMap);

        /*-------------------------------------------------------------------------*/
        System.out.println("by Using ArrayList ");
        List<Map.Entry<Integer,String>> entryList = new ArrayList<>(map.entrySet());
        entryList.sort(Map.Entry.comparingByValue());
        System.out.println(entryList);
        Map<Integer,String> map2 = new LinkedHashMap<>();
        for (Map.Entry<Integer,String> entry : entryList) {
            map2.put(entry.getKey(), entry.getValue());
        }
        System.out.println(map2);
    }
}
