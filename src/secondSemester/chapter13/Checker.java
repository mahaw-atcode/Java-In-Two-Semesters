package chapter13;

public class Checker
{
    public static void main (String [] args)
    {
        // Create two oblongs
        CheckableOblong oblong1 = new CheckableOblong(10, 8); // valid
        CheckableOblong oblong2 = new CheckableOblong(0, 8); // invalid : first argument is zero

        // Create three bank accounts
        CheckableBankAccount account1 = new CheckableBankAccount("12345678", "Smith"); // valid
        CheckableBankAccount account2 = new CheckableBankAccount("S12345678", "Patel"); // invalid: account number
        CheckableBankAccount account3 = new CheckableBankAccount("1234567", "Adewale"); // invalid : account number must be 8 characters long                                                                                          // must contain digits only


        // send objects to the checkValidity method
        System.out.println("oblong1 is " + checkValidity(oblong1));
        System.out.println("oblong2 is " + checkValidity(oblong2));

        System.out.println("account1 is " + checkValidity(account1) );
        System.out.println("account2 is " + checkValidity(account2) );
        System.out.println("account3 is " + checkValidity(account3) );
    }
    private static String checkValidity(Checkable objectIn) // receives any Checkable object
    {
        if(objectIn.check()) // call the check method
        {
            return "valid";
        }
        else
        {
            return "invalid";
        }
    }
}
