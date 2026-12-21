package com.java8.functionalInterfaces;

/*
* Functiona is a pre defined functional interface in Java 8
* that takes one input and returns some output
* It is mainly used for transforming data
* It calls apply(T obj) method internally.
* */
public interface Function<T,R>{
    R apply(T obj);
}
class FunctionMain{
    public static void main(String[] args) {
        Function<String, Integer> f1 =(str) ->{
            return str.length();
        };
        System.out.println(f1.apply("Shivam"));

        Function<Integer,Integer> f2 = (num)-> num*num;
        System.out.println(f2.apply(5));
    }
}
