package com.java8.functionalInterfaces;
/*
* Functional Interface is na interface that has exatly 1 abstract method
* */
@FunctionalInterface
public interface Greeting {
    void greet();
    //void greet2();  We have only one abstract
}

class Main{
    public static void main(String[] args) {
        Greeting g1 = ()->{
           System.out.println("Hello World");

        };
        g1.greet();
    }
}
