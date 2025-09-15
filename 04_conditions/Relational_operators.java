/*
 equality :- ==
 inequality :- !=
 relational :- > , < , >= ,<=

 */

import java.util.Scanner;

public class Relational_operators {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter your age :- ");
        int age = input.nextInt();

        if (age >= 18) {
            System.out.println("you are eligible in driving liseces");
        } else {
            System.out.println("you are not  eligible in driving liseces");

        }
    }
}