package secondSemester.chapter24;

import firstSemester.chapter7.BankAccount;

public class Customer
{
    // two private attributes to hold bank account details
    private BankAccount account1;
    private BankAccount account2;

    // more code here


    // two access methods
    public BankAccount getFirstAccount()
    {
        return account1;
    }

    public BankAccount getSecondAccount()
    {
        return account2;
    }
}
