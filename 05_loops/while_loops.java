/* 
public class while_loops {

    public static void main(String[] args) {
        int num = 1;
        while (num <= 10) {
            System.out.println(num);
            num++;
        }
    }
}  */

import java.util.Scanner;

public class while_loops {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int num = 0;
        while (num < 5) {
            int plus = input.nextInt();
            System.out.println(plus);
            num++;
        }
    }
}
