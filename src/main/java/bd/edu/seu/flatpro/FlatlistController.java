package bd.edu.seu.flatpro;

import bd.edu.seu.flatpro.model.Flat;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FlatlistController {
    @FXML
    public TextField flatnoField, keyField, descField, rentField, nameField, pplField, dueField;
    @FXML
    public CheckBox statusBox;

    @FXML
    public TableView<Flat> flatTable;
    @FXML TableColumn<Flat, String> flatnoColumn;
    @FXML TableColumn<Flat, String> keyColumn;
    @FXML TableColumn<Flat, String> descripColumn;
    @FXML TableColumn<Flat, Integer> rentColumn;
    @FXML TableColumn<Flat, String> statusColumn;
    @FXML TableColumn<Flat, String> nameColumn;
    @FXML TableColumn<Flat, Integer> peopleColumn;
    @FXML TableColumn<Flat, Integer> dueColumn;
    @FXML TableColumn<Flat, String> codeColumn;

    @FXML public Label flatId;
    @FXML public Label ownerName;


    List<Flat> flatList = new ArrayList<>();
    ObservableList<Flat> flats = FXCollections.observableArrayList(flatList);

    @FXML
    public void initialize(){
        flatId.setText(LandlordLoginController.building.getOwnerId());
        ownerName.setText(LandlordLoginController.building.getOwnerName());

        flatnoColumn.setCellValueFactory(new PropertyValueFactory<Flat, String>("flatNo"));
        keyColumn.setCellValueFactory(new PropertyValueFactory<Flat, String>("flatKey"));
        descripColumn.setCellValueFactory(new PropertyValueFactory<Flat, String>("flatDescription"));
        rentColumn.setCellValueFactory(new PropertyValueFactory<Flat, Integer>("flatRent"));
        statusColumn.setCellValueFactory(new PropertyValueFactory<Flat, String>("flatStatus"));
        nameColumn.setCellValueFactory(new PropertyValueFactory<Flat, String >("residentName"));
        peopleColumn.setCellValueFactory(new PropertyValueFactory<Flat, Integer>("peopleNo"));
        dueColumn.setCellValueFactory(new PropertyValueFactory<Flat, Integer>("dueAmount"));
        codeColumn.setCellValueFactory(new PropertyValueFactory<Flat, String>("flatCode"));

        flatTable.setItems(flats);
        readDatabase();
    }

    @FXML
    public void addAction(ActionEvent actionEvent){
         String flatNo = flatnoField.getText();
         String flatKey = keyField.getText();
         String flatStatus;
         if(statusBox.isSelected()) flatStatus = "Occupied";
         else flatStatus = "Empty";
         String flatDescription = descField.getText();
         int flatRent = Integer.parseInt(rentField.getText());
         String residentName = nameField.getText();
         int peopleNo;
            if(flatStatus.equals("Empty")) peopleNo = 0;
            else peopleNo = Integer.parseInt(pplField.getText());
         int dueAmount;
            if(flatStatus.equals("Empty")) dueAmount = 0;
            else dueAmount = Integer.parseInt(dueField.getText());
        int min = 100000;
        int max = 999999;
        int gg = (int) (Math.random() * (max - min + 1) + min);
        String flatCode = gg + "";
        String id = LandlordLoginController.building.getOwnerId();

         Flat flat = new Flat(flatNo, flatKey, flatDescription, flatRent, flatStatus, residentName, peopleNo, dueAmount, flatCode);
         try {
             String insertQuery = "INSERT INTO flatlist VALUES('" + id + "', '" + flatNo + "', '" + flatKey + "', '" + flatDescription
                                    + "', " + flatRent + ", '" + flatStatus + "', '" + residentName + "', "
                                    + peopleNo + ", " + dueAmount + ", '" + flatCode + "');";
             Connection connection = SingletonConnection.getConnection();
             Statement statement = connection.createStatement();
             statement.execute(insertQuery);
             flats.add(flat);
             flatList.add(flat);
         } catch (SQLException exception){
             System.err.println("Failed to connect database");
         }
         flatnoField.clear(); keyField.clear(); descField.clear(); rentField.clear(); nameField.clear(); pplField.clear(); dueField.clear();
         statusBox.setSelected(false);
    }

    @FXML
    public void mouseClickAction(){
        int selectIndex = flatTable.getSelectionModel().getSelectedIndex();

        String flatNo = flatnoColumn.getCellData(selectIndex);
        String flatKey = keyColumn.getCellData(selectIndex);
        String flatStatus = statusColumn.getCellData(selectIndex);
        String flatDescription = descripColumn.getCellData(selectIndex);
        int flatRent = rentColumn.getCellData(selectIndex);
        String residentName = nameColumn.getCellData(selectIndex);
        int peopleNo = peopleColumn.getCellData(selectIndex);
        int dueAmount = dueColumn.getCellData(selectIndex);

        flatnoField.setText(flatNo);
        keyField.setText(flatKey);
        descField.setText(flatDescription);
        rentField.setText(flatRent + "");
        if(flatStatus.equals("Empty")) statusBox.setSelected(false);
        else statusBox.setSelected(true);
        nameField.setText(residentName);
        pplField.setText(peopleNo + "");
        dueField.setText(dueAmount + "");
    }

    @FXML
    public void editAction(ActionEvent actionEvent){
        int selectIndex = flatTable.getSelectionModel().getSelectedIndex();

        String flatNo = flatnoField.getText();
        String flatKey = keyField.getText();
        String flatStatus;
        if(statusBox.isSelected()) flatStatus = "Occupied";
        else flatStatus = "Empty";
        String flatDescription = descField.getText();
        int flatRent = Integer.parseInt(rentField.getText());
        String residentName;
        if(flatStatus.equals("Empty")) residentName = "";
        else residentName = nameField.getText();
        int peopleNo;
        if(flatStatus.equals("Empty")) peopleNo = 0;
        else peopleNo = Integer.parseInt(pplField.getText());
        int dueAmount;
        if(flatStatus.equals("Empty")) dueAmount = 0;
        else dueAmount = Integer.parseInt(dueField.getText());
        String flatcode = codeColumn.getCellData(selectIndex);

        try {
            String deleteQuery = "UPDATE flatlist SET flatno = ?, flatKey = ?, flatDescription = ?, flatRent = ?, flatStatus = ?, "
            + "residentName = ?, peopleNo = ?, dueAmount = ? where flatcode = ?";
            Connection connection = SingletonConnection.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(deleteQuery);
            preparedStatement.setString(1, flatNo);
            preparedStatement.setString(2, flatKey);
            preparedStatement.setString(3, flatDescription);
            preparedStatement.setInt(4, flatRent);
            preparedStatement.setString(5, flatStatus);
            preparedStatement.setString(6, residentName);
            preparedStatement.setInt(7, peopleNo);
            preparedStatement.setInt(8, dueAmount);
            preparedStatement.setString(9, flatcode);
            preparedStatement.execute();
            readDatabase();
        }catch (SQLException exception){
            System.err.println("Failed to connect database");
        }
        flatnoField.clear(); keyField.clear(); descField.clear(); rentField.clear(); nameField.clear(); pplField.clear(); dueField.clear();
        statusBox.setSelected(false);
    }

    @FXML
    public void readDatabase() {
        String id = LandlordLoginController.building.getOwnerName();
        flats.clear();
        try {
            String query = "SELECT flatlist.flatno, flatlist.flatkey, flatlist.flatdescription, flatlist.flatrent, flatlist.flatstatus, flatlist.residentname, flatlist.peopleno, flatlist.dueamount, flatlist.flatcode FROM flatlist Left JOIN buildinglist ON flatlist.buildingid=buildinglist.id WHERE buildinglist.ownername='" + id +"';";
            Connection connection = SingletonConnection.getConnection();
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(query);

            while (resultSet.next()){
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
                if(flatRent == 0) flats.clear();
                else flats.add(flat);
            }
        }catch (SQLException ex){
            System.err.println("failed to connect");
        }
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
