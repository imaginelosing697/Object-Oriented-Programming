// ====================== PROBLEM STATEMENT ====================== //
/*
Identify commonalities and differences between Publication, Book and Magazine classes.

Title, Price and Copies are common instance variables and saleCopy is a common method.

The differences are:
Book class has author and orderCopies().
Magazine class has data members as orderQty, Current Issue and method receiveNewIssue().

Write a program to find how many copies of the given books are ordered
and display total sale of publication.
*/

package assignment;
import java.util.*;

// ======================= CLASS PUBLICATION ======================= //
class publication {

    // Private data members common to Book and Magazine classes
    private String title;
    private int price;
    private int copies;
    private int total;

    // Creating Scanner object to accept user input
    Scanner sc = new Scanner(System.in);

    // Setter method to assign title of publication
    public void settitle(String title) {
        this.title = title;
    }

    // Setter method to update available copies
    public void setcopies(int copies) {
        this.copies = copies;
    }

    // Getter method to return publication title
    public String gettitle() {
        return title;
    }

    // Getter method to return total sales amount
    public int getTotal() {
        return total;
    }

    // Getter method to return available copies
    public int getCopies() {
        return copies;
    }

    // Getter method to return publication price
    public int getprice() {
        return price;
    }

    // Method to accept common details of Book and Magazine
    void read_publ() {

        // Accepting publication title
        System.out.print("enter title : ");
        title = sc.next();

        // Accepting publication price
        System.out.print("enter price:  ");
        price = sc.nextInt();

        // Accepting number of available copies
        System.out.print("enter copies: ");
        copies = sc.nextInt();
    }

    // Method to display common details of publication
    void display() {
        System.out.print(title + "\t" + price + "\t" + copies);
    }

    // Common method to sell copies of Book or Magazine
    void sale_copy(int number) {

        // Checking whether sufficient copies are available
        if (number <= copies)

        {
            // Updating available copies after sale
            copies = copies - number;

            // Calculating and updating total sales amount
            total = total + number * price;

            // Displaying purchased copies and total bill
            System.out.println("\tYOU PURCHASED  " + number + "  COPIES \n\tYOU HAVE TO PAY :  " + (price * number));
        }

        else
            // Displaying message when stock is insufficient
            System.out.println("     INSUFFICIENT STOCK!!!!!!!!!");
    }

}

// ======================== CLASS BOOK ======================== //
class book extends publication {

    // Private data member specific to Book class
    private String author;

    // Method to order additional copies of a book
    void order_copies(int number) {

        // Calculating updated number of available copies
        int x = getCopies() + number;

        // Updating copies using setter method of Publication class
        setcopies(getCopies() + number);

        // Displaying order confirmation and updated stock
        System.out.println("\n\tORDER SUCESSFUL....");
        System.out.println("\tCOPIES AVAILABLE : " + x);
    }

    // Method to accept book details along with author name
    void read_book() {

        // Calling method of Publication class to accept common details
        read_publ();

        // Accepting author name
        System.out.print("enter author book: ");
        author = sc.next();
    }

    // Method to display book details
    void display_book() {

        System.out.println("title \tprice \tcopy \tauthor");

        // Calling display method of Publication class
        display();

        // Displaying author name
        System.out.println("\t" + author);
    }
}


// ====================== CLASS MAGAZINE ====================== //
class magazine extends publication {

    // Private data members specific to Magazine class
    private int order_qty;
    private String issue_date;

    // Method to receive a new magazine issue
    void receive_issue(String new_issue_date) {

        // Accepting number of new magazine copies ordered
        System.out.println("ENTER NEW COPIES ORDERED: ");
        order_qty = sc.nextInt();

        // Updating available magazine copies using setter method
        setcopies(order_qty);

        // Updating current issue date
        issue_date = new_issue_date;

        // Displaying new magazine issue availability
        System.out.println("\tTHE MAGAZINE " + gettitle() + " \n\t WITH ISSUE DATE " + issue_date + "AVAILABLE");
    }

    // Method to accept magazine details
    void read_mag() {

        // Calling method of Publication class to accept common details
        read_publ();

        // Accepting current magazine issue date
        System.out.print("Enter THe Current Issue Date [dd/mm/yyyy]");
        issue_date = sc.next();
    }

    // Method to display magazine details
    void display_mag() {

        System.out.println("title \tprice \tcopy \tdate");

        // Calling display method of Publication class
        display();

        // Displaying current issue date
        System.out.println("\t" + issue_date);
    }
}


// ======================== CLASS Main ======================== //
public class Polymorphism {

