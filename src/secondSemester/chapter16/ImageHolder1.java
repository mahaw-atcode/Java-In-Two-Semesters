package secondSemester.chapter16;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.FlowPane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class ImageHolder1 extends Application
{
    @Override
    public void start(Stage stage)
    {
        // Load your images
        Image imageTrees = new Image("Trees.jpg");
        Image imageFreeWild = new Image("freeWild.jpg");

        // Create separate ImageView instances for each control
        ImageView scrollerImageView = new ImageView(imageTrees);
        ImageView buttonImageView = new ImageView(imageFreeWild);

        // Optional: Scale down the button image so it fits nicely
        buttonImageView.setFitWidth(50);
        buttonImageView.setFitHeight(50);
        buttonImageView.setPreserveRatio(true);

        // Setup ScrollPane
        ScrollPane scroller1 = new ScrollPane(scrollerImageView);
        scroller1.setPrefViewportWidth(250);
        scroller1.setPrefViewportHeight(350);

        // Setup Button
        Button button = new Button("quit");
        button.setGraphic(buttonImageView);
        button.setBackground(new Background(new BackgroundFill(Color.YELLOW, new CornerRadii(0), new Insets(0))));
        button.setAlignment(Pos.CENTER);

        // Layout container
        FlowPane root = new FlowPane();
        root.setAlignment(Pos.CENTER);
        root.setHgap(10);
        root.getChildren().addAll(scroller1, button);

        Scene scene = new Scene(root, 400, 600);
        stage.setScene(scene);
        stage.setTitle("Image Example");
        stage.show();
    }

    public static void main (String[] args)
    {
        launch(args);
    }
}