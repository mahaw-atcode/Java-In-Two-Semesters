package firstSemester.chapter10.mytrys;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.*;
import javafx.scene.shape.Rectangle;
import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class TrafficLight extends Application {
    public void start(Stage stage) {

        Rectangle rectangle = new Rectangle(20, 17, 40, 110);
        rectangle.setFill(Color.DARKGRAY);
        rectangle.setStroke(Color.BLACK);

        Circle red = new Circle(40,35, 15,Color.DARKRED);
        Circle yellow = new Circle(40,70, 15,Color.DARKGOLDENROD);
        Circle green = new Circle(40,105, 15,Color.DARKGREEN);

        Text text = new Text(0,0,"Traffic Light");
        text.setFont(Font.font("Arial",20));


        Group group = new Group(rectangle, green, yellow, red, text);



        Button stop = new Button("Stop!");
        Button wait = new Button("Wait");
        Button go = new Button("Go!");

        HBox hBox = new HBox(10);
        hBox.getChildren().addAll(stop, wait, go);
        hBox.setAlignment(Pos.CENTER);
        hBox.setBorder(new Border(new BorderStroke(Color.BLACK, BorderStrokeStyle.SOLID,
                new CornerRadii(0), new BorderWidths(2))));
        hBox.setBackground(new Background(new BackgroundFill(Color.DARKGRAY,
                new CornerRadii(0), new Insets(5))));


        VBox root = new VBox(group,hBox);
        root.setAlignment(Pos.CENTER);

        stop.setOnAction(e ->
        {
            green.setFill(Color.DARKGREEN);
            yellow.setFill(Color.DARKGOLDENROD);
            red.setFill(Color.RED);
        });

        wait.setOnAction(e -> {
            green.setFill(Color.DARKGREEN);
            yellow.setFill(Color.YELLOW);
            red.setFill(Color.DARKRED);
        });

        go.setOnAction(e -> {
                green.setFill(Color.LIME);
                yellow.setFill(Color.DARKGOLDENROD);
                 red.setFill(Color.DARKRED);
        });

Scene scene = new Scene(root, 250,275);


stage.setScene(scene);
stage.show();
    }
public static void main (String [] args){
        launch(args);
}
}