    public static void main(String[] args) {

        // Creating Scanner object for accepting menu choices
        Scanner sc = new Scanner(System.in);

        // Creating objects of Book and Magazine classes
        book b = new book();
        magazine m = new magazine();

        // Variable to control the main menu loop
        int outer;

        // Repeating the main menu until user chooses to terminate
        do {

            // Displaying main menu options
            System.out.println("\n\n\tCHOOSE ONE OF THE FOLLOWING....\n\n\t1.BOOK \t\t\t2.MAGAZINE"
                    + "\n\n\t3.TOTAL SALE AMOUNT\t4.REVENUE OF PUBLICATION\n\n");

            System.out.print("Choice::");
            int k = sc.nextInt();

            int a;

            // Label used to exit the Book section
            aa:

            if (k == 1) {

                // Repeating Book menu until user chooses to exit
                do {

                    int c;

                    // Displaying Book menu options
                    System.out.print("\n\t\tMENU   FOR   BOOK\n");
                    System.out.print("\t1.read book \t\t2.display \n\t3.sale copies \t\t4.order copies");
                    System.out.print("\n\tChoice::");

                    c = sc.nextInt();

                    // Performing operations based on user's choice
                    switch (c) {

                    case 1:
                        // Accepting book details
                        System.out.println("==============================================================================\n");
                        b.read_book();
                        System.out.println("==============================================================================\n");
                        break;

                    case 2:
                        // Displaying book details
                        System.out.println("==============================================================================\n");
                        b.display_book();
                        System.out.println("==============================================================================\n");
                        break;

                    case 3:
                        // Selling book copies to customers
                        System.out.println("==============================================================================\n");
                        System.out.print("HOW MANY COPIES YOU(for customer) WANT : ");
                        int n1 = sc.nextInt();
                        b.sale_copy(n1);
                        System.out.println("==============================================================================\n");
                        break;

                    case 4:
                        // Ordering additional book copies for the shop
                        System.out.println("==============================================================================\n");
                        System.out.print("ENTER COPIES WANT TO ORDER(for shop): ");
                        int n2 = sc.nextInt();
                        b.order_copies(n2);
                        System.out.println("==============================================================================\n");
                        break;

                    default:
                        // Handling invalid Book menu choices
                        System.out.println("invalid");

                    }

                    // Asking whether user wants to continue with Book section
                    System.out.println("Do you want to continue with book section[1/0]\n\t1.YES \t\t0.NO");
                    System.out.print("\tChoice::");

                    a = sc.nextInt();

                    // Exiting Book section and returning to main menu
                    if (a == 0)
                        break aa;

                } while (a == 1);

            }

            // Checking whether user selected Magazine section
            else if (k == 2) {

                // Label used to exit the Magazine section
                mm:

                // Repeating Magazine menu until user chooses to exit
                do {

                    // Displaying Magazine menu options
                    System.out.println("\n\t\tMENU   FOR   MAGAZINE...\n\n\t1.READ  \t\t2.DISPLAY \n\t3.SALE MAGAZINE COPIES \t4.RECEIVE NEW ISSUE\n");

                    int d;

                    System.out.print("\n\tChoice::");
                    d = sc.nextInt();

                    // Performing Magazine operations based on user's choice
                    switch (d) {

                    case 1:
                        // Accepting magazine details
                        System.out.println("==============================================================================\n");
                        m.read_mag();
                        System.out.println("==============================================================================\n");
                        break;

                    case 2:
                        // Displaying magazine details
                        System.out.println("==============================================================================\n");
                        m.display_mag();
                        System.out.println("==============================================================================\n");
                        break;

                    case 3:
                        // Selling magazine copies to customers
                        System.out.println("==============================================================================\n");
                        System.out.println("HOW MANY COPIES YOU WANT(customer)??  ");
                        int n3 = sc.nextInt();
                        m.sale_copy(n3);
                        System.out.println("==============================================================================\n");
                        break;

                    case 4:
                        // Receiving a new magazine issue
                        System.out.println("==============================================================================\n");
                        System.out.println("ENTER THE NEW ISSUE DATE [dd/mm/yyyy]: ");
                        String date = sc.next();
                        m.receive_issue(date);
                        System.out.println("==============================================================================\n");
                        break;
                    }

                    // Asking whether user wants to continue with Magazine section
                    System.out.println("DO YOU WANT TO CONTINUE WITH MAGAZINE SECTION [1/0]\n\t1.YES\t0.NO");
                    System.out.print("\tChoice::");

                    a = sc.nextInt();

                    // Exiting Magazine section and returning to main menu
                    if (a == 0)
                        break mm;

                } while (a == 1);
            }

            // Displaying total sales amount from Book and Magazine
            else if (k == 3) {
                System.out.println("\n\tTOTAL SALE AMOUNT IS(to be paid by customer)  = " + (b.getTotal() + m.getTotal()) + "  ");
            }

            // Calculating total value of available publication stock
            else if (k == 4) {
                System.out.println("\n\tTOTAL REVENUE OF PUBLICATION IS  :  " + (b.getCopies() * b.getprice() + m.getCopies() * m.getprice()));
            }

            else
                // Handling invalid main menu choices
                System.out.println("invalid key....");

            // Asking user whether to continue or terminate the program
            System.out.println("DO YOU WANT TO CONTINUE WITH PUBLICATION???\n\t1.CONTINUE \t0.TERMINATE");

            outer = sc.nextInt();

        } while (outer != 0);

        // Closing Scanner object before program termination
        sc.close();
    }
}

/* */
