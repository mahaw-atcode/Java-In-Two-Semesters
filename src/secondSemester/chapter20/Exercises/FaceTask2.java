package secondSemester.chapter20;

import javafx.concurrent.Task;
import javafx.scene.shape.Arc;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;

public class FaceTask2 extends Task<Void>
{
    private Stage stage;
    private Arc leftEye;

    public FaceTask2(Arc leftIn, Stage stageIn)
    {

        stage = stageIn;
        leftEye = leftIn;
    }

    @Override
    protected Void call()
    {
        while(stage.isShowing()) {

            leftEye.setVisible(false);
            try {
                Thread.sleep(1000);  // force the thread to sleep for 1 second
            }
            catch (InterruptedException e) {
            }

//            arc.setLength(180); // frowning mouth
            leftEye.setVisible(true);
            leftEye.setRadiusY(0);

            try {
                Thread.sleep(2000);  // force the thread to sleep for 1 second
            }
            catch (InterruptedException e) {
            }
        }
        return null;
    }
}


