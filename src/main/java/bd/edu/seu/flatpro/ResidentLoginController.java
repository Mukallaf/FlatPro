package bd.edu.seu.flatpro;

import bd.edu.seu.flatpro.model.Flat;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ChoiceBox;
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
import java.util.function.Consumer;

public class ResidentLoginController {

    @FXML
    public TextField findField;
    @FXML
    public ChoiceBox<String> flatnoBox;
    @FXML
    public PasswordField passField;
    @FXML public Label failBox;

    List<Flat> flats = new ArrayList<>();

    static Flat ff = new Flat();

    static String BID;


    @FXML
    public void initialize(){
        flatnoBox.setValue("Choose Flat no.");
    }
    @FXML
    public void findAction() {
        flats.clear();
        flatnoBox.getItems().clear();
        String find = findField.getText();
        flatnoBox.setValue("Choose Flat no.");
        try {
//            String query = "SELECT flatlist.flatno, flatlist.flatkey, flatlist.flatdescription, flatlist.flatrent, flatlist.flatstatus, flatlist.residentname, flatlist.peopleno, flatlist.dueamount, flatlist.flatcode FROM flatlist LEFT JOIN buildinglist ON flatlist.buildingid=buildinglist.id WHERE buildinglist.id='" + find + "';";
            String query = "SELECT * FROM flatlist WHERE buildingid='" + find + "';";
            Connection connection = SingletonConnection.getConnection();
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(query);
            while (resultSet.next()) {
                String flatNo = resultSet.getString("flatno");
                String flatKey = resultSet.getString("flatkey");
                String flatStatus = resultSet.getString("flatstatus");
                String flatDescription = resultSet.getString("flatdescription");
                int flatRent = resultSet.getInt("flatrent");
                String residentName = resultSet.getString("residentname");
                int peopleNo = resultSet.getInt("peopleno");
                int dueAmount = resultSet.getInt("dueamount");
                String flatCode = resultSet.getString("flatcode");

                Flat flat = new Flat(flatNo, flatKey, flatDescription, flatRent, flatStatus, residentName, peopleNo, dueAmount, flatCode);
                flats.add(flat);
                flatnoBox.getItems().add(flat.getFlatNo());
            }

        } catch (SQLException e){
            System.err.println("Failed to connect database");
        }
    }

//    @FXML
//    public void readdatabase(){
//        try {
//            String query = "SELECT flatlist.flatno, flatlist.flatkey, flatlist.flatdescription, flatlist.flatrent, flatlist.flatstatus, flatlist.residentname, flatlist.peopleno, flatlist.dueamount, flatlist.flatcode FROM flatlist RIGHT JOIN buildinglist ON flatlist.buildingid=buildinglist.id WHERE buildinglist.id='\" + id +\"';";
//            Connection connection = SingletonConnection.getConnection();
//            Statement statement = connection.createStatement();
//            ResultSet resultSet = statement.executeQuery(query);
//            while (resultSet.next()){
//                String flatNo = resultSet.getString("flatno");
//                String flatKey = resultSet.getString("flatkey");
//                String flatStatus = resultSet.getString("flatstatus");
//                String flatDescription = resultSet.getString("flatdescription");
//                int flatRent = resultSet.getInt("flatrent");
//                String residentName = resultSet.getString("residentname");
//                int peopleNo = resultSet.getInt("peopleno");
//                int dueAmount = resultSet.getInt("dueamount");
//                String flatCode = resultSet.getString("flatcode");
//
//                Flat flat = new Flat(flatNo, flatKey, flatDescription, flatRent, flatStatus, residentName, peopleNo, dueAmount, flatCode);
//                flats.add(flat);
//                flatnoBox.getItems().add(flat.getFlatNo());
//            }
//        }catch (SQLException ex){
//            System.err.println("failed to connect");
//        }
//    }

    @FXML
    public void loginAction() throws IOException {
        BID = findField.getText();
        boolean k = false;
        for (Flat flat:flats) {
            if(flatnoBox.getValue().equals(flat.getFlatNo()) && passField.getText().equals(flat.getFlatKey())){
                k = true;
                ff.setFlatNo(flat.getFlatNo());
                ff.setResidentName(flat.getResidentName());
                ff.setFlatKey(flat.getFlatKey());
                ff.setFlatDescription(flat.getFlatDescription());
                ff.setFlatRent(flat.getFlatRent());
                ff.setPeopleNo(flat.getPeopleNo());
                ff.setDueAmount(flat.getDueAmount());
                break;

            }else {
                k = false;
            }
        }
        if (!k) {
            failBox.setText("Login failed");
            passField.clear();
        } else {
            Stage stage = FlatProApplication.stage;
            Parent parent = FXMLLoader.load(getClass().getResource("residentdetails-view.fxml"));
            Scene scene = new Scene(parent);
            stage.setScene(scene);
            stage.show();
        }
    }
}
