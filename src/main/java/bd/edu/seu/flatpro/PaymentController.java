package bd.edu.seu.flatpro;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class PaymentController extends ResidentController{
    @FXML
    public TextField amountField;
    @FXML
    public PasswordField flatkeyField;
    @FXML
    public Label damField;
    @FXML
    public Label payConfirm;

    @FXML
    public void initialize(){

        damField.setText(ResidentLoginController.ff.getDueAmount() + "");
    }

    @FXML
    public void proceedAction(){
        int pay = Integer.parseInt(amountField.getText());
        String key = flatkeyField.getText();
        if(ResidentLoginController.ff.getFlatKey().equals(key)){
            ResidentLoginController.ff.payment(pay);
            damField.setText(ResidentLoginController.ff.getDueAmount() + "");
            int due = ResidentLoginController.ff.getDueAmount();
            String flat = ResidentLoginController.ff.getFlatNo();
            try {
                String query = "UPDATE flatlist SET dueamount=" + due + " WHERE flatno='" + flat + "';";
                Connection connection = SingletonConnection.getConnection();
                Statement statement = connection.createStatement();
                statement.execute(query);
            }catch (SQLException exception){
                System.err.println("Failed to connect database");
            }
            payConfirm.setText("Payment success");
            amountField.clear();
            flatkeyField.clear();
        }else {
            payConfirm.setText("Payment failed");
            flatkeyField.clear();
        }

    }
    @FXML
    public void backAction() throws IOException {
        Stage stage = FlatProApplication.stage;
        Parent parent = FXMLLoader.load(getClass().getResource("residentdetails-view.fxml"));
        Scene scene = new Scene(parent);
        stage.setScene(scene);
        stage.show();
    }

}
