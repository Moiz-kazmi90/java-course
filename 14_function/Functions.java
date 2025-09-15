import java.util.Scanner;

public class Functions {
    // public static int calculatesum(int n1,int n2){
    // int sum = n1 + n2;
    // return sum;
    // }
    public static int calculatemul(int n1, int n2) {
        int sum = n1 * n2;
        return sum;
    }

    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);
        System.out.println("enter the two number");
        int a = inp.nextInt();
        int b = inp.nextInt();
        int calculate = calculatemul(a, b);
        System.out.println("The sum of two number is :-" + calculate);
    }
}
