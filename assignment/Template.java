//Problem Statement::
/*
 * Implement a generic program using any collection class to count the number
 * of elements in a collection that have a specific property such as even number,
 * odd number, prime number and palindromes.
 */

package assignment;

import java.util.*;
import java.util.function.Predicate;

class Number {

    //========================================= GENERIC COUNT METHOD =========================================//

    // Generic method to count elements satisfying a specific condition
    public static <T> int count(Collection<T> collection, Predicate<T> condition) {
        int count = 0;

        for (T element : collection) {
            if (condition.test(element)) {
                count++;
            }
        }

        return count;
    }

    //========================================= PRIME METHOD =========================================//

    // Method to check whether a number is prime
    public static boolean prime(Integer a) {

        if (a <= 1)
            return false;

        for (int i = 2; i <= Math.sqrt(a); i++) {
            if (a % i == 0)
                return false;
        }

        return true;
    }

    //========================================= PALLINDROME METHOD =========================================//

    // Method to check whether a string is palindrome
    public static boolean Pallindrome(String s) {

        s = s.toLowerCase();

        StringBuffer sb = new StringBuffer(s);

        String ss = new String(sb.reverse());

        return s.equals(ss);
    }
}

//========================================= MAIN CLASS =========================================//

public class Template {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        aa:
        while (true) {

            System.out.println("\n\t==== MENU BAR ====");
            System.out.println("\n\t1.Integer Collection");
            System.out.println("\t2.String Collection");
            System.out.println("\t3.Exit");

            System.out.print("\nEnter your choice :: ");
            int c = sc.nextInt();

            switch (c) {

            case 1:

                // Creating an ArrayList to store integers
                ArrayList<Integer> numbers = new ArrayList<>();

                System.out.print("Enter size of collection :: ");
                int n = sc.nextInt();

                System.out.print("Enter collection elements :: ");

                for (int i = 0; i < n; i++) {
                    numbers.add(sc.nextInt());
                }

                System.out.println("Entered Collection :: " + numbers);

                System.out.println("\n1.Even Numbers");
                System.out.println("2.Odd Numbers");
                System.out.println("3.Prime Numbers");

                System.out.print("Enter property to count :: ");
                int choice = sc.nextInt();

                switch (choice) {

                case 1:
                    System.out.println("Count of Even Numbers :: "
                            + Number.count(numbers, x -> x % 2 == 0));
                    break;

                case 2:
                    System.out.println("Count of Odd Numbers :: "
                            + Number.count(numbers, x -> x % 2 != 0));
                    break;

                case 3:
                    System.out.println("Count of Prime Numbers :: "
                            + Number.count(numbers, x -> Number.prime(x)));
                    break;

                default:
                    System.out.println("Invalid Input !!!");
                }

                break;

            case 2:

                // Creating an ArrayList to store strings
                ArrayList<String> strings = new ArrayList<>();

                System.out.print("Enter size of collection :: ");
                int size = sc.nextInt();

                System.out.print("Enter collection elements :: ");

                for (int i = 0; i < size; i++) {
                    strings.add(sc.next());
                }

                System.out.println("Entered Collection :: " + strings);

                // Counting palindrome strings
                System.out.println("Count of Palindrome Strings :: "
                        + Number.count(strings, x -> Number.Pallindrome(x)));

                break;

            case 3:

                System.out.println("Program Exited Successfully !!!");
                break aa;

            default:

                System.out.println("Invalid Input !!!");
            }

            System.out.println("======================================================");
        }

        // Closing Scanner only once
        sc.close();
    }
}
