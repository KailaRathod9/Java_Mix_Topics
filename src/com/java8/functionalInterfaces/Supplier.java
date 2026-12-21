package com.java8.functionalInterfaces;

/*
* Supplier is a pre-defined functional interface in Java 8
* That does not take any input but returns a value
* It is mainly used when you want to generate or supply data.
* It calls test() method internally.
* */
public interface Supplier<T>{
    T get();
}
class SupplierMain{
    public static void main(String[] args){
        Supplier<Integer> s1 =() ->{
          return (int) Math.random();
        };
        System.out.println(s1.get());

        Supplier<String> s2 =()->{
           String a = "Shivam";
           String b = "Gupta";
           return a.concat(b);
        };
        System.out.println(s2.get());
    }
}


