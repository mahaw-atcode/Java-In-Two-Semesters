package secondSemester.chapter16;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Orientation;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

import java.text.DecimalFormat;

public class SliderDemoAi2 extends Application
{
    @Override
    public void start(Stage stage)
    {
        final double horizSliderWidth = 300;

        // Numbers will be formatted to one decimal place
        DecimalFormat df = new DecimalFormat("0.0");

        // Create the expanding rectangle
        Rectangle rectangle = new Rectangle();
        rectangle.setFill(Color.BLUE);

        // Create and configure the horizontal slider (0 to 10, matching textbook diagram)
        Slider horizSlider = new Slider(0, 10, 0);
        horizSlider.setPrefWidth(horizSliderWidth);
        horizSlider.setShowTickMarks(true);
        horizSlider.setShowTickLabels(true);
        horizSlider.setSnapToTicks(true);
        horizSlider.setMajorTickUnit(1.0);
        horizSlider.setMinorTickCount(0);

        // Create and configure the vertical slider (0 to 20, matching textbook diagram)
        Slider vertSlider = new Slider(0, 20, 0);
        vertSlider.setMinHeight(250);
        vertSlider.setShowTickMarks(true);
        vertSlider.setShowTickLabels(true);
        vertSlider.setSnapToTicks(true);
        vertSlider.setMajorTickUnit(5.0);
        vertSlider.setMinorTickCount(4);
        vertSlider.setOrientation(Orientation.VERTICAL);

        // Bind slider values bidirectionally
        horizSlider.valueProperty().bindBidirectional(vertSlider.valueProperty());

        // FIX 1: Scale the rectangle dimensions so they grow to a visible size
        // (multiplying slider values by 20 gives a nice large rectangle)
        rectangle.widthProperty().bind(horizSlider.valueProperty().multiply(20));
        rectangle.heightProperty().bind(vertSlider.valueProperty().multiply(20));

        // Create labels to keep track of each slider position
        Label horizLabel = new Label("Current value is 0.0");
        Label vertLabel = new Label("Current value is 0.0");

        horizSlider.valueProperty().addListener((obs, oldVal, newVal) ->
                horizLabel.setText("Current value is " + df.format(newVal))
        );
        vertSlider.valueProperty().addListener((obs, oldVal, newVal) ->
                vertLabel.setText("Current value is " + df.format(newVal))
        );

        // Create VBox for horizontal slider and its label
        VBox horizBox = new VBox(5);
        horizBox.getChildren().addAll(horizSlider, horizLabel);

        // FIX 2: Create a left pane holding the Rectangle on top and the horizontal slider box underneath
        VBox leftPane = new VBox(20);
        leftPane.setAlignment(Pos.BOTTOM_LEFT);
        leftPane.getChildren().addAll(rectangle, horizBox);

        // Create VBox to hold the vertical slider and its label on the right
        VBox vertBox = new VBox(5);
        vertBox.setAlignment(Pos.BOTTOM_RIGHT);
        vertBox.getChildren().addAll(vertSlider, vertLabel);

        // Root HBox: Left pane (Rectangle + Horizontal Slider) on the left, Vertical Slider on the right
        HBox root = new HBox(30);
        root.setPadding(new Insets(20, 20, 20, 20));
        root.getChildren().addAll(leftPane, vertBox);

        // Create and configure the scene and the stage
        Scene scene = new Scene(root, 520, 380);
        stage.setScene(scene);
        stage.setTitle("Slider Example");
        stage.show();
    }

    public static void main(String[] args)
    {
        launch(args);
    }
}