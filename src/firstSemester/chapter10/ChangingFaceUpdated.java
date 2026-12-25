package firstSemester.chapter10;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.Background;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Arc;
import javafx.scene.shape.ArcType;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class ChangingFaceUpdated extends Application {
    public void start(Stage stage){
        // Create and configure the main Circle for the face
        Circle face = new Circle(125, 125, 80);
        face.setFill(Color.YELLOW);
        face.setStroke(Color.RED);

        // Create and Configure the circle for the right eye
        Circle rightEye = new Circle(86, 100, 10);
        rightEye.setFill(Color.YELLOW);
        rightEye.setStroke(Color.BLUE);

        // Create and configure the circle for the left eye
        Circle leftEye = new Circle(162, 100, 10);
        leftEye.setFill(Color.YELLOW);
        leftEye.setStroke(Color.BLUE);

        //Create and configure a smiling mouth (this is how it will start)
        Arc smilingMouth = new Arc(125, 150, 45, 35, 0, -180);
        smilingMouth.setFill(Color.YELLOW);
        smilingMouth.setStroke(Color.BLUE);
        smilingMouth.setType(ArcType.OPEN);

        Arc thinkingMouth = new Arc(125, 150, 45, 0, 0, -180);
        thinkingMouth.setFill(Color.YELLOW);
        thinkingMouth.setStroke(Color.BLUE);
        thinkingMouth.setType(ArcType.OPEN);

        Arc frownMouth = new Arc(125, 150, 45, 35, 0, -180);
        frownMouth.setFill(Color.YELLOW);
        frownMouth.setStroke(Color.BLUE);
        frownMouth.setType(ArcType.OPEN);
        // Create and configure the text
        Text caption = new Text(68, 240,"Changing Face");
        caption.setFill(Color.BLUE);
        caption.setFont(Font.font("Verdana",15));

        // Create a group that holds all the features
        Group group = new Group(face,smilingMouth, rightEye, leftEye, caption);





        // Create a button that will make the face smile
        Button smileButton = new Button("Smile");

        Button thinkingButton = new Button("Thinking");

        //Create a button that will make the face frown
        Button frownButton = new Button("Frown");

        // Create and configure a horizontal container to hold the buttons
        HBox buttonBox = new HBox(10    );
        buttonBox.setAlignment(Pos.CENTER);

        // add the buttons to the horizontal container
        buttonBox.getChildren().addAll(smileButton, thinkingButton,  frownButton);


        // Create and configure a vertical container to hold the button Box and the face group
        VBox root = new VBox(10);
        root.setBackground(Background.EMPTY);
        root.setAlignment(Pos.CENTER);

        // add the button and the face group to the vertical container
        root.getChildren().addAll(buttonBox,group);

        // Create and configure a new Scene
        Scene scene = new Scene(root, 250, 275, Color.YELLOW);

        // supply the code that is executed when the smile button is pressed
        smileButton.setOnAction(e ->{
                    group.getChildren().remove(thinkingMouth);
                    group.getChildren().remove(frownMouth);
                    group.getChildren().add(smilingMouth);
                    smilingMouth.setLength(-180);
                });


        // supply the code that is executed when the frown button is pressed
        frownButton.setOnAction(e ->{
            group.getChildren().remove(thinkingMouth);
            group.getChildren().remove(smilingMouth);
            group.getChildren().add(frownMouth);
            frownMouth.setLength(180);
        } );

        thinkingButton.setOnAction(e -> {
                     group.getChildren().remove(smilingMouth);
                     group.getChildren().remove(frownMouth);
                     group.getChildren().add(thinkingMouth);


                });

            // add the scene to the stage, then the title
            stage.setScene(scene);
            stage.setTitle("Changing Face");
            stage.show();

        }
    public static void main (String [] args){
        launch(args);
    }
    }
