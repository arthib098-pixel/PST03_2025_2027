package PST; 

import java.util.Scanner;


public class SumOfTwoDigits {

	public static void main(String[] args) {
		int a, b, sum;

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first digit: ");
        a = sc.nextInt();

        System.out.print("Enter second digit: ");
        b = sc.nextInt();

        sum = a + b;

        System.out.println("Sum of two digits = " + sum);
    }
}

