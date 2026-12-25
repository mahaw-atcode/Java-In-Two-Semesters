package secondSemester.chapter19;

import java.util.Scanner;

// note we do not import Scanner form util
public class ScannerApp2
{
    public static void main(String[] args)
    {
        // use full path name to scanner file in util
        java.util.Scanner keyboard = new java.util.Scanner(System.in);
        System.out.println("Enter price: ");
        double price = keyboard.nextDouble();

        // the next line will not now cause a compiler error
       // Scanner product = new Scanner(price); // our own scanner class
        // more code here

    }

}
