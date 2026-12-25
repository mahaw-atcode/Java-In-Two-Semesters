package secondSemester.chapter15;

import firstSemester.chapter7.BankAccount;

import java.util.*;

public class AccountTest
{
    public static void main (String [] args)
    {
        BankAccount[] accountList = new BankAccount[5];

        BankAccount acc1 = new BankAccount("1","John");
        BankAccount acc2 = new BankAccount("2","Abebe");
        BankAccount acc3 = new BankAccount("3","James");
        BankAccount acc4 = new BankAccount("4","Sani");
        BankAccount acc5 = new BankAccount("5","Dag");


        accountList[0] =acc1;
        accountList[1] =acc2;
        accountList[2] =acc3;
        accountList[3] =acc4;
        accountList[4] =acc5;


//        for(BankAccount item: accountList){
//        System.out.println(item.getAccountName());}

        System.out.println( Arrays.toString(accountList)); // part a

        List<BankAccount> accList = Arrays.asList(accountList);
        System.out.println(accList); //part b and implicit call to toString() and use of asList()


        Arrays.sort(accountList);
        // You can also sort the raw array using Arrays.sort()
        Arrays.sort(accountList);

        Collections.sort(accList);

        accList.sort(null);
        accList.sort(Comparator.comparing(BankAccount::getAccountNumber));



    }
}
