package secondSemester.chapter24;

public class CopyConstructorDemo
{
    public static void main(String[] args)
    {
        BankAccount b1 = new BankAccount("001", "Justine Thyme"); // balance zero
        b1.deposit(100  ); // balance 100
        System.out.println("first Object "+b1);

        BankAccount b2 = new BankAccount(b1);  // creat a copy via copy constructor
        System.out.println("Second object " + b2); // display copy
        b1.withdraw(50);  // modify original object
        System.out.println("first object " + b1 );
        System.out.println("Second object " + b2); // second object untouched
    }
}
