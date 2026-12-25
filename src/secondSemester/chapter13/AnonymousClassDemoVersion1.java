package secondSemester.chapter13;

import firstSemester.chapter11.Oblong;

public class AnonymousClassDemoVersion1
{
    public static void main (String [] args)
    {
    // create a test oblong
        Oblong testOblong = new Oblong(8, 8); // currently effectively final
//        testOblong = new Oblong(5,5)  // no longer final or effectively final




        /* declare an object of an anonymous class that checks that
        an object's length and height are greater than zero
        */
        chapter13.Checkable checkableObject1 = new chapter13.Checkable()
        {
            @Override
            public boolean check()
            {
                return testOblong.getLength() > 0 &&  testOblong.getHeight() > 0;
            }
        };




        /* declare an object of an anonymous class that checks that
        an object's length and height are not equal
        */
        chapter13.Checkable checkableObject2 = new chapter13.Checkable()    // anonymous object 2
        {
            @Override
            public boolean check()
            {
                return testOblong.getLength() != testOblong.getHeight();
            }
        };



        //this checks that the sides are greater than zero
        System.out.println("CheckableObject1 is " + checkValidity(checkableObject1));

        // this checks that the length and height are not equal
        System.out.println("CheckableObject2 is " + checkValidity(checkableObject2));
    }

    private static String checkValidity(chapter13.Checkable objectIn) {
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
