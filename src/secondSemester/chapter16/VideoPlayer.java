package secondSemester.chapter16;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaView;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.File;

public class VideoPlayer extends Application
{
    @Override
    public void start(Stage stage)
    {
        // create a File Object from the video file
        File file = new File("src/BigBunny.mp4");

        // create a Media object from the File Object
        // my_note - the .toURI() changes the file to file path url
        Media media = new Media(file.toURI().toString());

        // create a MediaPlayer object from the Media Object
        MediaPlayer mp = new MediaPlayer(media);

        // create an MediaView object from the MediaPlayer Object
        MediaView mv = new MediaView(mp);

// Scale the video down to fit nicely in your 800x500 window
        mv.setFitWidth(650);          // Sets a maximum width for the video display
        mv.setPreserveRatio(true);    // Keeps the video from looking stretched or squished

        // create the buttons
        Button playFromStartButton = new Button("Play from start" );
        Button pauseButton = new Button("Pause");
        Button resumeButton = new Button("Resume");


        // create and configure an HBox to hold the buttons
        HBox buttonBox = new HBox(20);
        buttonBox.setAlignment(Pos.CENTER);
        buttonBox.getChildren().addAll(playFromStartButton,pauseButton, resumeButton);

        // add event handlers to the buttons
        playFromStartButton.setOnAction(e -> {
            mp.seek(Duration.millis(0));
            mp.play();
        });

        pauseButton.setOnAction(e -> mp.pause());
        resumeButton.setOnAction(e -> mp.play() );

        // create the root container, and add it to the scene and stage
        VBox root = new VBox(20);
        root.setAlignment(Pos.CENTER);
        root.getChildren().addAll(mv,buttonBox);

        Scene scene = new Scene(root, 800, 500);
        stage.setScene(scene );
        stage.setTitle("Video Example");
        stage.show();
    }
    public static void main(String[] args)
    {
        launch(args);
    }

}
