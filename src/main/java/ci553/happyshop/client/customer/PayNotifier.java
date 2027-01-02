package ci553.happyshop.client.customer;


import ci553.happyshop.utility.PlaySound;
import ci553.happyshop.utility.UIStyle;
import ci553.happyshop.utility.WindowBounds;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

import javax.swing.*;

public class PayNotifier {
    public CustomerView cusView; //tracking the window of cusView

    public static String finalReceipt = "";
    private static double finalPrice;

    private static int WIDTH = 300;
    private static int HEIGHT = 500;

    private Stage window; //window for PayNotifier
    private Scene scene; // Scene for PayNotifier
    private TextArea taPaymentMsg; // Text area displays receipt and total amount due

    //Create Scene, similar in style to RemoveProductNotifier to keep consistent UI
    private void createScene(){
        Label laTitle = new Label("Receipt");
        laTitle.setAlignment(Pos.TOP_CENTER);
        laTitle.setStyle(UIStyle.labelTitleStyle);

        Label laConfirmation = new Label("Your order total is: "); //INSERT ORDER TOTAL
        laConfirmation.setStyle(UIStyle.smallTextFieldStyle);

        //text area that displays the receipt
        taPaymentMsg = new TextArea();
        taPaymentMsg.setEditable(false);
        taPaymentMsg.setWrapText(true);
        taPaymentMsg.setPrefSize(WIDTH/2, HEIGHT-50);
        //taPaymentMsg.setStyle(UIStyle.alertContentTextAreaStyle);

        //receipt itself
        //pull receiptContentsText from CustomerModel
        Label laReceipt = new Label(finalReceipt);
        laReceipt.setWrapText(true);
        laReceipt.setStyle(UIStyle.alertContentUserActionStyle);

        //buttons for paying either in cash or card
        //set to not visible at first
        Button btnCash = new Button("Cash");
        btnCash.setStyle(UIStyle.buttonStyle);
        btnCash.setVisible(false);
        btnCash.setOnAction(e -> {
            //displays thank you message and that it went through?
            PlaySound.playSuccess();
        });

        Button btnCard = new Button("Card");
        btnCard.setStyle(UIStyle.buttonStyle);
        btnCard.setVisible(false);
        btnCard.setOnAction(e -> {
            //displays message about paying at collection
            // + thank you message
            PlaySound.playSuccess();
        });

        //label will change depending on the order sum
        Label laNotifier = new Label("Please choose your desired payment method: ");
        laNotifier.setVisible(false);
        laNotifier.setStyle(UIStyle.smallRedText);

        Button btnCancel = new Button("Cancel");
        btnCancel.setStyle(UIStyle.redFillBtnStyle);
        btnCancel.setOnAction(e -> {
            //goes back to cart
            PlaySound.playClick();
            window.close();
        });

        Button btnPay = new Button("Proceed to Payment");
        btnPay.setStyle(UIStyle.buttonStyle);
        btnPay.setOnAction(e -> {
            PlaySound.playClick();
            //display option to either pay cash or card
            //if total under x amount --. only pay cash / display msg saying total too small for card payment
            //u
            //REVEAL OTHER BUTTONS AND GREY THEM OUT IF ORDER TOTAL IS BELOW X
        });

        // HBox: payment confirmation label + buttons
        HBox hbCustomerAction = new HBox(20, btnCancel, btnPay);
        hbCustomerAction.setAlignment(Pos.CENTER_LEFT);

        HBox hbCustomerAction2 = new HBox(20, btnCash, btnCard);
        hbCustomerAction.setAlignment(Pos.CENTER);

        GridPane pane = new GridPane();
        pane.setHgap(5);
        pane.setVgap(5);

        pane.add(laTitle, 0, 0);
        pane.add(taPaymentMsg, 0, 1);
        pane.add(laConfirmation, 0, 2);
        pane.add(laNotifier,0, 3);
        pane.add(hbCustomerAction, 0, 4);
        pane.add(hbCustomerAction2, 0, 5);
        pane.setStyle(UIStyle.rootStyleYellow);

        scene = new Scene(pane, WIDTH, HEIGHT);
    }

    //creates the window
    private void createWindow() {
        if (scene == null) {
            createScene();  //create scene if not exists
        }

        window = new Stage();
        window.initModality(Modality.NONE); //Optional: explicitly set as non-blocking, though this is the default
        window.setTitle("🛒Payment Notifier");
        window.setScene(scene);
        window.setResizable(false);

        //get bounds of betterCustomer window which triggers the ProductRemovalNotifier
        // so that we can put the ProductRemovalNotifier at a suitable position
        //WindowBounds bounds = cusView.getWindowBounds();
        //window.setX(bounds.x + bounds.width -WIDTH -10); // Position to the right of warehouse window
        //window.setY(bounds.y + bounds.height / 2 + 40);
        window.show();
    }

    //shows window
    public void showReceipt(String finalReceipt) {
        if (window ==null ||!window.isShowing() ) {
            createWindow(); // create window if not exists
        }

        taPaymentMsg.setText(finalReceipt); // Update the error message
        window.toFront(); // Bring the window to the front if it's already open
    }

    //close window
    public void closePaymentNotifier(){
        if (window != null && window.isShowing()){
            window.close();
        }
    }
}
