//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
//package com.company;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        float num = 7/4.0f * 9/2.0f;
        System.out.println(num);

        char grade = 'B';
        grade = (char)(grade+8);
        System.out.println(grade);

        // Decrypting the grade
        grade = (char)(grade - 8);
        System.out.println(grade);


        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number : ");
        int mango = sc.nextInt();
        System.out.println(mango>8);

        int v = 45;
        int u = 50;
        int a = 3;
        int s = 7;

        int res = (v^2 - u^2) / 2*a*s;
        System.out.println(res);
    }
}