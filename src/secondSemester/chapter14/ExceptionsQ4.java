package secondSemester.chapter14;

import firstSemester.chapter7.EasyScanner;

public class ExceptionsQ4
{
    public static void main(String [] args)
    {
        try{
            int[] someArray = {12,9,3,11};
            int position = getPosition();
            display(someArray, position);
        }
        catch(ArrayIndexOutOfBoundsException e)
        {
            System.out.println(e.getMessage());
        }
        catch(NumberFormatException e)
        {
            System.out.println(e.getMessage());
        }
        catch(InvalidPositionException e)
        {
            System.out.println(e);
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
        finally
        {
            System.out.println("End of program");
        }

    }

    /**
     * method to acccept the position of an array from the user
     * @return
     * @throws NumberFormatException
     */
    static int getPosition() throws NumberFormatException
    {
        System.out.println("Enter array position to display");
        String positionEntered = EasyScanner.nextString(); // requires EasyScanner class
        return Integer.parseInt(positionEntered);
    }

    /**
     * method to display an array
     * @param arrayIn
     * @param posIn
     * @throws ArrayIndexOutOfBoundsException
     */
    static void display(int[] arrayIn, int posIn) throws ArrayIndexOutOfBoundsException
    {
        if(posIn < 0) {
            throw new InvalidPositionException("Enter a valid position");
        }

        System.out.println("Item at this position is: " + arrayIn[posIn]);

    }
}