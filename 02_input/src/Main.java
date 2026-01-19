package com.company;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("It's working ?");

        Scanner sc =new Scanner(System.in);
/*
        System.out.print("Enter number 1 : ");
        int a = sc.nextInt();
        System.out.print("Enter number 2 : ");
        int b = sc.nextInt();
        int sum = a+b;
        System.out.println("The sum of two number is : "+sum);


        System.out.print("Enter the first float numbr : ");
        float c = sc.nextFloat();
        System.out.print("Enter the second float number : ");
        float d = sc.nextFloat();
        float sum1 = c+d;
        System.out.println("The sum is two numbr are " + sum1);
*/

        System.out.print("Enter the taking any string : ");
        String str = sc.nextLine();
        System.out.println("The string is : " + str);


        System.out.println("Enter the any number : ");
        boolean b1 = sc.hasNextInt();
        System.out.println("The boolean is : " + b1);



    }
}