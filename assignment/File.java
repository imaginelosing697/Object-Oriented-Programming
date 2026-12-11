//Problem Statement::
/*
  Implement a student record database using files with the following operations:
  1. Create Database
  2. Display Database
  3. Delete Record
  4. Update Record
  5. Search Record

  Each student has Student_id, Name, Roll_no, Class, Marks, and Address.
*/

package assignment;

import java.io.*;
import java.util.*;
import java.nio.file.*;


// ========================= FILE1 CLASS =========================//

class Database {

    // Creating one Scanner object for the entire program
    static Scanner sc = new Scanner(System.in);

    // ---------------------- addRecords method ---------------------- //

    public void addRecords() throws IOException {

        // Create or Modify a file for Database
        try (PrintWriter pw = new PrintWriter(new BufferedWriter(
                new FileWriter("sample.txt", true)))) {

            String studentname, address, s;
            int studentid, rollno, Class;
            float marks;

            boolean addMore = false;

            do {

                System.out.print("\nEnter Student Name: ");
                studentname = sc.nextLine();

                System.out.print("Student Id: ");
                studentid = Integer.parseInt(sc.nextLine());

                System.out.print("Roll no: ");
                rollno = Integer.parseInt(sc.nextLine());

                System.out.print("Address: ");
                address = sc.nextLine();

                System.out.print("Class: ");
                Class = Integer.parseInt(sc.nextLine());

                System.out.print("Marks : ");
                marks = Float.parseFloat(sc.nextLine());

                // Appending student data into the file using | separator
                pw.println(studentname + "|" + studentid + "|" + rollno
                        + "|" + address + "|" + Class + "|" + marks);

                System.out.print("\nRecords added successfully !"
                        + "\n\nDo you want to add more records ? (y/n) : ");

                s = sc.nextLine();

                if (s.equalsIgnoreCase("y")) {
                    addMore = true;
                    System.out.println();
                }
                else {
                    addMore = false;
                }

            } while (addMore);
        }
    }


    // ---------------------- readRecords method ---------------------- //

    public void readRecords() throws IOException {

        try {

            // Open the file
            BufferedReader file = new BufferedReader(new FileReader("sample.txt"));

            String name;

            // Read records from the file
            while ((name = file.readLine()) != null) {

                // Replace separator with readable formatting
                System.out.println(name.replace("|", "    "));

                System.out.println("");
            }

            file.close();
        }

        catch (FileNotFoundException e) {
            System.out.println("\nERROR : File not Found !!!");
        }
    }


    // ---------------------- searchRecords method ---------------------- //

    public void searchRecords() throws IOException {

        try {

            // Open the file
            BufferedReader file = new BufferedReader(new FileReader("sample.txt"));

            String name;
            int flag = 0;

            System.out.print("Enter an id of the student you want to search: ");

            String searchname = sc.nextLine();

            // Read records from the file
            while ((name = file.readLine()) != null) {

                String[] line = name.split("\\|", -1);

                if (searchname.equalsIgnoreCase(line[1])) {

                    System.out.println("Record found");

                    System.out.println(name.replace("|", "    "));

                    System.out.println("");

                    flag = 1;
                    break;
                }
            }

            if (flag == 0)
                System.out.println("Record not found");

            file.close();
        }

        catch (FileNotFoundException e) {
            System.out.println("\nERROR : File not Found !!!");
        }
    }


    // ---------------------- deleteRecords method ---------------------- //

    public void deleteRecords() throws IOException {

        try {

            // Open the original file and temporary file
            BufferedReader file1 = new BufferedReader(new FileReader("sample.txt"));

            PrintWriter pw = new PrintWriter(new BufferedWriter(
                    new FileWriter("new.txt", false)));

            String name;
            int flag = 0;

            System.out.print("Enter the name of the student you want to delete: ");

            String searchname = sc.nextLine();

            while ((name = file1.readLine()) != null) {

                String[] line = name.split("\\|", -1);

                if (!searchname.equalsIgnoreCase(line[0])) {

                    pw.println(name);
                }
                else {

                    System.out.println("Record found");

                    flag = 1;
                }
            }

            file1.close();
            pw.close();

            if (flag == 0) {
                System.out.println("Record not found");

                new java.io.File("new.txt").delete();
                return;
            }

            // Replacing the original file with the updated file
            Files.move(Paths.get("new.txt"), Paths.get("sample.txt"),
                    StandardCopyOption.REPLACE_EXISTING);

            System.out.println("Record deleted successfully");

        }

        catch (FileNotFoundException e) {
            System.out.println("\nERROR : File not Found !!!");
        }
    }


    // ---------------------- updateRecords method ---------------------- //

    public void updateRecords() throws IOException {

        try {

            // Open the original file
            BufferedReader file1 = new BufferedReader(new FileReader("sample.txt"));

            // Create temporary file
            PrintWriter pw = new PrintWriter(new BufferedWriter(
                    new FileWriter("new.txt", false)));

            String name;
            int flag = 0;

            System.out.print("Enter the name of the student you want to update: ");

            String searchname = sc.nextLine();

            while ((name = file1.readLine()) != null) {

                String[] line = name.split("\\|", -1);

                if (!searchname.equalsIgnoreCase(line[0])) {

                    pw.println(name);
                }
                else {

                    System.out.println("Record found");

                    System.out.print("Enter updated marks: ");

                    String up_mark = sc.nextLine();

                    // Updating marks while keeping other details unchanged
                    line[5] = up_mark;

                    pw.println(String.join("|", line));

                    flag = 1;
                }
            }

            file1.close();
            pw.close();

            if (flag == 0) {
                System.out.println("Record not found");

                new java.io.File("new.txt").delete();
                return;
            }

            // Replacing the original file with the updated file
            Files.move(Paths.get("new.txt"), Paths.get("sample.txt"),
                    StandardCopyOption.REPLACE_EXISTING);

            System.out.println("Record updated successfully");

        }

        catch (FileNotFoundException e) {
            System.out.println("\nERROR : File not Found !!!");
        }
    }


    // ---------------------- clear method ---------------------- //

    public void clear(String filename) throws IOException {

        // Create a blank file
        PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(filename)));

        pw.close();

        System.out.println("\nAll Records cleared successfully !");
    }

}


// ========================= MAIN CLASS =========================//

public class File {

    public static void main(String args[]) throws IOException {

        Database f = new Database();

        // Using the Scanner object from Database class
        Scanner sc = Database.sc;

        System.out.println("");

        while (true) {

            // Menu driven program
            System.out.print("1. Add Records\n2. Display Records\n3. Clear All Records\n4. Search Records"
                    + "\n5. Delete Records\n6. Update Records \n7. Exit\n\nEnter your choice : ");

            int choice = Integer.parseInt(sc.nextLine());

            System.out.println("");

            // Switch Case
            switch (choice) {

            case 1:

                f.addRecords();

                System.out.println("\n====================================================\n");

                break;


            case 2:

                f.readRecords();

                System.out.println("\n====================================================\n");

                break;


            case 3:

                f.clear("sample.txt");

                System.out.println("\n====================================================\n");

                break;


            case 4:

                f.searchRecords();

                System.out.println("\n====================================================\n");

                break;


            case 5:

                f.deleteRecords();

                System.out.println("\n====================================================\n");

                break;


            case 6:

                f.updateRecords();

                System.out.println("\n====================================================\n");

                break;


            case 7:

                System.out.println("\n====================================================\n");

                System.out.println("Program Exited Successfully !!!");

                sc.close();

                return;


            default:

                System.out.println("\nInvalid Choice !");

                System.out.println("\n====================================================\n");

                break;
            }
        }
    }
}
