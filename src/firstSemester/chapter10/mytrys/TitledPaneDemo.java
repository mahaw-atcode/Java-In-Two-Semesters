package firstSemester.chapter10.mytrys;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.TitledPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class TitledPaneDemo extends Application {

    @Override
    public void start(Stage primaryStage) {

        // 1. Create the content that will go INSIDE the TitledPane
        VBox contentBox = new VBox(10); // VBox with 10 pixels of spacing
        Label nameLabel = new Label("Enter Name:");
        TextField nameField = new TextField();
        Button submitBtn = new Button("Save");

        // Add the label, text field, and button to the VBox
        contentBox.getChildren().addAll(nameLabel, nameField, submitBtn);

        // 2. Create the TitledPane
        // We give it the title "User Details" and pass in our contentBox
        TitledPane profilePane = new TitledPane("User Details", contentBox);

        // 3. Optional behaviors
        profilePane.setCollapsible(true); // True by default; allows user to open/close it
        profilePane.setExpanded(false);   // Starts out collapsed (hidden) when the app opens

        // 4. Set up the main window (Stage)
        VBox rootLayout = new VBox(profilePane);
        rootLayout.setStyle("-fx-padding: 20px;"); // Add some padding around the edges

        Scene scene = new Scene(rootLayout, 300, 200);
        primaryStage.setTitle("TitledPane Example");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}