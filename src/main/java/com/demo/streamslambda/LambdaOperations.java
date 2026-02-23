package com.demo.streamslambda;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class LambdaOperations {
    static void main(String[] args) {
        List<Integer>numList= Arrays.asList(1,2,3,4,5,6,7,8,9,10,11,12,13,14,15);

//        even number
        System.out.println("----------------------answer for even numbers-----------------");
        numList.stream().filter((n)->n%2==0).forEach(System.out::print);
        System.out.println("\n");
//        sum of numbers using reduce
        System.out.println("----------------------answer for sum of numbers-----------------");
        System.out.println(numList.stream().reduce(0,(a,b)->a+b));
        System.out.println("\n");
//        sort in desc order
        System.out.println("----------------------answer for descending order-----------------");
        numList.stream().sorted(Comparator.reverseOrder()).forEach(System.out::print);
        System.out.println("\n");


    }
}
