package firstSemester.chapter11;

import firstSemester.chapter7.EasyScanner;

public class PaymentListTester
{
    public static void main (String [] args) {
        char choice;
        int size;
        PaymentList list; // declare PaymentList object to test

        // get the size of list
        System.out.print("Size of list? ");
        size = EasyScanner.nextInt();
        list = new PaymentList(size); // create object to test
        // menu
        do {
            // display option
            System.out.println();
            System.out.println("[1] ADD");
            System.out.println("[2] DISPLAY");
            System.out.println("[3] IS FULL");
            System.out.println("[4] GET PAYMENT");
            System.out.println("[5] GET TOTAL PAID");
            System.out.println("[6] CALCULATE TOTAL PAID");
            System.out.println("[7] QUIT");
            System.out.println();
            System.out.println("Enter a choice [1 - 7]: ");
            // get choice
            choice = EasyScanner.nextChar();
            System.out.println();
            // process choice
            switch (choice) {
                case '1':
                    option1(list);
                    break;
                case '2':
                    option2(list);
                    break;
                case '3':
                    option3(list);
                    break;
                case '4':
                    option4(list);
                    break;
                case '5':
                    option5(list);
                    break;
                case '6':
                    option6(list);
                    break;
                case '7':
                    System.out.println("TESTING COMPLETE"); break;
                default:
                    System.out.println("1-7 only");
            }
        } while (choice != '7');
    }

    // ADD
    static void option1 (PaymentList listIn) {
        // prompt for payment deatails
        System.out.print("Enter Month: ");
        String month = EasyScanner.nextString();
        System.out.print("Enter Amount: ");
        double amount = EasyScanner.nextDouble();
        // Create new Payment object from input
        Payment p = new Payment(month, amount);
        // attempt to add payment to list
        boolean ok = listIn.addPayment(p);  // value of sent back if unable  to add
        if (!ok) // Check if item was not added
        {
            System.out.println("ERROR: list full");
        }
    }

    // DISPLAY
    static void option2(PaymentList listIn) {
        System.out.println("ITEMS ENTERED");
        System.out.println(listIn); // calls toString method of PaymentList
    }

    //IS FULL
    static void option3(PaymentList listIn) {
        if (listIn.isFull()) {
            System.out.println("list is full");
        } else {
            System.out.println("list is NOT full");
        }
    }

    // GET PAYMENT
    static void option4(PaymentList listIn) {
        // prompt for and receive payment number
        System.out.println("Enter payment number to retrieve: ");
        int num = EasyScanner.nextInt();
        // retrieve Payment object form list
        Payment p = listIn.getPayment(num); // returns null if invalid position
        if (p != null) // Check if Payment retrieved
        {
            System.out.println(p); // Calls toString method of payment
        } else {
            System.out.println("INVALID PAYMENT NUMBER"); // invalid position error
        }
    }
     // GET TOTAL
    static void option5(PaymentList listIn) {
        System.out.println("TOTAL NUMBER OF PAYMENTS ENTERED: ");
        System.out.println(listIn.getTotal());
    }
    // GET TOTAL PAID
    static void option6(PaymentList listIn)
    {
        System.out.print("TOTAL OF PAYMENT MADE SO FAR: ");
        System.out.println(listIn.calculateTotalPaid());



    }

}

