package secondSemester.chapter24;

public class BankAccount
{
    private  String accountName;
    private  double balance;
    private String accountNumber;
    // original attributes here

    // the original constructor
    public BankAccount(String numberIn, String nameIn)
    {
        accountNumber = numberIn;
        accountName= nameIn;
        balance = 0;
    }

    // the copy constructor

    public BankAccount(BankAccount accIn)
    {
        accountNumber = accIn.accountNumber;
        accountName=  accIn.accountName;
        balance = accIn.balance;
    }

    public void deposit(int i)
    {
        balance += i;
    }

    public void withdraw(int i)
    {
        if(balance > i && i >0)
        {
            balance -= i;
        }
        else
        {
            System.out.println("error while withdrawing money");
        }
    }

    @Override
    public String toString()
    {

        return accountName + " " + accountNumber;

    }
}
