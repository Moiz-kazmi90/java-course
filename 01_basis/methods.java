import java.util.Scanner;

class methods {
    int n1, n2, add, sub, mul, div, rem;

    public static void main(String[] args) {
        methods fun = new methods();
        fun.input();
        fun.process();
        fun.output();
    }

    void input() {
        System.out.println("Enter the element");
        Scanner r = new Scanner(System.in);
        n1 = r.nextInt();
        n2 = r.nextInt();
    }

    void process() {
        add = n1 + n2;
        sub = n1 - n2;
        mul = n1 * n2;
        div = n1 / n2;
        rem = n1 % n2;
    }

    void output() {
        System.out.println("sum of two number is :- " + add);
        System.out.println("sub of two number is :- " + sub);
        System.out.println("multiply of two number is :- " + mul);
        System.out.println("divide of two number is :- " + div);
        System.out.println("reminder of two number is :- " + rem);

    }
}
