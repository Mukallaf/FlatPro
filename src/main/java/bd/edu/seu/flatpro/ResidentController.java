package bd.edu.seu.flatpro;

import bd.edu.seu.flatpro.model.Flat;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class ResidentController {
    @FXML
    public Label flatField;
    @FXML public Label nameField;
    @FXML public Label descField;
    @FXML public Label rentField;
    @FXML public Label pplField;
    @FXML public Label dueField;
    @FXML public Label idField;

    @FXML
    public void initialize(){
        idField.setText(ResidentLoginController.BID);
        nameField.setText(ResidentLoginController.ff.getResidentName());
        flatField.setText(ResidentLoginController.ff.getFlatNo());
        descField.setText(ResidentLoginController.ff.getFlatDescription());
        rentField.setText(ResidentLoginController.ff.getFlatRent() + "");
        pplField.setText(ResidentLoginController.ff.getPeopleNo() + "");
        dueField.setText(ResidentLoginController.ff.getDueAmount() + "");
    }

    @FXML
    public void changeAction() throws IOException {
        Stage stage = FlatProApplication.stage;
        Parent parent = FXMLLoader.load(getClass().getResource("changing-view.fxml"));
        Scene scene = new Scene(parent);
        stage.setScene(scene);
        stage.show();
    }
    @FXML
    public void payAction() throws IOException {
        Stage stage = FlatProApplication.stage;
        Parent parent = FXMLLoader.load(getClass().getResource("payment-view.fxml"));
        Scene scene = new Scene(parent);
        stage.setScene(scene);
        stage.show();
    }
    @FXML
    public void logoutAction() throws IOException {
        Stage stage = FlatProApplication.stage;
        Parent parent = FXMLLoader.load(getClass().getResource("mainpage-view.fxml"));
        Scene scene = new Scene(parent);
        stage.setScene(scene);
        stage.show();
    }

}
