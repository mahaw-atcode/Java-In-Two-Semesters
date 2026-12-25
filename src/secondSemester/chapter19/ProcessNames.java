package secondSemester.chapter19;

public class ProcessNames
{
    public static void main(String[] args)
    {
        if (args.length != 0)// check some arguments have been sent
        {
                // loop through all elements in the 'args' array
            for (int i=0; i<args.length; i++)
            {
                // access individual strings in array
                System.out.println("hello " + args[i]);
            }
        }
    }
}
