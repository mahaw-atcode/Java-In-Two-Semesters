package chapter13;

import firstSemester.chapter7.BankAccount;

public class CheckableBankAccount extends BankAccount implements Checkable
{
    // Override the constructor
    public CheckableBankAccount(String numberIn, String nameIn)
    {
        super(numberIn, nameIn);
    }

    @Override
    public boolean check()
    {
        // Check that the account number is exactly 8 characters long
        if(getAccountNumber().length() != 8)
        {
            return false;
        }
        // check that the account number contains only digits
        for(int i = 0; i <= 7; i++)
        {
            if(!Character.isDigit(getAccountNumber().charAt(i)))
            {
                return false;
            }
        }
        return true;
    }
}
