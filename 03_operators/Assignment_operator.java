/*
 * Assigment operators
 * assign the rigth hand operand value to the left hand operand
 * example: - int x = 5;
 * 
 public class Assignment_operator {
    public static void main(String[] args) {
        int x = 10;
        System.out.println(x);
        int y = x;
        System.out.println(y);
        
    }
}
*/

// programming challenge
// Q : - create a program to swap two numbers

import java.util.Scanner;

public class Assignment_operator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the value of x :- ");
        int x = input.nextInt();
        System.out.print("Enter the value of y :- ");
        int y = input.nextInt();
        int num = x;
        x = y;
        y = num;
        System.out.println("the value of x :- " + x + " is swap to the value of y :- " + y);

    }
}