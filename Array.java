package PST;

import java.util.Scanner;

public class Array {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); 
        int Arr[] = new int[10]; 

        System.out.println("Enter 10 integers: ");
        for (int i = 0; i < 10; i++) {
            Arr[i] = sc.nextInt(); 
        }

        System.out.println("The elements in the array are: ");
        for (int i = 0; i < 10; i++) {
            System.out.println(Arr[i]);
        }

        sc.close(); 
    }
}
