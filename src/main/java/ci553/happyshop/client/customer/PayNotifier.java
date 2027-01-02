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

    private static int WIDTH = UIStyle.removeProNotifierWinWidth;
    private static int HEIGHT = UIStyle.removeProNotifierWinHeight;

    private Stage window; //window for PayNotifier
    private Scene scene; // Scene for PayNotifier

    //Create Scene

    private void createScene(){
        Label laTitle = new Label("Please choose your desired pay method: ");
    }

}
