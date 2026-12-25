package secondSemester.chapter14;

import firstSemester.chapter7.EasyScanner;

public class HostelExceptionDemo
{
    public static void main(String[] args)
    {
        try {
            System.out.println("Enter size of list: ");
            int size = EasyScanner.nextInt();
            PaymentList p = new PaymentList(size); // can now throw HostelException
        }
        catch(HostelException e) // catch exception from PaymentList constructor
        {
            System.out.println(e); // display exception object
        }
        catch(Exception e) // note general catch clause added
        {
            System.out.println("Some unforeseen error");
            e.printStackTrace();
        }
        System.out.println("end of demo");
    }
}