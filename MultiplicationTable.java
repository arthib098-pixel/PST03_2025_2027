package PST;

import java.util.Scanner; // Import the Scanner class to read input

public class MultiplicationTable {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in); 
        
        System.out.println("enter a number:");
        
        // Read the integer input from the user
        int num = sc.nextInt(); 
        
      
        for (int i = 1; i <= 10; i++) {
            
            System.out.println(num + " x " + i + " = " + (num * i));
        }
        
    }
}
