import java.util.Scanner;

class factorial {
    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);
        System.out.println("enter the factorial number");
        int n = inp.nextInt();
        factorial r = new factorial();
        int b = r.fact(n);
        System.out.println("Factorial of n Natural number :" + b);
    }

    int fact(int a) {
        if (a == 1) {
            return 1;
        } else {
            return a * fact(a - 1);
        }
    }
}
