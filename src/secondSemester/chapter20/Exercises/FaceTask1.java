package secondSemester.chapter20.Exercises;

import javafx.concurrent.Task;
import javafx.scene.paint.Color;
import javafx.scene.shape.Arc;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;

public class FaceTask1 extends Task<Void>
{
    private Arc arc;
    private Stage stage;
    private int sleepInterval;
    private Circle face;

    public FaceTask1(Circle faceIn,Arc arcIn, Stage stageIn, int intervalIn)
    {
        arc = arcIn;
        stage = stageIn;
        sleepInterval = intervalIn;
        face = faceIn;
    }

    @Override
    protected Void call()
    {
        while(stage.isShowing()) {

                arc.setLength(-180);  // smiling mouth
                face.setFill(Color.GREEN);

            try {
                Thread.sleep(sleepInterval);  // force the thread to sleep for 1 second
            }
            catch (InterruptedException e) {
            }

            arc.setLength(180); // frowning mouth
            face.setFill(Color.RED);


            try {
                Thread.sleep(1000);  // force the thread to sleep for 1 second
            } catch (InterruptedException e) {
            }

        }
        return null;
    }
}


