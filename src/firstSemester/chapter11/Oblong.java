package firstSemester.chapter11;

/** A class that stores details  of oblong shapes
 * @author Charatan and Kane
 * @version 8th October 2026
 */
public class Oblong
{
    // the attributes
    private double length;
    private double height;

    // the methods

    /** The constructor assigns the parameters to the length and height attributes
     * @return Oblong
     * @param lengthIn
     * @param heightIn
     */
    public Oblong(double lengthIn, double heightIn)
    {
        length = lengthIn;
        height = heightIn;
    }

    /** This method alllows us to read the length of the oblong object
     * @return Returns the length of the Oblong
     */
    public double getLength()
    {
        return length;
    }

    /** this method allows us to read the height attribute
     * @return double
     */
    public double getHeight()
    {
        return height;
    }

    /** this method allows us to write to the length attribute
     * @param lengthIn
     */
    public void setLength(double lengthIn)
    {
        length = lengthIn;
    }

    /** this method allows us to write to the height attribute
     * @param heightIn
     */
    public void setHeight(double heightIn)
    {
        height = heightIn;
    }

    /** this method returns the area of the Oblong
     * @return double
     */
    public double calculateArea()
    {
        return length * height;
    }

    /**  this method returns the perimeter of the Oblong
     *
     * @return double
     */
    public double calculatePerimeter()
    {
        return 2 * (length + height);
    }
}