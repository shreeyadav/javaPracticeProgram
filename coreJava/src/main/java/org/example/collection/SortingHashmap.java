package org.example.collection;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class SortingHashmap {

    int arr[] = {1};

    public static void main(String[] args) {
        Map<String,Integer> map = new HashMap<>();
        map.put("Shree",1);
        map.put("mayank",2);
        map.put("rahul",20);
        map.put("deepak",34);
        map.put("rashima",78);
        map.put("raju1",55);
        map.put("raju",55);
        System.out.println(map);
        List<Map.Entry<String,Integer>> list = new ArrayList(map.entrySet());
        list.sort(Map.Entry.comparingByValue());
        System.out.println(list);
        LinkedHashMap<String,Integer> linkedHashMap = new LinkedHashMap<>();
        for(Map.Entry<String,Integer> entry: list){
            linkedHashMap.put(entry.getKey(), entry.getValue());
        }
        System.out.println(linkedHashMap);


        Integer arr[] = {1,4,6,5,7,3,2,3,7,8};
        ArrayList<Integer> list1 = new ArrayList<>(Arrays.asList(arr));
        HashMap<Integer,Integer> newHasmap = new HashMap<>();
        for(int i=0;i<arr.length;i++){
                newHasmap.put(arr[i],newHasmap.getOrDefault(arr[i],0)+1);
        }
        System.out.println(newHasmap);
        Map<Integer,Long> occor = Arrays.stream(arr).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
        System.out.println(occor);

        Map<Integer, Long> collect = list1.stream().collect(Collectors.groupingBy((a) -> a, Collectors.counting()));
        System.out.println(collect);

    }


}
