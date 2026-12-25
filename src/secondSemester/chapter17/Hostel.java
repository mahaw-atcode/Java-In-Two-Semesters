package secondSemester.chapter17;

import firstSemester.chapter11.Payment;
import firstSemester.chapter11.PaymentList;
import firstSemester.chapter11.Tenant;
import firstSemester.chapter11.TenantList;

import firstSemester.chapter12.TenantFileHandler;
import javafx.application.Application;

import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

import java.text.NumberFormat;

/** GUI for the Hostel application
 *@author Charatan and Kans
 * @version 7th April 2018
 */
public class Hostel extends Application
{
    // attributes
    private int noOfRooms;
    private TenantList list;

    // WIDTH and HEIGHT of GUI stored as constants
    private final int WIDTH = 800;
    private final int HEIGHT = 500;

    // visual components declared as attributes of the class
    private Label headingLabel = new Label("Hostel Application");
    private Label roomLabel1 = new Label("Room");
    private TextField roomField1 = new TextField();
    private Label nameLabel1 = new Label("Name");
    private TextField nameField = new TextField();

    private Button addButton = new Button("Add Tenant");
    private Button displayButton = new Button("Display Tenants");
    private Button removeButton = new Button("Remove Tenant");
    private Button saveAndQuitButton = new Button("Save and Quit");
    Button searchButton = new Button("Search");

    private TextArea displayArea1 = new TextArea();
    private Label roomLabel2 = new Label("Room");
    private TextField roomField2 = new TextField();
//    private Label monthLabel = new Label("Month");
   // private TextField monthField = new TextField();
    private Label amountLabel = new Label("Amount");
    private TextField amountField = new TextField();
    private Button paymentButton = new Button("Make Payment");
    private Button listButton = new Button("List Payments");
    private TextArea displayArea2 = new TextArea();


    ComboBox<String> monthBox  = new ComboBox<>();




    // methods

    @Override
    /** Initializes the screen
     * @param stage: The scene's stage
     */
    public void start(Stage stage)
    {

        // Add the months of the year to the combo box
        monthBox.getItems().addAll("September", "November", "December", "January",
                "February", "March", "April" , "June", "July", "August");
        monthBox.setValue("Month");




        noOfRooms = getNumberOfRooms(); // call private method

        // initialize the tenant list
        list = new TenantList(noOfRooms);
        TenantFileHandler.readRecords(list);


        // Create four HBoxes
        HBox roomDetails = new HBox(10);
        HBox tenantButtons = new HBox(10);
        HBox paymentDetails = new HBox(10);
        HBox paymentButtons = new HBox(10);

        // add components to HBoxes
        roomDetails.getChildren().addAll(roomLabel1, roomField1, nameLabel1, nameField);
        tenantButtons.getChildren().addAll(addButton, displayButton, removeButton,
                                           searchButton, saveAndQuitButton);
//        paymentDetails.getChildren().addAll(roomLabel2, roomField2,monthBox, monthField,
               // amountLabel, amountField);
         paymentDetails.getChildren().addAll(roomLabel2, roomField2,monthBox,
             amountLabel, amountField);
        paymentButtons.getChildren().addAll(paymentButton, listButton);

        // create VBox
        VBox root = new VBox(10);

        // add all components to VBox
        root.getChildren().addAll(headingLabel, roomDetails, tenantButtons, displayArea1,
                paymentDetails, paymentButtons, displayArea2);

        //Create the scene
        Scene scene = new Scene(root, Color.LIGHTBLUE);

        // set font of heading
        Font font = new Font("Calibri", 40);
        headingLabel.setFont(font);

        // set alignment of HBoxes
        roomDetails.setAlignment(Pos.CENTER);
        tenantButtons.setAlignment(Pos.CENTER);
        paymentDetails.setAlignment(Pos.CENTER);
        paymentButtons.setAlignment(Pos.CENTER);

        // set alignment of Vbox
        root.setAlignment(Pos.CENTER);

        // set minimum and maximum width of components
        roomField1.setMaxWidth(50);
        roomField2.setMaxWidth(50);

        roomDetails.setMinWidth(WIDTH);
        roomDetails.setMaxWidth(WIDTH);

        tenantButtons.setMinWidth(WIDTH);
        tenantButtons.setMaxWidth(WIDTH);

        paymentDetails.setMinWidth(WIDTH);
        paymentDetails.setMaxWidth(WIDTH);

        paymentButtons.setMinWidth(WIDTH);
        paymentButtons.setMaxWidth(WIDTH);

        root.setMinSize(WIDTH, HEIGHT);
        root.setMaxSize(WIDTH, HEIGHT);

        displayArea1.setMaxSize(WIDTH - 80, HEIGHT / 5);
        displayArea2.setMaxSize(WIDTH - 80, HEIGHT / 5);

        stage.setWidth(WIDTH);
        stage.setHeight(HEIGHT);

        // Customize buttons
        addButton.setBackground(new Background(new BackgroundFill(Color.LIGHTYELLOW,
                new CornerRadii(10), Insets.EMPTY)));
        displayButton.setBackground(new Background(new BackgroundFill(Color.LIGHTYELLOW,
                new CornerRadii(10), Insets.EMPTY)));
        removeButton.setBackground(new Background(new BackgroundFill(Color.LIGHTYELLOW,
                new CornerRadii(10), Insets.EMPTY)));
        saveAndQuitButton.setBackground(new Background(new BackgroundFill(Color.LIGHTYELLOW,
                new CornerRadii(10), Insets.EMPTY)));
        paymentButton.setBackground(new Background(new BackgroundFill(Color.LIGHTYELLOW,
                new CornerRadii(10), Insets.EMPTY)));
        listButton.setBackground(new Background(new BackgroundFill(Color.LIGHTYELLOW,
                new CornerRadii(10), Insets.EMPTY)));

        // call private methods for button event handlers
        addButton.setOnAction(e -> addHandler());
        displayButton.setOnAction(e -> displayHandler());
        removeButton.setOnAction(e -> removeHandler());
        paymentButton.setOnAction(e -> paymentHandler());
        listButton.setOnAction(e -> listHandler());
        saveAndQuitButton.setOnAction(e -> saveAndQuitHandler());
        searchButton.setOnAction(e -> searchHandler());

        // Configure the stage and make the stage visible
        stage.setScene(scene);
        stage.setTitle("Hostel Application");
        stage.setResizable(false);
        stage.show();
    }

