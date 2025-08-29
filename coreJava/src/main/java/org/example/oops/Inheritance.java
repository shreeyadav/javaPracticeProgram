package org.example.oops;

@FunctionalInterface
public interface Inheritance {
    String getUpperCase();
    default String getPersion(){
        return "Shridhar ";
    }
    static String getStaticPersion(){
        return "Shridhar yadav ";
    }
}
