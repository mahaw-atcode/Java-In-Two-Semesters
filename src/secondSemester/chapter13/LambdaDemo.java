package chapter13;

import firstSemester.chapter11.Oblong;

public class LambdaDemo
{
    public static void main (String [] args){
        // Create a test oblong
        Oblong testOblong = new Oblong(8, 8);

        // this checks that the sides are greater than zero
        System.out.println("Oblong is " + checkValidity( () ->
                {
                    return testOblong.getLength() > 0 && testOblong.getHeight() > 0;
                }

        ));

        // this checks that hte length and the height are not equal
        System.out.println("oblong is "  + checkValidity( ()  ->
                {
                    return testOblong.getLength() != testOblong.getHeight();
                }
        ));

    }


    private static String checkValidity(Checkable objectIn) {
        if (objectIn.check())
        {
            return "valid ";
        }
        else
        {
            return "invalid";
        }

    }


}