    /**
     * Method to request number of hostel rooms from the user
     * @return number of rooms
     */
    private int getNumberOfRooms()  {
        TextInputDialog dialog = new TextInputDialog();
        dialog.setHeaderText("How many rooms?");
        dialog.setTitle("Room Information Request");
        String response = dialog.showAndWait().get();

        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setHeaderText("Conformation Alert");
        alert.setContentText("you have chosen " + response + " rooms. Confirm?");
        alert.showAndWait();

        return Integer.parseInt(response);


    }

    // event handler method
    private void addHandler()
    {
        try {

            String roomEntered = roomField1.getText();
            String nameEntered = nameField.getText();
            //check for errors
            if (roomEntered.length() == 0 || nameEntered.length() == 0) {
                displayArea1.setText("Room number and name must be entered");
            } else if (Integer.parseInt(roomEntered) < 1 || Integer.parseInt(roomEntered) > noOfRooms) {
                displayArea1.setText("There are only " + noOfRooms + "rooms");
            } else if (list.search(Integer.parseInt(roomEntered)) != null) {
                displayArea1.setText("Room number " + Integer.parseInt(roomEntered) + " is occupied");
            } else // ok to add a Tenant
            {
                Tenant t = new Tenant(nameEntered, Integer.parseInt(roomEntered));
                list.addTenant(t);
                roomField1.setText("");
                nameField.setText("");
                displayArea1.setText("New tenant in room " + roomEntered + " successfully added");
            }
        }
        catch(NumberFormatException e) // catch exception and display error message oon GUI
        {
            displayArea1.setText("Invalid room number " + e.getMessage() + "\nEnter whole numbers only!");
        }

    }

 public void displayHandler() {
        int i;
        if (list.isEmpty()) // no rooms to display
        {
            displayArea1.setText("All room are empty");
        }
        else // display rooms
        {
            displayArea1.setText("Room" + "\t" + "Name" + "\n");
            for (i = 1; i <= list.getTotal(); i++) {
                displayArea1.appendText(list.getTenant(i).getRoom()
                        + "\t\t"
                        + list.getTenant(i).getName() + "\n");
            }
        }
    }

