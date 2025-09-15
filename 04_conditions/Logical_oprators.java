
/*
 logical operators
 && ,  || , !
 */
import java.util.Scanner;

public class Logical_oprators {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter your age to tax discount :- ");
        int age = input.nextInt();
        System.out.println("are you female / true or false");
        boolean isfemale = input.nextBoolean();

        if (age < 5) {
            System.out.println("YOU HAVE 80 PERCENT DISCOUNT");
        } else if (isfemale) {
            System.out.println("YOU HAVE 50 PERCENT DISCOUNT");

        } else if (age > 60 && !isfemale) {
            System.out.println("YOU HAVE 25 PERCENT DISCOUNT");

        } else {
            System.out.println("you are not discounted person ");

        }
    }
}