package chapter13;

public class DoubleColonDemo
{
    public static void main (String [] args)
    {
        testMethod(System.out::println);
    }

    static void testMethod(DoubleColonInterface testObjectIn)
    {
        testObjectIn.test("Hello world");
    }

}
