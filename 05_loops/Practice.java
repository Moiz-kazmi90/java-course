// import java.util.Scanner;

// Q : - multiplication of the number user given the output
/* 

public class Practice {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter your number please:- ");
        int num = input.nextInt();
        table(num);
    }

    public static void table(int num) {
        int number = 0;
        int i = 1;
        while (i <= 10) {
            number = num * i;
            System.out.println(num + " X " + i + "=" + number);
            i++;
        }

    }
} */
/* 
public class Practice {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter your number please:- ");
        int num = input.nextInt();
        int odd = oddsum(num);
        System.out.println("the sum of odd is " + odd);
    }

    public static int oddsum(int num) {
        int i = 1;
        int odd = 0;
        while (i <= num) {
            System.out.println(i);
            odd = odd + i;
            i = i + 2;

        }
        return odd;

    }

}*/
// calculate the factorial program
/* 
public class Practice {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the number :- ");
        int fact = input.nextInt();
        int f = factorial(fact);
        System.out.println("the factorial of " + fact + " is " + f);

    }

    public static int factorial(int fact) {
        int f = 1;
        int i = 1;

        while (i <= fact) {

            f = f * i;
            i++;
        }
        return f;
    }

}*/
// create a program sum of the digit in the number
/*

public class Practice {
    
public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    System.out.print("Enter the number :- ");
    int num = input.nextInt();
    int sum = sumofdidit(num);
    System.out.println(sum);
    
}

    public static int sumofdidit(int num) {
        int sum = 0;
        while (num > 0) {
            sum += num % 10;
            num /= 10;
        }
        return sum;
        
    }
}
*/
// Q:- write the program to find integer number  common divisor of two numbers
//   Q :- same as gcd program
/*
 
public class Practice {
    
    public static void main(String[] args) {
        System.out.println("WELCOME TO GCD PROGRAM");
        Scanner input = new Scanner(System.in);
        System.out.print("ENTER THE FIRST NUMBER :- ");
        int num1 = input.nextInt();
        System.out.print("ENTER THE SECOND NUMBER :- ");
        int num2 = input.nextInt();
        int GCD = greatercommondivisor(num1, num2);
        System.out.println(GCD);

    }

    public static int greatercommondivisor(int n1, int n2) {

        int b = 0;
        if (n1 > n2) {
            b = n1;
        }
        if (n2 > n1) {
            b = n2;
        }
        int gcd = 1;
        
        int i = 2;
        int r = 0;
        int r1 = 0;
        while (i <= b) {
            r = n1 % i;
            r1 = n2 % i;
            
            if (r == 0 && r1 == 0) {
                gcd = i;
                
            }
            i++;
        }
        return gcd;
        
    }
    
}

*/

// Q:- write a program to find the lcm of two numbers
public class Practice {

    public static void main(String[] args) {
        int n = 6;
        int n1 = 9;
        int f = 0;
        int g = 0;

        int i = 1;
        while (i <= n1) {
            f = n * i;
            if (f % n1 == 0) {
                System.out.println(f);
                break;
            }
            i++;
        }

    }
}