    private void removeHandler()
    {
        String roomEntered = roomField1.getText();
        // check for errors
        if (roomEntered.length() == 0) {
            displayArea1.setText("Room number must be entered");
        } else if (Integer.parseInt(roomEntered) < 1 || Integer.parseInt(roomEntered) > noOfRooms) {
            displayArea1.setText("Invalid room number");
        } else if (list.search(Integer.parseInt(roomEntered)) == null) {
            displayArea1.setText("Room number " + roomEntered + "is empty");
        } else // ok to remove Tenant
        {
            list.removeTenant(Integer.parseInt(roomEntered));
            displayArea1.setText("Tenant removed from room " + Integer.parseInt(roomEntered));
        }
    }

    private void paymentHandler()
    {
        String roomEntered = roomField2.getText();
        String monthEntered = monthBox.getValue();
        String amountEntered = amountField.getText();

        // check for errors
        if (roomEntered.length() == 0 || monthEntered.length() == 0 || amountEntered.length() == 0) {
            displayArea2.setText("Room number, month and amount must all be entered ");
        }
        else if (Integer.parseInt(roomEntered) < 1 || Integer.parseInt(roomEntered) > noOfRooms)
        {
            displayArea2.setText("Invalid room number");
        }
        else if (list.search(Integer.parseInt(roomEntered)) == null)
        {
            displayArea2.setText("Room number " + roomEntered + " is empty");
        }
        else // ok to process payment
        {
            Payment p = new Payment(monthEntered, Double.parseDouble(amountEntered));
            list.search(Integer.parseInt(roomEntered)).makePayment(p);
            displayArea2.setText("Payment recorded");
        }
    }

    private void listHandler()
    {
        int i;
        String roomEntered = roomField2.getText();
        // check for errors
        if (roomEntered.length() == 0) {
            displayArea2.setText("Room number must be entered");
        }
        else if (Integer.parseInt(roomEntered) < 1 || Integer.parseInt(roomEntered) > noOfRooms)
        {
            displayArea2.setText("Invalid room number");
        }

        else if (list.search(Integer.parseInt(roomEntered)) == null)
        {
            displayArea2.setText("Room number " + Integer.parseInt(roomEntered) + " is empty");
        }

        else // ok to list payments
        {
            Tenant t = list.search(Integer.parseInt(roomEntered));
            PaymentList p = t.getPayments();
            if (t.getPayments().getTotal() == 0)
            {
                displayArea2.setText("No payments made for this tenant");
            }
            else
            {
                /*
                   The NumberFormat class is similar to the DecimalFormat
                   class that we used .
                   The getCurrentInstance method of this class reads the
                   system Values to find out which country we are in,
                   then uses the correct currency symbol
                 */
                NumberFormat nf = NumberFormat.getCurrencyInstance();
                String s;
                displayArea2.setText("Month" + "\t\t" + "Amount" + "\n");
                for (i = 1; i <= p.getTotal(); i++)
                {
                    s = nf.format(p.getPayment(i).getAmount());
                    displayArea2.appendText("" + p.getPayment(i).getMonth() +
                            "\t\t\t" + s + "\n");
                }

                displayArea2.appendText("\n" + "Total paid so far : " +
                        nf.format(p.calculateTotalPaid()));

                monthBox.setValue("");
                amountField.setText("");
            }
        }
    }
    private void searchHandler()
    {
        if( roomField1.getText().isEmpty()){
            displayArea1.setText("Room number has to be entered");
        }


        else {
            int roomNo = Integer.parseInt(roomField1.getText());
            Tenant t;
            t = list.search(roomNo);
            if ( t == null) {
                displayArea1.setText("Tenant not found in the current room");
            }
            else{
                displayArea1.setText(t.getName());
            }
        }
    }


    private void saveAndQuitHandler()
    {
        TenantFileHandler.saveRecords(noOfRooms, list);
        Platform.exit();
    }

    public static void main(String[] args)
    {
        launch(args);
    }
}
