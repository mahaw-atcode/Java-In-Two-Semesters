package secondSemester.chapter20;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

public class DisplayNumbers extends Application
{
    private Boolean go;

    @Override
    public void start(Stage stage)
    {
        Button startButton = new Button("Start");
        Button stopButton = new Button("Stop");

        startButton.setOnAction(e ->
        {
            go = true;

            // create a separate thread
            Thread thread1 = new Thread(() ->{
                int count = 0;
                while(go)
                {
                    System.out.print(count);

                    try{
                        Thread.sleep(500);
                    }
                    catch(InterruptedException ex)
                    {
                    }

                    count++;
                    if(count > 9)
                    {
                        // reset the counter and start a new line
                        count = 0;
                        System.out.println();
                    }
                }
            });

            Thread thread2 = new Thread(() ->{
                int count =0;
                while(go)
                {
                    // print characters from A-j
                    System.out.print((char) (65+ count));

//                    try{
//                        Thread.sleep(10000);
//                    }
//                    catch(InterruptedException ex)
//                    {
//                    }
                    count++;
                    if(count >9)
                    {
                        count = 0;
                        System.out.println();
                    }
                }
            });


            thread1.start();
            thread2.start();

        });




//// the longer version of the above statement
//        Thread thread1 = new Thread(new Runnable() {
//            @Override
//            public void run() {
//                int count = 0;
//
//
//                while (go) {
//                    System.out.println(count);
//                    count++;
//                    if (count > 9) {
//                        count = 0;
//                        System.out.println();
//                    }
//                }
//
//            }
//        });


        stopButton.setOnAction(e -> go = false);

        HBox root = new HBox(10);
        root.setAlignment(Pos.CENTER);
        root.getChildren().addAll(startButton, stopButton);

        Scene scene = new Scene(root, 250, 100);
        stage.setScene(scene);
        stage.setTitle("Numbers");
        stage.show();
    }

    public static void main(String[] args)
    {
        launch (args);
    }
}
