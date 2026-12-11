// ====================== PROBLEM STATEMENT ====================== //
/*
Design and develop inheritance for a given case study.
Identify objects and relationships and implement inheritance wherever applicable.

Employee class contains Emp_name, Emp_id, Address, Mail_id and Mobile_no.
Inherit Programmer, Team Lead, Assistant Project Manager and Project Manager
classes from Employee class.

Add Basic Pay (BP) as a member of all inherited classes.

Salary calculations:
DA = 97% of BP
HRA = 10% of BP
PF = 12% of BP
Staff Club Fund = 0.1% of BP

Generate pay slips for employees with their gross and net salary.
*/

package assignment;
import java.util.*;

// ======================= CLASS EMPLOYEE ======================= //
class Employee {

    Scanner sc = new Scanner(System.in); // Scanner object for accepting input

    // Declaration of common employee data members
    String emp_name;
    String address;
    String mail_id;
    long mobile_no;
    int emp_id;
    double basic_pay;

    // Static variable used to generate employee IDs
    static int id = 10000;

    // Variables to store gross salary, net salary and deductions
    double net_salary, gross_salary;
    double hra, da, pf, staff_club_fund;

    // Constructor of Employee class
    Employee() {
        id++; // Incrementing employee ID
    }

    // Method to accept employee details
    void input() {

        System.out.print("Enter the name of Employee: ");
        emp_name = sc.nextLine(); // Accepting employee name

        System.out.print("Employee ID:  ");
        emp_id = sc.nextInt(); // Accepting employee ID

        emp_id = id; // Assigning automatically generated employee ID

        System.out.print("Enter Address:  ");
        address = sc.next(); // Accepting employee address

        System.out.print("Enter Mobile No.:  ");
        mobile_no = sc.nextLong(); // Accepting mobile number
    }

    // Method to display employee details
    void display() {

        System.out.println("****************************************************************");
        System.out.println("EMP NAME\tID \tADDRESS\t\tMOBILE");
        System.out.println("****************************************************************");

        // Displaying employee information
        System.out.println(emp_name + "\t\t" + emp_id + "\t" + address + "\t\t" + mobile_no + "\n");
    }

    // Method to calculate employee salary
    void salary() {

        da = basic_pay * .97; // Calculating Dearness Allowance (97% of basic pay)
        hra = basic_pay * .10; // Calculating House Rent Allowance (10% of basic pay)
        pf = basic_pay * .12; // Calculating Provident Fund (12% of basic pay)
        staff_club_fund = basic_pay * 0.001; // Calculating Staff Club Fund (0.1% of basic pay)

        gross_salary = basic_pay + hra; // Calculating gross salary

        int k = 0;

        // Loop to calculate additional bonus based on extra work
        while (k < 3) {

            System.out.println("   DOES DO YO HAVE DONE ANY EXTRA WORK \n\t1. PATENT \n\t2. OTHER BENIFICIAL WORK \n\t3.NO  ");
            System.out.print("Choice::");

            k = sc.nextInt();

            if (k == 1) // If employee has completed a patent
                gross_salary += 3000; // Adding Rs. 3000 bonus

            else if (k == 2) // If employee has completed other beneficial work
                gross_salary += 2000; // Adding Rs. 2000 bonus

            else if (k == 3) // If employee has not done extra work
                break;

            else // Handling invalid choice
                System.out.println("INVALID CHOICE.");
        }

        // Calculating net salary after deductions
        net_salary = gross_salary - pf - staff_club_fund;

        System.out.println("=================================================================================");
    }

    // Method to generate and display employee salary slip
    void salary_slip() {

        System.out.println("****************************************************************");
        System.out.println(" BASIC   PAY         :   " + basic_pay);
        System.out.println(" HRA                  :   " + hra);
        System.out.println(" PF                   :   " + pf);
        System.out.println(" GROSS SALARY         :   " + gross_salary);
        System.out.println(" NET SALARY           :   " + net_salary);
        System.out.println("****************************************************************");
    }
}


//************************ CLASS PROGRAMMER ************************//

// Programmer class inherits common properties and methods from Employee
class Programmer extends Employee {

    // Method to accept Programmer details and basic pay
    void read_programmer() {

        input(); // Calling Employee class input method

        boolean a = false;

        // Loop for validating Programmer basic pay
        while (a == false) {

            System.out.print("BASIC PAY[30000-40000]: ");
            basic_pay = sc.nextDouble();

            if (basic_pay > 40000 || basic_pay < 30000) {

                // Displaying error if basic pay is outside the allowed range
                System.out.println("SORRY!!!!!! BASIC  PAY FOR PROGRAMMER  MUST BETWEEN  [30000 - 40000]  \nTRY AGAIN.....");
                a = false;
            }

            else
                a = true; // Accepting valid basic pay
        }

        System.out.println("=================================================================================");
    }

