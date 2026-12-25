package chapter13.exercises;

public class TestComputable1
{
    public static void main (String [] args)
    {
        Computable1 <Double>comp1 =  (num1, num2) -> num1 + num2;

        // return num1 - num2;
        // return num1 * num2;
        printResult(comp1);

    }
    public static void printResult(Computable1 <Double> compIn)
    {
        System.out.println(compIn.compute(2.0,3.0));
    }

}