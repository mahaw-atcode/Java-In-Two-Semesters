package secondSemester.chapter14;

import firstSemester.chapter7.EasyScanner;
import firstSemester.chapter8.Bank;

public class NullPointerDemo
{
    public static void main(String [] args)
    {
        // create Bank collection
        Bank myBank = new Bank();

        // add two BankAccount object(s
        myBank.addAccount("001","Aaron");
        myBank.addAccount("002", "Quentin");

        // request user for account number
        System.out.println("Enter account number to search for: ");
        String account = EasyScanner.nextString(); // we are using our EasyScanner class here

        // retrieve account name associated with this account number
        // this may throw a NUllPointerException!

//      System.out.println(myBank.getItem(account).getAccountName());  //


//      (using an if statement to avoid method calling on null objects)
        if (myBank.getItem(account) != null) // add a check for non-null value
        {
            System.out.println(myBank.getItem(account).getAccountName()); // safe to call method
        }
        }
}
