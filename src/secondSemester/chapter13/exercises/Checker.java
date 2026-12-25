package chapter13.exercises;

import chapter13.Checkable;

public class Checker
{
    public static void main (String [] args)
    {
        // Create two Customer accounts
        CheckableCustomer account1 = new CheckableCustomer("J101", "John", 100); // valid
        CheckableCustomer account2= new CheckableCustomer("D02", "Daniel", 200); // invalid : first argument is zero


        // send objects to the checkValidity method
        System.out.println("account1 is " + checkValidity(account1));
        System.out.println("account2 is " + checkValidity(account2));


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
