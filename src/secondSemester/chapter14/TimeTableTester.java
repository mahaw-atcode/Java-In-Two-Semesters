package secondSemester.chapter14;

import firstSemester.chapter8.Booking;

public class TimeTableTester
{
    public static void main(String[] args)
    {
       try{
           TimeTable newTable = new TimeTable(7,7);
           Booking book = new Booking("3", "John");
           newTable.makeBooking(2,7,book);
           newTable.cancelBooking(3,4);

           newTable.getBooking(2, 6).ifPresentOrElse(
                   booking -> System.out.println("Found booking for: " + booking),
                   () -> System.out.println("Slot is empty.")
           );
       }
       catch(TimeTableException e)
       {
           System.out.println( e + "invalid input ");
       }
    }
}
