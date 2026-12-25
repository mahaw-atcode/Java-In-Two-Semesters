package firstSemester.chapter10;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class ColourChanger extends Application {
    public void start(Stage stage) {
        Button setBgBlue = new Button();
        setBgBlue.setText("Set background to blue");
        Button setBgRed = new Button();
        setBgRed.setText("Set background to red");

        HBox buttonBox = new HBox(10);
        buttonBox.getChildren().addAll(setBgBlue, setBgRed);



        VBox root = new VBox(buttonBox);


        setBgBlue.setOnAction(e -> root.setBackground
                (new Background(new BackgroundFill(Color.BLUE, new CornerRadii(0), new Insets(0)))));

        setBgRed.setOnAction(e -> root.setBackground
                (new Background(new BackgroundFill(Color.RED, new CornerRadii(0), new Insets(0)))));


        Scene scene = new Scene(root);

        stage.setScene(scene);
        stage.setTitle("Colour Changer");
        stage.show();
    }
        public static void main (String [] args){
            launch(args);
        }


    }


