package firstSemester.chapter7;

import java.util.Scanner;

public class StringComparison
{
    public static void main(String[] args)
    {
        Scanner keyboard = new Scanner(System.in);
        String string1, string2;
        boolean comparison;

        // get two strings from the user
        System.out.print("Enter a String: ");
        string1 = keyboard.next();
        System.out.print("Enter another String: ");
        string2 = keyboard.next();

        // compare the strings
        comparison = string1.trim().equalsIgnoreCase(string2.trim());
        if(comparison) // compareTo returned a negative number
        {
            System.out.println(string1 + " is the same with  " + string2 );
        }

        else // compareTo returned zero
        {
            System.out.println("The strings are  not identical");
        }
    }
}