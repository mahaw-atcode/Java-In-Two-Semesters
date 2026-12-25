package chapter13.exercises;



public class TestComputable
 {
    public static void main (String [] args)
    {
        Computable comp =  (num1, num2) -> num1 + num2;

       // return num1 - num2;

       // return num1 * num2;
        printResult(comp);

    }
    public static void printResult(Computable compIn)
    {
        System.out.println(compIn.compute(10,5));
    }

 }