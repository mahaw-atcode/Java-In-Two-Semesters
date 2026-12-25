package secondSemester.chapter20.Exercises;

import javafx.concurrent.Service;
import javafx.concurrent.Task;
import javafx.scene.control.TextField;

public class NumberService1 extends Service<Void>
{
    private TextField display;
    private boolean go;
    int sleepInterval;

    public NumberService1(TextField displayIn, int intervalIn)
    {
        display = displayIn ;
        sleepInterval = intervalIn;
    }

    @Override
    protected Task<Void> createTask()
    {
        return new Task<Void>()
        {
            @Override
            protected Void call() throws Exception
            {
                go =true;
                int count =0;

                while(go)
                {
                    display.setText("" + count);

                    try
                    {
                        Thread.sleep(sleepInterval);  //force the thread to sleep
                    }
                    catch(InterruptedException e)
                    {

                    }
                    count++;
                    if(count >9) // reset the counter
                    {
                        count = 0;
                        display.setText("");
                    }
                }
                return null ;
            };
        };
    }
    public void finish()
    {
        display.setText("");
        go = false;
    }
}
