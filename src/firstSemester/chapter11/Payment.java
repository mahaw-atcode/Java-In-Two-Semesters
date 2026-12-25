/** Class used to store details of a single payment in a hostel
 * @author Charatan and Kans
 * @Version 6th April 2018
 */
package firstSemester.chapter11;

import java.io.Serializable;

public class Payment implements Serializable
{
    private String month;
    private double amount;

    /**
     * Constructor initializes the payment month and the amount paid
     *
     * @param monthIn:  month of the Payment
     * @param amountIn: amount of payment
     */
    public Payment(String monthIn, double amountIn) {
        month = monthIn;
        amount = amountIn;
    }

    /**
     * Reads the month for which payment was made
     *
     * @return Returns the month for which payment was made
     */
    public String getMonth(){
        return month;
    }


    /**
     * Reads the amount paid
     * @return Returns the amount paid
     */
    public double getAmount() {
        return amount;
    }

    @Override
    public String toString() {
        return "(" + month + ", " + amount + ")";
    }

}
