package secondSemester.chapter14;// WARNING !!! This class contains MOSTLY AI guided  CODE😀😀


import firstSemester.chapter8.Booking;

import java.util.Optional;

public class TimeTable {
    private  Booking[][] times;

    public TimeTable(int dayNumber, int period)
    {
        times = new Booking[dayNumber][period];
    }

    public void makeBooking(int dayNumber, int period, Booking newReservation) {

        // 1. Check boundaries using the array's actual size
        boolean validDay = (dayNumber >= 0 && dayNumber < times.length);
        boolean validPeriod = (period >= 0 && period < times[0].length);

        // 2. Check boundaries FIRST. If valid, THEN check if the slot is empty (null).
        if (validDay && validPeriod && times[dayNumber][period] == null) {

            times[dayNumber][period] = newReservation;
        }
        else {
            throw new TimeTableException("Invalid day, period, or slot is already booked.");
        }
    }


    public void cancelBooking(int dayNumber, int period) {
        boolean validDay = (dayNumber >= 0 && dayNumber < times.length);
        boolean validPeriod = (period >= 0 && period < times[0].length);

        if (validDay && validPeriod && times[dayNumber][period] != null) {
            times[dayNumber][period] = null;

        }
        else {
          throw new TimeTableException ("The time table is not booked");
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

    public Optional<Booking> getBooking(int dayNumber, int period) {
        boolean validDay = (dayNumber >= 0 && dayNumber < times.length);
        boolean validPeriod = (period >= 0 && period < times[0].length);

        if (validDay && validPeriod) {
            return Optional.of( times[dayNumber][period]); // Returns the actual Booking object (or null if empty)
        } else {
            return Optional.empty(); // Invalid day/period, so there is no booking to return
        }
    }

    public int numberOfDays(){
        return times.length;
    }

    public int numberOfPeriods(){
        return times[0].length;
    }
}


