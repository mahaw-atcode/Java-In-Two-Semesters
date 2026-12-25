package secondSemester.chapter20.Exercises;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class DisplayNumbersInTextAreaUsingService1 extends Application
{
    @Override
    public void start(final Stage stage)
    {
        TextField field1 = new TextField();
        Button startButton1 = new Button("Start");
        Button stopButton1 = new Button("Stop");

        Button startButton2 = new Button("Start");
        Button stopButton2 = new Button("Stop");
        TextField field2 = new TextField();

        field1.setMaxSize(30, 10);
        field2.setMaxSize(30, 10);

        field1.setEditable(false);
        field2.setEditable(false);

        HBox h_box1 = new HBox(10,startButton1,stopButton1,field1);
        HBox h_box2 = new HBox(10,startButton2,stopButton2,field2);

        NumberService1 service = new NumberService1(field1,1000);

        startButton1.setOnAction(e ->
        {
            Thread thread1 = new Thread(service.createTask());
            thread1.start();
        });

        stopButton1.setOnAction(e -> service.finish());

        startButton2.setOnAction(e ->
        {
            Thread thread2 = new Thread( new NumberService1(field2,500).createTask());
            thread2.start();
        });

        stopButton2.setOnAction(e -> service.finish());




        VBox root = new VBox(10);
        root.setAlignment(Pos.CENTER);
        root.getChildren().addAll(h_box1, h_box2);

        Scene scene = new Scene(root, 300 ,150);
        stage.setScene(scene);
        stage.show();
    }
    public static void main(String[] args)
    {
        launch(args);
    }
}