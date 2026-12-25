package secondSemester.chapter18;

import java.io.*;

public class MyFileReaderTestClass
{
    public static void main(String[] args)
    {
        try(
        FileReader myReader  = new FileReader("C:\\Users\\fikadu\\Desktop\\place holder\\numbers_1_to_10.txt");
        BufferedReader reader = new  BufferedReader(myReader);
        FileWriter fw = new FileWriter("nums.txt");
        PrintWriter pWriter = new PrintWriter(fw);
        )
        {
            String me = reader.readLine();
//            pWriter.println(me);

            while(me != null)
            {
                 System.out.println(me);
                 pWriter.println(me);
                me = reader.readLine();
            }
        }




        catch(IOException e)
        {
            System.out.println("Error reading/writing  this numbers");
        }


    }
}
