package secondSemester.chapter17;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class CardMenuExample extends Application
{
    private int currentCard = 0; // to keep track of the cards
    private StackPane stack = new StackPane(); // to hold the cards                   //    StackPane: stack

    @Override
    public void start(Stage stage)
    {
        // create a label for the first card (choosing the level)
        Label levelLabel = new Label("choose your level");                                           // levelLabel
        levelLabel.setFont(Font.font ("Verdana", 15));

        // create an HBox containing three dummy buttons for  the first card( choosing the level)
        HBox levelButtons = new HBox(10);                                                   // HBox: levelButton
        levelButtons.getChildren().addAll(new Button("Novice"),
                                          new Button("Regular"), new Button("Expert") );
        levelButtons.setAlignment(Pos.CENTER);

        // create a VBox to act as the first card
        VBox levelPanel = new VBox(10);

        // add the label and buttons to the first VBox
        levelPanel.getChildren().addAll(levelLabel, levelButtons);       // VBox: levelPanel <---(levelLabel,levelButton)






        // create a label for the second card (choosing the character)
        Label characterLabel = new Label("  Choose your character  ");                       //characterLabel
        characterLabel.setFont(Font.font ("Verdana", 15));

        // create an HBox containing four dummy Buttons
        // for the second card (choosing the character)
        HBox characterButtons = new HBox(10);                                       // HBox:  characterButtons
        characterButtons.getChildren().addAll(new Button("Zorrik"), new Button("Klugg"),
                                               new Button("Grogg"), new Button("Skrankk"));
        characterButtons.setAlignment(Pos.CENTER);

        // Create a VBox to act as the second card
        VBox characterPanel = new VBox(10);
        characterPanel.getChildren().addAll(characterLabel,
                                  characterButtons);         // VBox  characterPanel <--(characterLabel, characterButtons)
        characterPanel.setAlignment(Pos.CENTER  );






        // Create a label for the second card (choosing the location);
        Label locationLabel = new Label("choose your location");                                  //locationLabel
        locationLabel.setFont(Font.font("Verdana",10));

        // create an HBox containing two dummy buttons
        // for the third card (choosing the location)
        HBox locationButtons = new HBox(10);                                              //HBox: locationButtons
        locationButtons.getChildren().addAll(new Button("Castle of Doom"),
                                             new Button("Forest of Fear"));
        locationButtons.setAlignment(Pos.CENTER);

        // Create a VBox to act as the third card
        VBox locationPanel = new VBox(10    );           //VBox  locationPanel <--- (locationLabel,locationButtons)
        locationPanel.getChildren().addAll(locationLabel, locationButtons);
        locationPanel.setAlignment(Pos.CENTER);





        // create and configure buttons for moving back and forth through the cards
        Button nextButton = new Button(" Next ");                                      // nextButton
        Button previousButton = new Button("Previous");                                // previousButton

        nextButton.setFont(Font.font("Verdana", 10));
        previousButton.setFont(Font.font("Verdana", 10));

        // configure the stack pane
        stack.setPadding(new Insets(10, 10, 10, 10));
        stack.setBackground(new Background(new BackgroundFill(Color.YELLOW,
                                            CornerRadii.EMPTY, Insets.EMPTY)));
        stack.setAlignment(Pos.CENTER);

        // add the cards to the stack pane
        stack.getChildren().addAll(levelPanel, characterPanel, locationPanel);    // stack <-3 VBoxes(levelPanel, characterPanel, locationPanel)

        // show the first card and hide the other two
        stack.getChildren().get(0).setVisible(true);
        stack.getChildren().get(1).setVisible(false);
        stack.getChildren().get(2).setVisible(false);

        // create and configure an HBox
        HBox root = new HBox(20);                                           // HBox : root
        root.setBackground(Background.EMPTY);
        root.setAlignment(Pos.CENTER);

        // add the "previous" button , the stack of cards and the "next" button
        root.getChildren().addAll(previousButton, stack, nextButton);      //   root <---(previousButtons,stack,nextButton)

        // add event handlers to call the relevant helper methods
        nextButton.setOnAction( e -> next());
        previousButton.setOnAction( e -> previous());


        // create and configure the scene
        Scene scene  = new Scene(root, 500, 200, Color.DARKBLUE);

        // create and configure the stage
        stage.setScene(scene);
        stage.setTitle("The Dungeons of Schpiltz");
        stage.show();
    }

    // define the helper method for the "next" button
    private void next()
    {
        if(currentCard != stack.getChildren().size()-1) // if we are not at the last card
        {
            currentCard++; // make the next card the current card
        }
        // move through the cards: show the current card, hide the others
        for(int i = 0; i<= stack.getChildren().size()-1; i++)
        {
            if(i == currentCard)
            {
                stack.getChildren().get(i).setVisible(true);
            }
            else
            {
                stack.getChildren().get(i).setVisible(false);
            }
        }
    }

    // defin the helper method for the "previous" button
    private void previous()
    {
        if(currentCard != 0)  // if we are not at the first card
            currentCard--;  // make the previous card the current card

        // move through the cards: show the current card, hide the others
        for(int i = 0; i <= stack.getChildren().size()-1; i++)
        {
            if( i == currentCard)
            {
                stack.getChildren().get(i).setVisible(true);
            }
            else
            {
                stack.getChildren().get(i).setVisible(false);
            }
        }
    }
    public static void main(String [] args)
    {
        launch(args);
    }

}