    // Static method to search Programmer using employee ID
    static void search(Programmer arr[], int key, int n) {

        // Traversing Programmer array to find employee
        for (int i = 0; i < n; i++) {

            if (arr[i].emp_id == key) {

                System.out.println("       EMPLOYEE  FOUND  ");

                arr[i].display(); // Displaying Programmer details
                arr[i].salary_slip(); // Displaying Programmer salary slip
            }

            else {

                // Displaying message if Programmer is not found
                System.out.println("  EMPLOYEEE   WITH  ID  " + key + "  NOT FOUND IN  PROGRAMMERS  ");
            }
        }
    }
}


//************************ CLASS TEAMLEAD ************************//

// Teamlead class inherits Employee class
class Teamlead extends Employee {

    // Method to accept Teamlead details and basic pay
    void read_teamlead() {

        input(); // Calling Employee class input method

        boolean a = false;

        // Loop for validating Teamlead basic pay
        while (a == false) {

            System.out.print("BASIC   PAY  [40000 - 50000] : ");
            basic_pay = sc.nextDouble();

            if (basic_pay > 50000 || basic_pay < 40000) {

                // Checking whether basic pay is within the specified range
                System.out.println("SORRY!!!!!! BASIC  PAY FOR TEAMLEAD  MUST BETWEEN  [40000 - 50000] \nTRY AGAIN.....");
                a = false;
            }

            else
                a = true; // Accepting valid basic pay
        }

        System.out.println("=================================================================================");
    }

    // Static method to search Teamlead using employee ID
    static void search(Teamlead arr[], int key, int n) {

        // Traversing Teamlead array to search employee
        for (int i = 0; i < n; i++) {

            if (arr[i].emp_id == key) {

                System.out.println("       EMPLOYEE  FOUND  ");

                arr[i].display(); // Displaying Teamlead details
                arr[i].salary_slip(); // Displaying Teamlead salary slip
            }

            else {

                // Displaying message if Teamlead is not found
                System.out.println("  EMPLOYEEE   WITH  ID  " + key + "  NOT FOUND IN  TEAMLEAD  ");
            }
        }
    }
}


//************************ CLASS ASST_PRO_MANAGER ************************//

// Assistant Project Manager class inherits Employee class
class Asst_pro_manager extends Employee {

    // Method to accept Assistant Project Manager details
    void read_Asst_pro_manager() {

        input(); // Calling Employee class input method

        boolean a = false;

        // Loop for validating Assistant Project Manager basic pay
        while (a == false) {

            System.out.print("BASIC   PAY  [50000 - 60000] : ");
            basic_pay = sc.nextDouble();

            if (basic_pay > 60000 || basic_pay < 50000) {

                // Checking whether basic pay is within the specified range
                System.out.println("SORRY!!!!!! BASIC  PAY FOR TEAMLEAD  MUST BETWEEN  [50000 - 60000] \nTRY AGAIN.....");
                a = false;
            }

            else
                a = true; // Accepting valid basic pay
        }

        System.out.println("=================================================================================");
    }

    // Static method to search Assistant Project Manager using employee ID
    static void search(Asst_pro_manager arr[], int key, int n) {

        // Traversing Assistant Project Manager array
        for (int i = 0; i < n; i++) {

            if (arr[i].emp_id == key) {

                System.out.println("       EMPLOYEE  FOUND  ");

                arr[i].display(); // Displaying employee details
                arr[i].salary_slip(); // Displaying salary slip
            }

            else {

                // Displaying message if employee is not found
                System.out.println("  EMPLOYEEE   WITH  ID  " + key + "  NOT FOUND IN  TEAMLEAD  ");
            }
        }
    }
}


//************************ CLASS PRO_MANAGER ************************//

// Project Manager class inherits Employee class
class Pro_manager extends Employee {

    // Method to accept Project Manager details and basic pay
    void read_Pro_manager() {

        input(); // Calling Employee class input method

        boolean a = false;

        // Loop for validating Project Manager basic pay
        while (a == false) {

            System.out.print("BASIC   PAY  [60000 - 70000] : ");
            basic_pay = sc.nextDouble();

            if (basic_pay > 70000 || basic_pay < 60000) {

                // Checking whether basic pay is within the specified range
                System.out.println("SORRY!!!!!! BASIC  PAY FOR TEAMLEAD  MUST BETWEEN  [60000 - 70000] \nTRY AGAIN.....");
                a = false;
            }

            else
                a = true; // Accepting valid basic pay
        }

        System.out.println("=================================================================================");
    }

