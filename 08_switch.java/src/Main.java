//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
package com.company;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int age = sc.nextInt();

        switch(age){
            case (17):
                    System.out.println("You are under 18");
                    break;
            case 18:
                System.out.println("you are going to become an Adult");
                break;
            case 23:
                System.out.println("You are going to join a job !");
                break;
            case 30:
                System.out.println("You are experienced");
                break;
            case 60:
                System.out.println("You are gong to Old Man");
                break;
            default:
                System.out.println("Enjoy your life");
        }
    }
}