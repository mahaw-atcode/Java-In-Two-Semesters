package chapter13.exercises;

import firstSemester.chapter11.Oblong;
import firstSemester.chapter7.BankAccount;

public class TestResetable
{
    public static void main(String[] args)
    {
        //Create an oblong Object and BankAccount Object
        Oblong oblong1 = new Oblong(8,10);
        BankAccount account1 = new BankAccount("12345678","John");

        account1.deposit(1000);
        // Call the resetObject method with a lambda expression that sets
        // the length and height of the Oblong to 1;
        resetObject(() ->
         {
            oblong1.setHeight(1);
            oblong1.setLength(1);
         }
        );
        /*
        call the resetObject method with a lambda that sets the balance of the BankAccount
         object to zero.You can't do this directly because there is no setBalance method ,
          but you can withdraw the total amount that is in the account
         */
        resetObject( () ->
                account1.withdraw(account1.getBalance())
        );

        System.out.println("Oblong length: " + oblong1.getLength());
        System.out.println("Oblong height: " + oblong1.getHeight());
        System.out.println("Account balance: " + account1.getBalance());

    }
    // write a resetObject method as follows:
    static void resetObject(Resetable objectIn)
    {
        objectIn.reset();
    }

}
