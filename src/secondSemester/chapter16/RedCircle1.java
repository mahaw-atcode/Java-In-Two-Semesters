package secondSemester.chapter16;

import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class RedCircle1 extends Application
{
    @Override
    public void start(Stage stage)
    {
        final double WIDTH = 400;
        final double HEIGHT = 400;

        // Circle starts in center of screen
        Circle circle = new Circle(WIDTH / 2, HEIGHT / 2, 20, Color.RED);

        Text heading = new Text(WIDTH / 2 - 50, 20, "Click on the red circle");
        Text message = new Text(WIDTH / 2 - 40, HEIGHT - 20, "");

        Button button = new Button("test");

        Group root = new Group(heading, circle, message,button);
        Scene scene = new Scene(root, WIDTH, HEIGHT, Color.YELLOW);



        /* When the mouse is move or dragged the centre of the circle is
        repositioned sot that it is always 50 pixels to the left and 50 pixels above the cursor
         */




        scene.setOnMouseEntered(e -> {
            message.setText("Lets Start the game!!!");
            button.setTextFill(Color.BLUE);

        });


        button.setOnMouseEntered(e -> {
            button.setText("HELLO ");
            button.setTextFill(Color.RED);

        });


        // the message is blanked when the mouse exits
        button.setOnMouseExited(e -> {
            button.setText("bye");
            button.setTextFill(Color.BLUE);

        });
        //.....................................................................................

        stage.setScene(scene);
        stage.setTitle("Red Circle");
        stage.show();
    }
    public static void main (String[] args)
    {
        launch(args);



    }

}