    // Static method to search Project Manager using employee ID
    static void search(Pro_manager arr, int key) {

        // Comparing employee ID with the given search key
        if (arr.emp_id == key) {

            System.out.println("       EMPLOYEE  FOUND  ");

            arr.display(); // Displaying Project Manager details
            arr.salary_slip(); // Displaying Project Manager salary slip
        }

        else {

            // Displaying message if Project Manager is not found
            System.out.println("  EMPLOYEEE   WITH  ID  " + key + "  NOT FOUND IN  TEAMLEAD  ");
        }
    }
}


//************************ CLASS MAIN ************************//

public class Inheritance {

    public static void main(String[] args) {

        // Creating Scanner object to accept menu choices
        Scanner sc = new Scanner(System.in);

        // Creating arrays to store Programmer objects
        Programmer p[] = new Programmer[3];

        // Creating arrays to store Teamlead objects
        Teamlead t[] = new Teamlead[3];

        // Creating arrays to store Assistant Project Manager objects
        Asst_pro_manager a[] = new Asst_pro_manager[2];

        // Creating object of Project Manager class
        Pro_manager m = new Pro_manager();

        // Label used to exit the main menu loop
        aa:

        do {

            // Displaying the main menu
            System.out.println("=================================================================================");
            System.out.println(" MAIN  MENU  \n\n1.PROGRAMMER \n2.TEAM LEAD \n3.ASSISTANT PROJECT MANAGER \n4.PROJECT MANAGER \n5.EMPLOYEE SEARCH \n6.EXIT");

            System.out.print("Choice::");
            int k = sc.nextInt(); // Accepting user's menu choice

            System.out.println("=================================================================================");

            int op;

            // Variables used to check whether memory has been allocated
            // and employee details have been entered for each category
            int assign1 = 0, assign2 = 0, assign3 = 0, assign4 = 0;

            // Switch statement to perform operations based on main menu choice
            switch (k) {

            case 1:
                // If user selects Programmer section
                do {

                    // Displaying Programmer menu
                    System.out.print("\tPROGRAMMER  MENU .....\n\t1. INPUT \n\t2. DISPLAY  \n\t3. EXIT FROM PROGRAMMER \n\tChoice::");

                    op = sc.nextInt(); // Accepting Programmer menu choice

                    System.out.println("=================================================================================");

                    if (op == 1) {

                        // Indicating that Programmer details have been entered
                        assign1 = 6;

                        // Creating and initializing Programmer objects
                        for (int i = 0; i < 3; i++) {

                            p[i] = new Programmer(); // Creating Programmer object

                            p[i].read_programmer(); // Accepting Programmer details

                            p[i].salary(); // Calculating Programmer salary
                        }
                    }

                    else if (op == 2 && assign1 == 6) {

                        // Displaying details and salary slips of all Programmers
                        for (int i = 0; i < 3; i++) {

                            p[i].display(); // Displaying Programmer details

                            p[i].salary_slip(); // Displaying salary slip
                        }
                    }

                    else if (op == 2 && assign1 != 6)

                        // Displaying message if Programmer details are not entered
                        System.out.println("  MEMORY  NOT  ALLOCATED  TO  PROGRAMMERS  DETAIL  YET...  ");

                    System.out.println("===================================================================================================");

                } while (op != 3); // Repeating until user exits Programmer section

                break;


            case 2:
                // If user selects Teamlead section
                do {

                    // Displaying Teamlead menu
                    System.out.print("\tTEAMLEAD  MENU .....\n\t1. INPUT \n\t2. DISPLAY  \n\t3. EXIT FROM TEAMLEAD SECTION  \n\tChoice::");

                    op = sc.nextInt();

                    System.out.println("===================================================================================================");

                    if (op == 1) {

                        // Indicating that Teamlead details have been entered
                        assign2 = 4;

                        // Creating and initializing Teamlead objects
                        for (int i = 0; i < 3; i++) {

                            t[i] = new Teamlead(); // Creating Teamlead object

                            t[i].read_teamlead(); // Accepting Teamlead details

                            t[i].salary(); // Calculating Teamlead salary
                        }
                    }

                    else if (op == 2 && assign2 == 4) {

                        // Displaying details and salary slips of all Teamleads
                        for (int i = 0; i < 3; i++) {

                            t[i].display(); // Displaying Teamlead details

                            t[i].salary_slip(); // Displaying salary slip
                        }
                    }

                    else if (op == 2 && assign1 != 6)

                        // Displaying message if Teamlead details are not available
                        System.out.println("  MEMORY  NOT  ALLOCATED  TO  TEAMLEADS  DETAIL  YET...  ");

                    System.out.println("===================================================================================================");

                } while (op != 3); // Repeating until user exits Teamlead section

                break;


            case 3:
                // If user selects Assistant Project Manager section
                do {

                    // Displaying Assistant Manager menu
                    System.out.print("\tASSISTANT MANAGER MENU .....\n\t1. INPUT \n\t2. DISPLAY  \n\t3. EXIT FROM  ASSISTANT MANAGER \n\tChoice::");

                    op = sc.nextInt();

                    System.out.println("===================================================================================================");

                    if (op == 1) {

                        // Indicating that Assistant Project Manager details are entered
                        assign3 = 2;

                        // Creating and initializing Assistant Project Manager objects
                        for (int i = 0; i < 2; i++) {

                            a[i] = new Asst_pro_manager(); // Creating object

                            a[i].read_Asst_pro_manager(); // Accepting employee details

                            a[i].salary(); // Calculating salary
                        }
                    }

                    else if (op == 2 && assign3 == 2) {

                        // Displaying details and salary slips of Assistant Managers
                        for (int i = 0; i < 2; i++) {

                            a[i].display(); // Displaying employee details

                            a[i].salary_slip(); // Displaying salary slip
                        }
                    }

                    else if (op == 2 && assign1 != 6)

                        // Displaying message if employee details are not available
                        System.out.println("  MEMORY  NOT  ALLOCATED  TO  PROGRAMMERS  DETAIL  YET...  ");

                    System.out.println("===================================================================================================");

                } while (op != 3); // Repeating until user exits Assistant Manager section

                break;


            case 4:
                // If user selects Project Manager section
                do {

                    // Displaying Project Manager menu
                    System.out.print("\tPROJECT MANAGER MENU .....\n\t1. INPUT \n\t2. DISPLAY  \n\t3. EXIT FROM  PROJECT  MANAGER  SECTION \n\tChoice::");

                    op = sc.nextInt();

                    System.out.println("===================================================================================================");

                    if (op == 1) {

                        // Indicating that Project Manager details have been entered
                        assign4 = 1;

                        m.read_Pro_manager(); // Accepting Project Manager details

                        m.salary(); // Calculating Project Manager salary
                    }

                    else if (op == 2 && assign4 == 1) {

                        m.display(); // Displaying Project Manager details

                        m.salary_slip(); // Displaying Project Manager salary slip
                    }

                    else if (op == 2 && assign1 != 6)

                        // Displaying message if Project Manager details are unavailable
                        System.out.println("  MEMORY  NOT  ALLOCATED  TO  PROGRAMMERS  DETAIL  YET...  ");

                    System.out.println("===================================================================================================");

                } while (op != 3); // Repeating until user exits Project Manager section

                break;


            case 5:
                // Employee search section
                String des;
                int key;

                // Accepting designation of employee to be searched
                System.out.print("ENTER  THE  DISIGNATION  OF  EMPLOYEE  YOU  WANT  TO  SEARCH : ");
                des = sc.next();

                // Accepting employee ID for searching
                System.out.print("Enter Emplyee ID:");
                key = sc.nextInt();

                // Searching employee based on entered designation
                if (des.toLowerCase().equals("programmer")) {

                    // Searching in Programmer array
                    Programmer.search(p, key, 6);
                }

                else if (des.toLowerCase().equals("teamlead")) {

                    // Searching in Teamlead array
                    Teamlead.search(t, key, 4);
                }

                else if (des.toLowerCase().equals("assistant")) {

                    // Searching in Assistant Project Manager array
                    Asst_pro_manager.search(a, key, 2);
                }

                else if (des.toLowerCase().equals("manager")) {

                    // Searching in Project Manager object
                    Pro_manager.search(m, key);
                }

                else {

                    // Handling invalid designation entered by user
                    System.out.println("INVALID INPUT");
                }

                System.out.println("===================================================================================================");

                break;


            case 6:
                // Exit option selected by user
                System.out.print("Would you like to Exit\n\t1.YES\n\t2.No\n\tChoice::");

                int temp = sc.nextInt();

                // Checking whether user confirms program termination
                if (temp == 1)

                    break aa; // Exiting the main menu loop


            default:
                // Handling invalid main menu choices
                System.out.println("   INVALID   ");
            }

        } while (true); // Continuously displaying main menu until exit

        sc.close(); // Closing Scanner object
    }
}


//********************************************************************//