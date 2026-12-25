package secondSemester.chapter14;

import firstSemester.chapter7.BankAccount;
import java.util.ArrayList;
import java.util.Optional;

public class Bank
{
    ArrayList<BankAccount> list = new ArrayList<>();

    // helper method to find the index of a specified account
    private int search(String accountNumberIn)
    {
        for(int i = 0; i <= list.size() - 1; i++)
        {
            BankAccount tempAccount = list.get(i); // find the account at index i
            String tempNumber = tempAccount.getAccountNumber(); // get account number
            if(tempNumber.equals(accountNumberIn)) // if this is the account we are looking for
            {
                return i; // return the index
            }
        }
        return -999;
    }

    // return the total number of items
    public int getTotal()
    {
        return list.size();
    }

    // return an account with a particular account number  ...// getAccountNumber
    // note the Optional return type
    public Optional<BankAccount>getItem(String accountNumberIn)
    {
        int index = search(accountNumberIn);
        if(index != -999) // check that account exists
        {
            return Optional.of(list.get(index));   // send valid Optional value
        }
        else
        {
            return Optional.empty(); // send empty(null) Optional value
        }
    }

    // add an item to the list
    public boolean addAccount(String accountNumberIn, String nameIn)
    {
        if(search(accountNumberIn) == -999) // check that account does not already exist
        {
           list.add(new BankAccount(accountNumberIn, nameIn)); // add new account
            return true;
        }
        return false;
    }

    // deposit money in a specified account
//    public boolean depositMoney(String accountNumberIn, double amountIn)
//    {
//        BankAccount acc = getItem(accountNumberIn);
//        if(acc != null)
//        {
//            acc.deposit(amountIn);
//            return true; // indicate success
//        }
//        else
//        {
//            return false; // indicate failure
//        }
//    }



//    // withdraw money from a specified account
//    public int withdrawMoney(String accountNumberIn, double amountIn)
//    {
//        BankAccount acc = getItem(accountNumberIn);
//        int value = 0;
//        if(acc != null && acc.getBalance() >= amountIn)
//        {
//            acc.withdraw(amountIn);
//            value= 1; // indicate success
//        }
//        else
//        {
//            if(acc == null){
//                value = -1; // indicate failure due to account doesn't exist
//            }
//
//            else if(amountIn > acc.getBalance() ){
//                value = -2; // due to insufficient funds ;
//            }
//        }
//        return value;
//    }





    // remove an account
    public boolean removeAccount(String accountNumberIn)
    {
        int index = search(accountNumberIn); // find index of account
        if(index != -999) // if account exists account
        {
            list.remove(index);
            return true; // remove was successful
        }
        else
        {
            return false; // remove was unsuccessful
        }
    }
    @Override
    public String toString(){
        return list.toString();
    }
}


