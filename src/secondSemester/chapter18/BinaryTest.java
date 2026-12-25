package secondSemester.chapter18;

import java.io.*;

public class BinaryTest
{
    public static void main(String[] args)
        {
            try(

                FileOutputStream fos = new FileOutputStream("Cars.txt");
                DataOutputStream dWriter = new DataOutputStream(fos);
                FileInputStream carFile = new FileInputStream("Cars.txt");
                DataInputStream carStream = new DataInputStream(carFile);
            )
            {
                dWriter.writeUTF("12");

                System.out.println(carStream.readUTF());

            }

            catch(IOException e)
            {
                System.out.println("Error reading/writing  this numbers");
            }


        }
    }


