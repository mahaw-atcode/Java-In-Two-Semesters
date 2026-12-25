package chapter13;

public class MethodReference
{
    public static void main (String [] args)
    {
        testMethod(str -> System.out.println(str) );
    }

    static void testMethod(DoubleColonInterface testObjectIn)
    {
        testObjectIn.test("Hello world");
    }
}
