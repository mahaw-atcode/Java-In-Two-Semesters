package firstSemester.chapter10.mytrys;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class InsetsDemo extends Application {
    @Override
    public void start(Stage primaryStage) {
        Button button = new Button("Click Me!");

        // VBox acts as our visible container/rectangle
        VBox box = new VBox(button);

        // Styling the box with a black border and light gray background to mark its edges
        box.setStyle("-fx-border-color: black; -fx-border-width: 2px; -fx-background-color: lightgray;");




        // SET THE INSETS (PADDING):
        // Parameters: Top = 40px, Right = 60px, Bottom = 40px, Left = 60px
        box.setPadding(new Insets(50, 50, 50, 50));









        Scene scene = new Scene(box);
        primaryStage.setTitle("JavaFX Insets Visual Demo");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}