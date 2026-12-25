package firstSemester.chapter10;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Line;
import javafx.stage.Stage;

public class Triangle extends Application{
    public void start(Stage stage){
        Line line1 = new Line(100, 70,400, 250);
        Line line2 = new Line(100, 70,100, 250);
        Line line3 = new Line(100, 250,400, 250);

        Group group = new Group(line1,line2,line3);

        VBox root = new VBox();
        root.getChildren().add(group);
        root.setAlignment(Pos.CENTER);

        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.setTitle("Triangle");
        stage.show();

    }
    public static void main (String [] args){
        launch(args);
    }
}
