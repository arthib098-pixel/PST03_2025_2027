package PST;

import java.util.Scanner;

public class EvenOdd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] a = new int[5];

        System.out.println("Enter 5 numbers:");
        for (int i = 0; i < 5; i++) {
            a[i] = sc.nextInt();
        }

        System.out.println("Even numbers:");
        for (int i = 0; i < 5; i++) {
            if (a[i] % 2 == 0)
                System.out.print(a[i] + " ");
        }

        System.out.println("\nOdd numbers:");
        for (int i = 0; i < 5; i++) {
            if (a[i] % 2 != 0)
                System.out.print(a[i] + " ");
        }

        sc.close();
    }
}
