//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
package com.company;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        /*
        System.out.println("Enter the 1st course mark : ");
        float mark1 = sc.nextFloat();
        System.out.println("Enter the 2nd course mark : ");
        float mark2 = sc.nextFloat();
        System.out.println("Enter the 3rd course mark : ");
        float mark3 = sc.nextFloat();
        System.out.println("Eter the 4th course mark : ");
        float mark4 = sc.nextFloat();
        System.out.println("Enter the 5th course mark : ");
        float mark5 = sc.nextFloat();

        float sum = (mark1+mark2+mark3+mark4+mark5)/5;
        float persentage = (sum/100)*100;
        System.out.println("the persentage is : " + persentage);
        */

        System.out.println("Enter the kilometer : ");
        int kilometer = sc.nextInt();
        float miles = kilometer/1.609f;
        System.out.println("The kilometer to miles is : " + miles);

        System.out.println("Enter the integer numebr : ");
        System.out.println(sc.hasNextInt());

    }
}