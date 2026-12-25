package secondSemester.chapter18;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class KeyboardInput
{
    public static void main(String [] args)
    {
        InputStreamReader input = new InputStreamReader(System.in);  // to handle low-level details
        BufferedReader reader = new   BufferedReader(input);        // to handle high-level details


                                 //               #wrapping.....       Buffered reader(InputStreamReader)

        try
        {
            System.out.println("Enter a String: ");



            String test = reader.readLine();// gets a String of characters from the keyboard


            System.out.println("You entered : " + test);
        }
        catch(IOException e)
        {
            e.printStackTrace();
        }
    }
}
