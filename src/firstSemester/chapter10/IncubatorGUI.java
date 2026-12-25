package firstSemester.chapter10;

import firstSemester.chapter8.Incubator;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class IncubatorGUI extends Application {
     Incubator incubator =  new Incubator();

    public void start(Stage stage){
        Button incTemp = new Button();
        incTemp.setText("Increase");
        Button decTemp = new Button();
        decTemp.setText("Decrease");
        Button displayTemp = new Button();
        displayTemp.setText("Display Temperature");
        Button help = new Button();
        help.setText("Help!");

        HBox buttonBox = new HBox(10);
        buttonBox.getChildren().addAll(incTemp, decTemp, displayTemp, help);
//        buttonBox.setBackground(new Background( new BackgroundFill(Color.RED,new CornerRadii(0),new Insets(2))));
        buttonBox.setAlignment(Pos.CENTER);

        Label display = new Label("The current temperature of the incubator is 5");
        display.setFont(Font.font("Arial", 15));


        incTemp.setOnAction(e -> {
            String s = "";
            int currentTemp = incubator.getTemperature();
            if(currentTemp == 10){
                display.setText("The current temperature of the incubator is : " + currentTemp
                        + " \n WARNING! temperature too hot" );
            }
            else {
                incubator.increaseTemperature();
                display.setText("temperature: " + s + incubator.getTemperature());
            }
        });
        decTemp.setOnAction(e -> {
            String s = "";
            int currentTemp = incubator.getTemperature();
            if(currentTemp == -10){
              display.setText("The current temperature of the incubator is : " + currentTemp
                      + " \n WARNING! temperature too cold" );
            }
            else {
                incubator.decreaseTemperature();
                display.setText("temperature: " + s + incubator.getTemperature());
            }
        });
        displayTemp.setOnAction(e -> {
            String s = "";
            display.setText( "The Current temperature: " + s + incubator.getTemperature());
        });

        String helper =
                """ 
                      Button functions
                Increase: Increases the current temperature of the incubator.
                Decrease: to decrease the current temperature of the incubator.
                display: displays the current temperature.
                """;
        help.setOnAction(e -> display.setText(helper));



VBox root = new VBox(10);
//root.getChildren().addAll(display,buttonBox);
root.getChildren().addAll(buttonBox, display);
root.setAlignment(Pos.CENTER);

        Scene scene = new Scene(root,500,200);
        stage.setScene(scene);
        stage.setTitle("Incubator");
        stage.show();

    }
    public static void main (String [] args){
        launch(args);
    }
}
