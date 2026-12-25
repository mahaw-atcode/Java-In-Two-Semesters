package secondSemester.chapter16;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.scene.web.WebView;
import javafx.stage.Stage;

public class WebBrowser extends Application
{
    @Override
    public void start(Stage stage)
    {
        // create and configure a WebView node
        WebView wv = new WebView();
        wv.setMaxSize(750,700);

        // create the text field where  the URL will be entered
        TextField entry = new TextField();
        entry.setMaxWidth(750);

        /* define the behavior that occurs when the URL has been
         entered and the Enter key has been pressed
         */
        entry.setOnKeyTyped(e -> {
            String url;
            if(e.getCharacter().equals("\r"))
            {
                url = entry.getText();
                if(!url.startsWith("https"))
                {
                    url = "https://" + url;
                }
                wv.getEngine().load(url);
            }
        });

        VBox root = new VBox(20);
        root.setAlignment(Pos.CENTER);

        root.setMaxSize(750,700);
        root.getChildren().addAll(entry,wv);

        Scene scene = new Scene(root,700, 750);

        stage.setScene(scene);
        stage.setTitle("Browser example");
        stage.show();
    }

    public static void main(String [] args)
    {
        launch(args);
    }
}
