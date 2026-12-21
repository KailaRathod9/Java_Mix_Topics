package com.java8.functionalInterfaces;

import java.util.function.Consumer;

/*
* Consumer is a pre-defined functional interface in java 8.
* that takes one input and returns nothing.
* It is mainly used to perform any operation where you
* don't need to return anything.
* It internally calls accept() method.
* */
public interface Concumer<T> {
    void accept(T t);
}
class ConsumerMain{
    public static void main(String[] args){
        Consumer<String> c1 = (String name)->{
            System.out.println(name);
        };

        c1.accept("Kailash");

        Consumer<Integer> c2 =(age)->System.out.println(age);
        c2.accept(27);
    }
}
