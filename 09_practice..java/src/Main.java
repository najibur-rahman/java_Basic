//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
package com.company;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // problem number 1
        /*
        int a = 10;
        if(a = 11){
            System.out.println("i am 11");
        }
        else
            System.out.println("I am not 11");


        // problem number 2
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the English Mark : ");
        byte physics = sc.nextByte();
        System.out.println("Enter the Math mark : ");
        byte Math = sc.nextByte();
        System.out.println("Enter the chemistry mark : ");
        byte chemistry = sc.nextByte();

        float avg = (physics+Math+chemistry)/3.0f;

        if(avg >= 40 && physics >= 30 && Math >= 30 && chemistry >= 30){
            System.out.println("Congratulations you are passed ");
        }
        else
            System.out.println("Sorry You are Fail");


            */

        // problem 3
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the income in Lakhs per income : ");
        float tax = sc.nextFloat();
        float income = 3.3f;
        if(tax < 2.5){
            tax = tax+0;
        }
        else if(tax > 2.5f && tax <5f){
            tax =tax + 0.05f * (income - 2.5f);
        }
        else if(tax > 5f && tax < 10.0f){
            tax = tax + 0.05f*(5.0f - 2.5f);
            tax = tax + 0.2f * (income - 5f);
        }
        else if(tax > 10.0f){
            tax = tax + 0.05f*(5.0f - 2.5f);
            tax = tax + 0.2f * (10.0f - 5.0f);
            tax = tax + 0.3f * (income - 10.0f);
        }
        System.out.println("The total tas paid by the employee is : " + tax);
    }
}