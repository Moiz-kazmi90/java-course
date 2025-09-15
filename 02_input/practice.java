/*
 
import java.util.Scanner;

public class practice {
    public static void main(String[] var0) {
        Scanner input = new Scanner(System.in);
        System.out.print("enter your name : ");
        String name = input.nextLine();
        System.out.println("welcome " + name + " in pakistan");
    }
}
*/

// Q :- print the sum of two number user can take input of two numbers
import java.util.Scanner;

public class practice {
    public static void main(String[] var0) {
        Scanner input = new Scanner(System.in);
        System.out.println("Two number Add Program ");
        System.out.print("Enter First Number : ");
        int num1 = input.nextInt();
        System.out.print("Enter Second Number : ");
        int num2 = input.nextInt();
        int total = num1 + num2;
        System.out.println("The total of two number is :- " + total);
    }
}
