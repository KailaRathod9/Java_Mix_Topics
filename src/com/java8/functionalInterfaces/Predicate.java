package com.java8.functionalInterfaces;

/*
* Predicate is a predefined functional interface in Java 8
* That takes one argument and returns a boolean value.
* It is mainly used for condition testing.
* It calls test(T obj) internally
* */

@FunctionalInterface
public interface Predicate<T> {

    boolean test(T obj);
}


class MainPredicate {

    public static void main(String[] args) {

        Predicate<Integer> p1 = (Integer num) -> {

            if (num % 2 == 0) {
                return true;
            } else {
                return false;
            }
        };

        System.out.println(p1.test(7));
        System.out.println(p1.test(8));

        Predicate<String> p2 =(String str)->{
            return str.isEmpty();
        };
        System.out.println(p2.test("hello"));
        System.out.println(p2.test(""));
    }
}