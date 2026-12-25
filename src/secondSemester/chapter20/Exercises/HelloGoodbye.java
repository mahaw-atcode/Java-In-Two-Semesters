package secondSemester.chapter20.Exercises;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.concurrent.Task;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.layout.Background;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class HelloGoodbye extends Application
{
    private Text text = new Text(60, 240, "hello");

    public void start(Stage stage)
    {
        text.setFont(Font.font("Verdana", 25));
        text.setFill(Color.BLUE);

        VBox root = new VBox();
        root.setBackground(Background.EMPTY);
        root.setAlignment(Pos.CENTER);
        root.getChildren().add(text);

        Scene scene = new Scene(root, 200, 200);
        stage.setScene(scene);
        stage.setTitle("Hello-Goodbye");
        stage.show();

        begin (stage);
    }
    private void begin(Stage stageIn)
    {
        Thread thread1 = new Thread(new Task<Void>()
        {
            protected Void call()
            {
                while (true)
                {
                    try{
                        Thread.sleep(1000);
                        Platform.runLater(() -> text.setText("Goodbye"));

                        Thread.sleep(1000);
                        Platform.runLater(() -> text.setText("Hello"));
                    }
                    catch (InterruptedException e) {

                    }
                }

            }

        });
        thread1.start();
    }

    public static void main(String[] args)
    {
        launch(args);
    }

}
