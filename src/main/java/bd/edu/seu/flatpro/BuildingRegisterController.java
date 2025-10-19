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

public class BuildingRegisterController {

    @FXML
    public TextField nameField;
    @FXML
    public PasswordField passField;
    @FXML
    public TextField idField;
    @FXML
    public Label successLabel;

    @FXML
    public void generateAction(){
        int min = 100000;
        int max = 999999;
        int gg = (int) (Math.random() * (max - min + 1) + min);
        idField.setText(gg + "");
    }
    @FXML
    public void registerAction(){
        String name = nameField.getText();
        String pass = passField.getText();
        String id = idField.getText();
        try {
            String query = "INSERT INTO buildinglist VALUES('" + id + "', '" + name + "', '" + pass + "');";
            Connection connection = SingletonConnection.getConnection();
            Statement statement = connection.createStatement();
            statement.execute(query);
        } catch (SQLException e){
            System.err.println("Failed to connect database");
        }
        successLabel.setText("Registration Success");
        nameField.clear();
        passField.clear();
        idField.clear();
    }
    @FXML
    public void backAction() throws IOException {
        Stage stage = FlatProApplication.stage;
        Parent parent = FXMLLoader.load(getClass().getResource("mainpage-view.fxml"));
        Scene scene = new Scene(parent);
        stage.setScene(scene);
        stage.show();
    }

}
