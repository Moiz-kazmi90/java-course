
/* 
import java.util.Scanner;

public class Practice {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the tnumber:");
        int num = input.nextInt();
        if (num > 0) {
            System.out.println("positive");
        } else if (num < 0) {
            System.out.println("negative");
        } else {
            System.out.println("zero");

        }
    }
}  */
// if a number is odd or even
/* 
import java.util.Scanner;

public class Practice {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the tnumber:");
        int num = input.nextInt();

        if (num % 2 == 0) {
            System.out.println("the number is even");
        } else if (num % 2 != 0) {
            System.out.println("the number is odd");
        } else {
            System.out.println("the number does not exist");
        }

    }
}
*/
// common greatest of the three number
/*
import java.util.Scanner;

public class Practice {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the tnumber 1:");
        int num = input.nextInt();
        System.out.print("Enter the tnumber 2:");
        int num1 = input.nextInt();
        System.out.print("Enter the tnumber 3:");
        int num2 = input.nextInt();
        if (num > num1 && num > num2) {

            System.out.println(num);
        } else if (num1 > num && num1 > num2) {

            System.out.println(num1);
        } else if (num2 > num && num2 > num1) {

            System.out.println(num2);
        }
    }

}*/

import java.util.Scanner;

public class Practice {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the tnumber 1:");
        int num = input.nextInt();
        if (num % 400 == 0) {
            System.out.print("You are leap year");
        } else if (num % 4 == 0) {
            System.out.print("You are leap year");

        } else if (num % 100 == 0) {
            System.out.print("You are not leap year");

        } else {
            System.out.print("You are not leap year");

        }
    }

}
