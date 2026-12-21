package com.exceptionhandling;

public class MultipleCatchDemo {
    public static void main(String[] args) {
        try {
            String name =null;
            System.out.println(name.length());
            int [] numbers = {10,20,30};
            System.out.println(numbers[5]);
        }catch (NullPointerException e){
            System.out.println("Object reference is null");
        } catch(ArrayIndexOutOfBoundsException e){

        } catch(Exception e){
            System.out.println("Unexpected Exception" + e.getMessage());
        }
    }
}
