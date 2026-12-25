package secondSemester.chapter16;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Ellipse;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

public class DrawRectangle extends Application
    {
        @Override
        public void start(Stage stage)
        {
            final double WIDTH = 400;
            final double HEIGHT = 400;
            Rectangle rect = new Rectangle(10, 10);
            rect.setFill(Color.RED);

            Ellipse ellipse = new Ellipse(10,10,10,10);
            Circle circle = new Circle(10,Color.RED);





            VBox root = new VBox();
            root.getChildren().addAll(rect,circle,ellipse);
            root.setAlignment(Pos.TOP_LEFT);
            Scene scene = new Scene(root, WIDTH, HEIGHT);

scene.setOnMouseDragged(e -> {
    rect.setWidth(e.getX());
    rect.setHeight(e.getY());
});


            scene.setOnMouseDragged(e -> {
                circle.setRadius(e.getX());
                circle.setRadius(e.getY());


            });

            scene.setOnMouseDragged(e -> {
                ellipse.setRadiusX(e.getX());
                ellipse.setRadiusY(e.getY());
            });


 scene.setOnMouseReleased(e -> rect.setHeight(HEIGHT));
            stage.setScene(scene);
            stage.setTitle("Draw Rectangle");
            stage.show();
        }
    public static void main(String[] args)
    {
        launch(args);
    }

}