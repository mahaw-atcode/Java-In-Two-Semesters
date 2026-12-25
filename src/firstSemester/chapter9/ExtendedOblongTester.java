package firstSemester.chapter9;

import java.util.Scanner;

public class ExtendedOblongTester
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the symbol t o display");
        char symbol = scanner.next().charAt(0);
        ExtendedOblong extOblong = new ExtendedOblong(10.2,5.3,symbol);
        System.out.println(extOblong.draw());
        extOblong.setSymbol('+');
        System.out.println(extOblong.draw());
    }
}