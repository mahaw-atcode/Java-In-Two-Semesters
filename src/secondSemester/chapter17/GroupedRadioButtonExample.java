package secondSemester.chapter17;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class GroupedRadioButtonExample extends Application
{
    @Override
    public void start(Stage stage)
    {
        final double WIDTH = 350;
        final double HEIGHT = 200;

        // declare the radio buttons                                                    // radio buttons
        RadioButton adultSingle = new RadioButton("Starter");
        RadioButton childSingle = new RadioButton("Main");
        RadioButton adultReturn = new RadioButton("Dessert");
        RadioButton childReturn = new RadioButton("Drink");



        // add the radio buttons to a toggle group
        ToggleGroup group = new ToggleGroup();                       // Toggle group <----radio buttons
        group.getToggles().addAll(adultSingle, childSingle, adultReturn, childReturn);


        Button submitButton = new Button("Choose your ticket");                        // submitButton
        Label message= new Label();
        // clicking the button
        submitButton.setOnAction(e -> {
            String yourOrder = "You have chosen: ";
            if(!adultSingle.isSelected()  && !childSingle.isSelected()
               && !adultReturn.isSelected() && !childReturn.isSelected()) {
                yourOrder= "You did not chose a ticket";
            }
            else
            {
                if(adultSingle.isSelected())
                {
                    yourOrder = yourOrder + "Adult Single";
                }
               else if(childSingle.isSelected())
                {
                    yourOrder = yourOrder + " child Single";
                }
               else if(adultReturn.isSelected())
                {
                    yourOrder = yourOrder + "Adult Return";
                }
               else if(childReturn.isSelected())
                {
                    yourOrder = yourOrder + " Child Return";
                }
            }
            message.setText(yourOrder);
        });

        VBox root = new VBox(10);                                     //   VBox root
        root.setPadding(new Insets(20, 20, 20, 20));
        root.setAlignment(Pos.CENTER_LEFT);
        root.getChildren().addAll(adultSingle, childSingle, adultReturn,          // root <---( radiobuttons, submitButton, Label)
                                   childReturn, submitButton,message);

        Scene scene = new Scene(root, WIDTH, HEIGHT);
        stage.setScene(scene);
        stage.setTitle("Grouped Radio Button Example");
        stage.show();
    }
    public static void main(String[] args)
    {
        launch(args);
    }
}
