package org.example.collection;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class CustomSorting {
    public static void main(String[] args) {
        List<Person> personList = new ArrayList<>(Arrays.asList(
                new Person(19,"shridhar"),
                new Person(43,"shivek"),
                new Person(10,"mayank"),
                new Person(51,"rahul"),
                new Person(23,"raam")));
        List<Person> listOfPerson = personList.stream().sorted(Comparator.comparingInt(Person::getAge).thenComparing(Person::getName)).collect(Collectors.toList());
        System.out.println(listOfPerson);
    }
}
