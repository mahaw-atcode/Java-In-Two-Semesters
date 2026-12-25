//package secondSemester.chapter24;
//
//public class BankAccount1 implements Cloneable
//{
//    // private attribute as before
//    private String accountNumber;
//    private String accountName;
//    private double balance;
//
//    // previous methods  go here
//
//    // now provide a clone method
//
//
//    public Object clone()
//    {
//        // call constructor  to create a new object identical to this object
//        BankAccount1 copyOfThisAccount = new BankAccount1(accountNumber, accountName);
//
//         // after this the balance of the two bank accounts might not be the same, so copy the balance as well
//        copyOfThisAccount.balance = balance;
//
//        // finally, send back this copy
//        return copyOfThisAccount;
//
//    }
//
//
//    // the copy constructor's way
//
//    // this method allows BankAccount objects to be cloned
////    public Object clone()
////    {
////        try
////        {
////            return super.clone(); // call 'clone' from object
////        }
////        catch(CloneNotSupportedException e) // will never be thrown
////        {
////            return null;
////        }
////    }
//
//    // other code here
//
//
//}
