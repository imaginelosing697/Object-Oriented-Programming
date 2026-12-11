// ====================== PROBLEM STATEMENT ====================== //
/*
Design a class 'Complex' with data members for real and imaginary parts.
Provide default and parameterized constructors.
Write a program to perform arithmetic operations on two complex numbers.
*/

package assignment;
import java.util.*;

class Complex_No {

    float real, img; // Data members to store real and imaginary parts

    // Default constructor to initialize complex number with zero values
    public Complex_No() {
        real = 0;
        img = 0;
    }

    // Parameterized constructor to initialize real and imaginary parts
    public Complex_No(float a, float b) {
        real = a;
        img = b;
    }

    // Method to display both complex numbers
    public void Display(Complex_No C1, Complex_No C2) {
        System.out.println("First Complex Numbers =(" + C1.real + ")+(" + C1.img + ")i");
        // Displaying the first complex number

        System.out.println("Second Complex Numbers =(" + C2.real + ")+(" + C2.img + ")i");
        // Displaying the second complex number
    }

    // Method to perform addition of two complex numbers
    public void AddNumbers(Complex_No C1, Complex_No C2) {
        float real, img;

        real = (C1.real + C2.real);
        // Adding the real parts of both complex numbers

        img = (C1.img + C2.img);
        // Adding the imaginary parts of both complex numbers

        System.out.println("Addition of Complex Numbers =(" + real + ")+(" + img + ")i");
        // Displaying the addition result
    }

    // Method to perform subtraction of two complex numbers
    public void SubNumbers(Complex_No C1, Complex_No C2) {
        float real, img;

        real = (C1.real - C2.real);
        // Subtracting the real parts of both complex numbers

        img = (C1.img - C2.img);
        // Subtracting the imaginary parts of both complex numbers

        System.out.println("Substraction of Complex Numbers =(" + real + ")+(" + img + ")i");
        // Displaying the subtraction result
    }

    // Method to perform multiplication of two complex numbers
    public void MultiNumbers(Complex_No C1, Complex_No C2) {
        float real, img;

        real = (C1.real * C2.real - C1.img * C2.img);
        // Calculating the real part using (ac - bd)

        img = (C1.real * C2.img + C1.img * C2.real);
        // Calculating the imaginary part using (ad + bc)

        System.out.println("Multiplication of Complex Numbers =(" + real + ")+(" + img + ")i");
        // Displaying the multiplication result
    }

    // Method to perform division of two complex numbers
    public void DivNumbers(Complex_No C1, Complex_No C2) {
        float real, img;

        real = (C1.real * C2.real + C1.img * C2.img) /
               (C2.real * C2.real + C2.img * C2.img);
        // Calculating the real part of the division result

        img = (C1.img * C2.real - C1.real * C2.img) /
              (C2.real * C2.real + C2.img * C2.img);
        // Calculating the imaginary part of the division result

        System.out.println("Division of Complex Numbers =(" + real + ")+(" + img + ")i");
        // Displaying the division result
    }

}

// ======================= CLASS Main ======================= //
public class Main {

    public static void main(String[] args) {

        float num1, num2;

        // Creating an object using the default constructor
        Complex_No cal = new Complex_No();

        // Creating Scanner object to accept user input
        Scanner Sc = new Scanner(System.in);

        System.out.println("Enter the Complex number in a+bi format : ");

        // Taking input for the first complex number
        System.out.print("Enter real part of First Number: a : ");
        num1 = Sc.nextFloat();

        System.out.print("Enter img part of First Number: b : ");
        num2 = Sc.nextFloat();

        // Creating first complex number using parameterized constructor
        Complex_No Com1 = new Complex_No(num1, num2);

        // Taking input for the second complex number
        System.out.print("Enter real part of Second Number: a : ");
        num1 = Sc.nextFloat();

        System.out.print("Enter img part of Second Number: b : ");
        num2 = Sc.nextFloat();

        // Creating second complex number using parameterized constructor
        Complex_No Com2 = new Complex_No(num1, num2);

        // Closing Scanner object after taking input
        Sc.close();

        System.out.print("\n");

        // Calling method to display both complex numbers
        cal.Display(Com1, Com2);

        System.out.print("\n");

        // Calling method to perform addition
        cal.AddNumbers(Com1, Com2);

        // Calling method to perform subtraction
        cal.SubNumbers(Com1, Com2);

        // Calling method to perform multiplication
        cal.MultiNumbers(Com1, Com2);

        // Calling method to perform division
        cal.DivNumbers(Com1, Com2);

    }

}
