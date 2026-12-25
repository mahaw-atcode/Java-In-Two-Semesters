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

public class SliderDemo1 extends Application
{
    @Override
    public void start(Stage stage)
    {
        final double horizSliderWidth = 300;
        final double vertSliderHeight = 300;

        // numbers will be formatted to one decimal place
        DecimalFormat df = new DecimalFormat("0.0");


        Rectangle rectangle = new Rectangle();

        // create and configure the vertical slider
        Slider vertSlider = new Slider(0, 20, 0    );
        vertSlider.setMinHeight(vertSliderHeight);
        vertSlider.setShowTickMarks(true);
        vertSlider.setShowTickLabels(true);
        vertSlider.setSnapToTicks(true);
        vertSlider.setMajorTickUnit(5.0);
        vertSlider.setMinorTickCount(10);
        vertSlider.setOrientation(Orientation.VERTICAL); //default is horizontal

        // create and configure the horizontal slider
        Slider horizSlider = new Slider(0, 30, 0    );
        horizSlider.setMinHeight(horizSliderWidth);
        horizSlider.setShowTickMarks(true);
        horizSlider.setShowTickLabels(true);
        horizSlider.setSnapToTicks(true);
        horizSlider.setMajorTickUnit(1.0);
        horizSlider.setMinorTickCount(4);

       horizSlider.valueProperty().bindBidirectional(vertSlider.valueProperty()); // my code

        System.out.println( horizSlider.getValue());

        // create two labels to keep track of each slider position
        Label horizLabel = new Label("Current value is 0.0");
        Label vertLabel = new Label("Current value is 0.0");





        // add a lister to the vertical slider
        vertSlider.valueProperty().addListener(
                (observable, oldValue,newValue) ->{
                        vertLabel.setText("Current value is " + df.format(newValue));
        rectangle.setWidth( horizSlider.getValue()); }
        );
        // add a listener to the horizontal slider
        horizSlider.valueProperty().addListener(
                (obsValue,oldValue,newValue) -> {
                    horizLabel.setText("Current value is " + df.format(newValue));
                    rectangle.setHeight(vertSlider.getValue());
                });





        rectangle.setFill(Color.GREEN);



        //create and configure a VBox to hold the vertical slider and label
        VBox vertBox = new VBox(10);
        vertBox.setAlignment(Pos.BOTTOM_LEFT);
        vertBox.setMinWidth(horizSliderWidth/3);
        vertBox.getChildren().addAll(vertSlider,vertLabel);

        // create and configure a VBox to hold  the horizontal slider and label
        VBox horizBox= new VBox(10);
        horizBox.setAlignment(Pos.BOTTOM_LEFT);
        horizBox.getChildren().addAll(horizSlider, horizLabel);

        // create and configure an HBox as root
        HBox root = new HBox(30);
        root.setPadding(new Insets(10, 10, 10, 10));
        root.getChildren().addAll(horizBox, vertBox,rectangle);

        // create and configure the scene and the stage
        Scene scene  = new Scene(root, 460, 350);
        stage.setScene(scene);
        stage.setTitle("Slider Example");
        stage.show();

    }
    public static void main(String[] args)
    {
        launch(args);
    }
}
