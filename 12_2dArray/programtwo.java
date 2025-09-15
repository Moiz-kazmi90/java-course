// Q:- transpose of matrix

import java.util.Scanner;

public class programtwo {
    public static void main(String[] args) {
        Scanner r = new Scanner(System.in);
        int a[][] = new int[2][2];
        System.out.println("Enter The Element");
        for (int i = 0; i <= 1; i++) {
            for (int j = 0; j <= 1; j++) {
                a[i][j] = r.nextInt();
            }
        }
        System.out.println("Array matrix");
        for (int i = 0; i <= 1; i++) {
            for (int j = 0; j <= 1; j++) {
                System.out.print(a[i][j] + " ");
            }
            System.out.print("\n");

        }
        System.out.println("transpose matrix");
        for (int i = 0; i <= 1; i++) {
            for (int j = 0; j <= 1; j++) {
                System.out.print(a[j][i] + " ");
            }
            System.out.print("\n");

        }

    }
}
