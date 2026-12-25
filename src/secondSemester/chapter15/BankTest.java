package secondSemester.chapter15;

import firstSemester.chapter7.BankAccount;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class BankTest
{
    public static void main(String[] args)
    {

        BankAccount acc1 = new BankAccount("123", "John");
        BankAccount acc2 = new BankAccount("345", "Daniel");


        Map<String,BankAccount> bank = new HashMap<>();  //part b
        bank.put(acc1.getAccountName(),acc1);  // part b
        bank.put(acc2.getAccountName(),acc2);

        //code for part c
//         Set<String> keysSet =  bank.keySet();
         bank.forEach((accountNumber,account) ->{
           if(account.getBalance() > 100){
               System.out.println("Account " + accountNumber + ": " + account); //implicit call to toString()
           }
         });
    }
}
