// Problem Statement::
/*
Implement a program to handle Arithmetic exception, Array Index Out of Bounds.
The user enters two numbers Num1 and Num2. The division of Num1 and Num2 is displayed.
If Num1 and Num2 are not integers, the program would throw a Number Format Exception.
If Num2 were zero, the program would throw an Arithmetic Exception. Display the exception.
*/

package assignment;
import java.util.*;

// Class to demonstrate different types of exception handling
class exception {

    // Method to handle Arithmetic Exception
    void arthmaticException(Scanner sc) {

        boolean valid = false;

        // Repeat until valid division is performed
        while(!valid) {
            try {
                System.out.println("Enter Two Numbers ::");

                int num1 = sc.nextInt();    // Accept first number
                int num2 = sc.nextInt();    // Accept second number

                double c = (double) num1 / num2;    // Divide two numbers

                System.out.println("Division is " + c);

                valid = true;
            }
            catch(ArithmeticException e) {
                // Handles division by zero
                System.out.println("\t\tCannot Divide by Zero \n\t\tEnter Valid Denominator....\n");
            }
        }
    }

    // Method to handle Array Index Out Of Bounds Exception
    void ArrayOutOfBound(int[] arr, Scanner sc) {

        boolean valid = false;

        // Repeat until a valid array index is entered
        while(!valid) {
            try {
                System.out.print("\nEnter the Index No. of Element which you want to print ::");

                int i = sc.nextInt();    // Accept array index

                System.out.println(arr[i] + " is present at given index");

                valid = true;
            }
            catch(ArrayIndexOutOfBoundsException e) {
                // Handles invalid array index
                System.out.println("\t\tInvalid Index try again...\n");
            }
        }
    }

    // Method to handle Number Format Exception
    void NumberFormat(Scanner sc) {

        boolean valid = false;

        // Repeat until valid integers are entered
        while(!valid) {
            try {
                System.out.print("Enter first number:: ");

                String num1 = sc.next();    // Accept first number as string

                System.out.print("Enter Second number:: ");

                String num2 = sc.next();    // Accept second number as string

                int a = Integer.parseInt(num1);    // Convert string to integer
                int b = Integer.parseInt(num2);    // Convert string to integer

                System.out.println("\nEntered Numbers are integers::" + a + " , " + b);

                valid = true;
            }
            catch(NumberFormatException e) {
                // Handles invalid string-to-integer conversion
                System.out.println("\t\tNumbers You have Enter are not Integers \n\t\tPlease try again...\n");
            }
        }
    }
}

//======================= CLASS Main =======================//

public class Exception {

    public static void main(String[] args) {

        // Create object of exception class
        exception e = new exception();

        // Create one Scanner object for the entire program
        Scanner sc = new Scanner(System.in);

        int n;

        do {
            // Display menu
            System.out.println("\nEnter the Choice which you want to check type of error "
                              + "\n\t\t1] Arithmaticexception"
                              + "\t2] ArrayOutOfBound"
                              + "\n\t\t3] NumberFormat"
                              + "\t\t4] Exit");

            n = sc.nextInt();

            // Execute selected operation
            switch(n) {

            case 1:
                // Demonstrate Arithmetic Exception
                e.arthmaticException(sc);

                System.out.println("==========================================================");
                break;

            case 2:
                // Demonstrate Array Index Out Of Bounds Exception
                int[] arr = {1,4,5,2,3,8};

                e.ArrayOutOfBound(arr, sc);

                System.out.println("==========================================================");
                break;

            case 3:
                // Demonstrate Number Format Exception
                e.NumberFormat(sc);

                System.out.println("==========================================================");
                break;

            case 4:
                // Exit the program
                n = 0;

                System.out.println("==========================================================");
                break;

            default:
                // Handle invalid menu choice
                System.out.println("INVALID INPUT !!!");

                System.out.println("==========================================================");
            }

        } while(n != 0);

        // Close Scanner after all operations are completed
        sc.close();
    }
}
