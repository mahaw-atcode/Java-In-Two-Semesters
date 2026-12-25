package secondSemester.chapter16;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class PropertyExample1 extends Application
{
    @Override
    public void start(Stage stage)
    {
        TextField top = new TextField();
        TextField bottom = new TextField();
        TextField middle = new TextField();
        top.setMaxWidth(240);
        bottom.setMaxWidth(420);
        middle.setMaxWidth(250);

        // bind the text property of the bottom text field to that of th top
        bottom.textProperty().bindBidirectional(top.textProperty());
        middle.textProperty().bindBidirectional(bottom.textProperty());




        VBox root = new VBox(10);
        root.getChildren().addAll(top, bottom,middle);
        root.setAlignment(Pos.CENTER);
        Scene scene = new Scene(root, 480, 200);
        stage.setScene(scene);
        stage.setTitle("Property Example");
        stage.show();
    }

    public static void main(String[] args)
    {
        launch(args);
    }
}
