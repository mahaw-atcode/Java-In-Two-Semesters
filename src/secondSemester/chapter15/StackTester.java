package secondSemester.chapter15;



public class StackTester
{
    public static void main(String [] args)
    {
        NameStack stack = new NameStack();


        //stack.pop(); // this will cause compilation error or throws exception (RTE)

        System.out.println(stack);

        System.out.println();

        stack.push("John");
        stack.push("Abebe");
        stack.push("Steve");
        stack.push("Dagm");
        stack.push("Aleph");

        System.out.println(stack.isEmpty());
        System.out.println(stack.size());


       // stack.pop(); // this shall run fine
        System.out.println(stack);  // implicit call toStirng();
    }
}
