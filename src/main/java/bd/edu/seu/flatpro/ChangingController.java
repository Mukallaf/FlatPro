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

public class ChangingController extends ResidentController{
    @FXML
    public TextField newnameField;

    @FXML
    public Label nameId;
    @FXML
    public Label nameConfimf;
    @FXML
    public Label keyConfirm;

    @FXML
    public PasswordField oldkeyField;
    @FXML
    public PasswordField newkeyField;
    @FXML
    public PasswordField confirmField;

    @FXML
    public void initialize(){
        nameId.setText(ResidentLoginController.ff.getResidentName());
    }

    @FXML
    public void changenameAction(){
        String name = newnameField.getText();
        nameId.setText(name);
        ResidentLoginController.ff.setResidentName(name);
        String flat = ResidentLoginController.ff.getFlatNo();
        try {
            String query = "UPDATE flatlist SET residentname='" + name + "' WHERE flatno='" + flat + "';";
            Connection connection = SingletonConnection.getConnection();
            Statement statement = connection.createStatement();
            statement.execute(query);
        }catch (SQLException e){
            System.err.println("Failed to connect database");
        }
        newnameField.clear();
        nameConfimf.setText("Name saved");
    }
    @FXML
    public void changeKeyAction(){
        String oldkey = oldkeyField.getText();
        String newkey = newkeyField.getText();
        String confirm = confirmField.getText();
        String key = ResidentLoginController.ff.getFlatKey();
        String flat = ResidentLoginController.ff.getFlatNo();

        if(oldkey.equals(key) && newkey.equals(confirm)){
            ResidentLoginController.ff.setFlatKey(confirm);
            try {
                String query = "UPDATE flatlist SET flatkey='" + confirm + "' WHERE flatno='" + flat + "';";
                Connection connection = SingletonConnection.getConnection();
                Statement statement = connection.createStatement();
                statement.execute(query);
            }catch (SQLException e){
                System.err.println("Failed to connect database");
            }
            keyConfirm.setText("Key saved");
        } else {
            keyConfirm.setText("wrong key");
        }
        oldkeyField.clear();
        newkeyField.clear();
        confirmField.clear();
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
