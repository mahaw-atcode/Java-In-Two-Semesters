package chapter13;

import firstSemester.chapter11.Oblong;

public class CheckableOblong extends Oblong implements Checkable {
    // Override the constructor
    public CheckableOblong(double lengthIn, double heightIn)
    {
        super(lengthIn, heightIn);
    }
    @Override
    public boolean check() // the check method of the Checkable must be Overridden
    {
        // the length and height must both be greater than zero
        return getLength() > 0 && getHeight() > 0;
    }
}
