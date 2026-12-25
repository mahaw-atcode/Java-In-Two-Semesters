package secondSemester.chapter21.airportSys;

/**
 * Application Specific Exception
 *
 * @author Charatan and Kans
 * @version 1st August 2018
 */

public class AirportException extends RuntimeException
{
    /**
     * Default constructor
     */
    public AirportException()
    {
        super("Error: Airport System Violation");
    }
    /**
     * Constructor that accepts an error message
     */
    public AirportException(String msg)
    {
        super(msg);
    }
}
