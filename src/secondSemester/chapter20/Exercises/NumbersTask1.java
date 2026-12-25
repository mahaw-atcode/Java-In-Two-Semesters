package secondSemester.chapter20.Exercises;

import javafx.concurrent.Task;
import javafx.scene.control.TextArea;

public class NumbersTask1 extends Task<Void>
{
    private boolean go;
    private TextArea display;
    int sleepInterval;

    public NumbersTask1(TextArea displayIn, int intervalIn)
    {
        display = displayIn;
        sleepInterval= intervalIn;
    }

    @Override
    protected Void call()
    {
        go = true;
        int count = 0;

        while(go)
        {
            display.appendText("" + count);
            try
            {
                Thread.sleep(sleepInterval);
            }
            catch(InterruptedException e)
            {
            }
            count++;

            if(count > 9 ) // reset the counter if it has gone over 9
            {
                count = 0;
                display.setText("");  // start a new line
            }
        }
        return null;
    }
    public void finish()
    {
        go = false;
    }
}