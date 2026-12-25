package secondSemester.chapter16;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class CSSDemo extends Application
{
    @Override
    public void start (final Stage stage)
    {
        HBox row1 = new HBox();
        HBox row2 = new HBox();
        HBox row3 = new HBox();

        Label nameLabel  = new Label("Name");
        TextField nameField = new TextField();

        Label addressLabel = new Label("Address");
        TextField addressField = new TextField();

        Button backButton = new Button("Back");
        Button saveAndContinueButton = new Button("Save and Continue");
        Button saveAndQuitButton = new Button("Save and continue");
        Button quitButton = new Button("Quit");
        Button nextButton = new Button("Next");



        backButton.getStyleClass().add("button1");
        nextButton.getStyleClass().add("button1");
        backButton.getStyleClass().add("button1");
// Add styling or classes for the other buttons if your CSS defines them,
// or set preferred sizes so they don't stretch infinitely.
        row3.setId("row3");


        saveAndContinueButton.getStyleClass().add("button1");
        saveAndQuitButton.getStyleClass().add("button1");
        quitButton.setId("quit");

        row1.getChildren().addAll(nameLabel, nameField);
        row2.getChildren().addAll(addressLabel, addressField);
        row3.getChildren().addAll(backButton, saveAndContinueButton,saveAndQuitButton,quitButton,nextButton);

        VBox root = new VBox();
        root.getChildren().addAll(row1,row2,row3);

        Scene scene = new Scene(root);
        scene.getStylesheets().add("Example.css");

        stage.setScene(scene);
        stage.setTitle("Registration Form");
        stage.show();

    }

    public static void main(String[] args)
    {
        launch(args);
    }
}













