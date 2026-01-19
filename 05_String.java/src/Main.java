//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
package com.company;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        String a = "najibur";
        System.out.println(a);

        System.out.println(a.substring(3));
        System.out.println(a.substring(2,5));
        System.out.println(a.replace('r','t'));
        System.out.println(a.startsWith("naj"));
        System.out.println(a.endsWith("bur"));
        System.out.println(a.charAt(2));
        System.out.println(a.indexOf("i"));
        System.out.println(a.equals("Najibur"));
        System.out.println(a.equalsIgnoreCase("Najibur"));


        String  modifiedName = "Harryrry";
        System.out.println(modifiedName.indexOf("rry"));
        System.out.println(modifiedName.indexOf("rry",4));
        System.out.println(modifiedName.lastIndexOf("rry"));
        System.out.println(modifiedName.lastIndexOf("rry",7));



        Scanner sc= new Scanner(System.in);
        System.out.println("Here your string : ");
        String name = sc.nextLine();
        System.out.println("The length : " + name.length());
        System.out.println(name.toLowerCase());
        System.out.println(name.toUpperCase());

        String nonTrimmedString = "    Najibur     ";
        System.out.println(nonTrimmedString);

        String trimmedString = nonTrimmedString.trim();
        System.out.println(trimmedString);

    }
}