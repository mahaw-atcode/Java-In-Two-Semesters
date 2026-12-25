package secondSemester.chapter21;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class TabTest extends Application
{
    public void start (Stage stage)
    {
        TabPane tabPane = new TabPane();
        Tab tab1 = new Tab("hello");
        Tab tab2 = new Tab("hi");
        Tab tab3 = new Tab("next ");
        Tab tab4 = new Tab("previous");
        tabPane.getTabs().addAll(tab1, tab2, tab3, tab4);
        tab1.setContent(new Text("hello"));


        VBox root = new VBox(tabPane);
        Scene scene = new Scene(root, 400, 300);
        stage.setScene(scene);
        stage.setTitle("tab test page");
        stage.show();
    }
    public static void main(String[] args)
    {
        launch(args);
    }

}
