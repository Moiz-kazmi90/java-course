/*
 * - :- convert positive value into negative :- x = -y
 * pre increment : - x = ++y
 * pre decrement : - x = --y
 * post increment : - x = y++
 * post decrement : - x = y--
 */

public class unary_operators {
    public static void main(String[] args) {
        int x = 5;
        int y = -x;
        System.out.println(y);

        int a = 5;
        a = a + 1;
        System.out.println(a);
        a += 1;
        System.out.println(a);
        a++;
        System.out.println(a);
    }

}