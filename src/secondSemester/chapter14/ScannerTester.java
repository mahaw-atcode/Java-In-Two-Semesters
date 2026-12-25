package secondSemester.chapter14;

import java.util.Scanner;

public class ScannerTester
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);

        try{
            int test = scanner.nextInt();
            double test1 = scanner.nextDouble();
        }
        catch(Exception e)
        {
            System.out.println(e);
        }









    }
}