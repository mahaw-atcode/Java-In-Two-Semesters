package secondSemester.chapter17;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import secondSemester.chapter15.Book;
import secondSemester.chapter15.Library;


/*
expected features :
   add the given book into the collection  .......addBook(Book bookIn)
   remove the book with the given isbn..........removeBook(String isbnIn)
   return the number of books in the collection.......

   return the book with the given isbn or null if no such book
   return the set of books in the collection

   attributes of Book
    private String isbn;
    private String title;
    private String author;



 */





public class LibraryGUI extends Application
{ Library lib = new Library();

    Button addBookButton =  new Button("Add Book");

    private TextField isbnField = new TextField();
    private TextField titleField = new TextField();
    private TextField authorField = new TextField();


    private Label isbnLabel = new Label("ISBN");
    private Label titleLabel = new Label("Title");
    private Label authorLabel = new Label("Author");



    TextField ISBNField = new TextField();
    Button findButton = new Button("Find Book");
    Button removeButton = new Button("Remove Book");


    TextArea display1 = new TextArea();


    Button displayButton = new Button("Display Book");
    Button totalButton = new Button("Number of Books");

    TextArea display2 = new TextArea();






    private final TextArea displayArea = new TextArea();
    public void start(Stage stage)
    {
        HBox row1 = new HBox(170);
        row1.getChildren().addAll(isbnLabel, titleLabel, authorLabel);



        HBox row2 = new HBox(15);
        row2.getChildren().addAll(isbnField, titleField, authorField);

        VBox vbox1 = new VBox( row1, row2, addBookButton);



        ISBNField.setMaxWidth(150);
        ISBNField.setText("");
        display1.setMaxHeight(10);
        display1.setMaxWidth(300);
        HBox row3 = new HBox(30,ISBNField,findButton, removeButton);

       // VBox vbox2 = new VBox(10, new Label("ISBN"), ISBNField, row3, display1);





        HBox row4 = new HBox(20, displayButton, totalButton);
        display2.setEditable(false);
        VBox vbox3 = new VBox(10, row4, display2 );
//vbox3.setBackground(new Background(new BackgroundFill(Color.BLUE, new CornerRadii(1), new Insets(1))));



        // set the event action for the buttons
        Library books = new Library();
        addBookButton.setOnAction(e ->{
            String isbn = isbnField.getText();
            String title = titleField.getText();
            String author = authorField.getText();
            books.addBook(new Book(isbn,title,author));
        });

        findButton.setOnAction(e ->
                display2.setText(books.getBook(isbnField.getText()).toString()));



        removeButton.setOnAction(e ->{
            String isbn = ISBNField.getText();
            if(books.removeBook(isbn)) {
                display2.setText("Book was successfully removed");
            }
        } );


        displayButton.setOnAction(e -> display2.setText(String.valueOf(books.getAllBooks()))
        );

        totalButton.setOnAction(e ->
                display2.setText("There are " + books.getTotalNumberOfBooks() + " books" ));



        VBox root  = new VBox(30);
        root.getChildren().addAll(vbox1, row3, vbox3);
        root.setAlignment(Pos.TOP_LEFT);
        root.setBackground(new Background (new BackgroundFill(Color.LIGHTGREEN, new CornerRadii(0), new Insets(0))));

        Scene scene = new Scene(root,500,300);
        stage.setScene(scene);
        stage.setTitle("Library");
        stage.show();
    }
    public static void main(String[] args)
    {
        launch(args);
    }
}