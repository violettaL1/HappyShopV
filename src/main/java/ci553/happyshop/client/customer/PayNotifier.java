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

public class PayNotifier {
    public CustomerView cusView; //tracking the window of cusView

    public static String finalReceipt = "";

    private static int WIDTH = 200;
    private static int HEIGHT = 500;

    private Stage window; //window for PayNotifier
    private Scene scene; // Scene for PayNotifier
    private TextArea taPaymentMsg; // Text area displays receipt and total amount due

    //Create Scene, similar in style to RemoveProductNotifier to keep consistent UI
    private void createScene(){
        Label laTitle = new Label("Your receipt: ");
        laTitle.setStyle(UIStyle.labelTitleStyle);

        Label laConfirmation = new Label("If the following information is correct, proceed to payment:");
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

        Button btnPay = new Button("Pay");
        btnPay.setStyle(UIStyle.buttonStyle);
        btnPay.setOnAction(e -> {
            PlaySound.playClick();
            //display option to either pay cash or card
            //if total under x amount --. only pay cash / display msg saying total too small for card payment
            //u
        });

        Label laChoice = new Label("Please choose your desired payment method: ");
        //laTitle.setStyle();

        //buttons for paying either in cash or cars
        //set to not visible at first
        Button btnCash = new Button("Cash");
        btnCash.setOnAction(e -> {});
        Button btnCard = new Button("Card");
        btnCard.setOnAction(e -> {});

        //label will change depending on the order sum
        Label laNotifier = new Label();
        //laNotifier.setStyle();

        Button btnCancel = new Button("Cancel");
        btnCancel.setStyle(UIStyle.redFillBtnStyle);
        btnCancel.setOnAction(e -> {
            //goes back to cart
            PlaySound.playClick();
            window.close();
        });

        // HBox: payment confirmation label + buttons
        HBox hbCustomerAction = new HBox(20, laConfirmation, btnCancel, btnPay);
        hbCustomerAction.setAlignment(Pos.CENTER);

        GridPane pane = new GridPane();
        pane.setHgap(5);
        pane.setVgap(5);

        pane.add(laTitle, 0, 0);
        pane.add(taPaymentMsg, 0, 1);
        pane.add(hbCustomerAction, 0, 2);
        //pane.setStyle();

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

        //get bounds of betterCustomer window which triggers the ProductRemovalNotifier
        // so that we can put the ProductRemovalNotifier at a suitable position
        //WindowBounds bounds = cusView.getWindowBounds();
        //window.setX(bounds.x + bounds.width -WIDTH -10); // Position to the right of warehouse window
        //window.setY(bounds.y + bounds.height / 2 + 40);
        window.show();
    }

    //displays receipt in text area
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
            createWindow();
        }
    }
}
