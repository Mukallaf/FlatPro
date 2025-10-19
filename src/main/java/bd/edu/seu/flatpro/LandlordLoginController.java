package bd.edu.seu.flatpro;

import bd.edu.seu.flatpro.model.Building;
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
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class LandlordLoginController {

    @FXML
    public TextField loginnameField, idField;
    @FXML
    public PasswordField loginpassField;
    @FXML
    public Label loginLabel;

    List<Building> buildings = new ArrayList<>();
    static Building building = new Building();

    @FXML
    public void loginAction() throws IOException {
        readdatabase();
        String name = loginnameField.getText();
        String pass = loginpassField.getText();
        String id = idField.getText();
        boolean k = false;
        for (Building bu:buildings) {
            if(name.equals(bu.getOwnerName()) && pass.equals(bu.getPassword())){
                building.setOwnerId(bu.getOwnerId());
                building.setOwnerName(bu.getOwnerName());
                building.setPassword(bu.getPassword());
                k = true;
                break;
            }
        }
        if (k){
            Stage stage = FlatProApplication.stage;
            Parent parent = FXMLLoader.load(getClass().getResource("flatlist-view.fxml"));
            Scene scene = new Scene(parent);
            stage.setScene(scene);
            stage.show();
        }else {
            loginLabel.setText("Wrong input");
            loginnameField.clear();
            loginpassField.clear();
        }
    }
    @FXML
    public void readdatabase(){
        try {
            String query = "SELECT * FROM buildinglist";
            Connection connection = SingletonConnection.getConnection();
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(query);
            while (resultSet.next()){
                String id = resultSet.getString("id");
                String ownername = resultSet.getString("ownername");
                String password = resultSet.getString("password");
                Building bd = new Building(id, ownername, password);
                buildings.add(bd);
            }
        } catch (SQLException e){
            System.err.println("Failed to connect database");
        }

    }

}
