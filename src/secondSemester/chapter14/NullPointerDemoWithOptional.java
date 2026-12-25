package secondSemester.chapter14;

import firstSemester.chapter7.EasyScanner;

public class NullPointerDemoWithOptional
{
    public static void main (String[] args)
    {
        // create Bank collection
        Bank myBank = new Bank(); // version with new getItem method

        // add two BankAccount objects
        myBank.addAccount("001", "Aaron");
        myBank.addAccount("002", "Quentin");

        // request user for account number
        System.out.print("Enter account number to search for: ");
        String account = EasyScanner.nextString(); // we are using our EasyScanner class here

        // retrieve account name associated with this account number using lambda , and display result
        myBank.getItem(account).ifPresent(value -> System.out.println(value.getAccountName()));
    }
}
