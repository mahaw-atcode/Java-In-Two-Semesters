package secondSemester.chapter19;

import java.util.Scanner;  // java's Scanner class

// this program will not compile
public class ScannerApp1
{
    public static void main (String[] args)
    {
        Scanner keyboard = new Scanner(System.in);  // java's Scanner class
        System.out.println("Enter price: ");
        double price = keyboard.nextDouble();

        // this next line will cause a compiler error
       // Scanner product = new Scanner(price);  // our own Scanner class
        // more code here
    }
}
