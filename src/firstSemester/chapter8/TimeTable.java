// WARNING !!! This class contains MOSTLY AI guided  CODE😀😀

package firstSemester.chapter8;
public class TimeTable {
    private  Booking[][] times;

    public TimeTable(int dayNumber, int period)
    {
        times = new Booking[dayNumber][period];
    }

    public boolean makeBooking(int dayNumber, int period, Booking newReservation) {

        // 1. Check boundaries using the array's actual size
        boolean validDay = (dayNumber >= 0 && dayNumber < times.length);
        boolean validPeriod = (period >= 0 && period < times[0].length);

        // 2. Check boundaries FIRST. If valid, THEN check if the slot is empty (null).
        if (validDay && validPeriod && times[dayNumber][period] == null) {

            times[dayNumber][period] = newReservation;
            return true;

        } else {
            System.out.println("Invalid day, period, or slot is already booked.");
            return false;
        }
    }


    public boolean cancelBooking(int dayNumber, int period) {
        boolean validDay = (dayNumber >= 0 && dayNumber < times.length);
        boolean validPeriod = (period >= 0 && period < times[0].length);

        if (validDay && validPeriod && times[dayNumber][period] != null) {
            times[dayNumber][period] = null;
            return true;
        } else {
            System.out.println("The time table is not booked");
            return false;
        }
    }

    public boolean isFree(int dayNumber, int period) {
        boolean validDay = (dayNumber >= 0 && dayNumber < times.length);
        boolean validPeriod = (period >= 0 && period < times[0].length);

        if(validDay && validPeriod){
        return times[dayNumber][period] == null; }
        else{
            return false;
        }
    }

    public Booking getBooking(int dayNumber, int period) {
        boolean validDay = (dayNumber >= 0 && dayNumber < times.length);
        boolean validPeriod = (period >= 0 && period < times[0].length);

        if (validDay && validPeriod) {
            return times[dayNumber][period]; // Returns the actual Booking object (or null if empty)
        } else {
            return null; // Invalid day/period, so there is no booking to return
        }
    }

    public int numberOfDays(){
        return times.length;
    }

    public int numberOfPeriods(){
        return times[0].length;
    }
}


