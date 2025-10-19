package bd.edu.seu.flatpro.model;

import bd.edu.seu.flatpro.FlatProApplication;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class Flat {
    protected String flatNo;
    protected String flatKey;
    protected String flatStatus;
    protected String flatDescription;
    protected int flatRent;
    protected String residentName;
    protected int peopleNo;
    protected int dueAmount;
    protected String flatCode;

    public Flat(){

    }


    public Flat(String flatNo,String flatKey, String flatDescription, int flatRent, String flatStatus, String residentName, int peopleNo, int dueAmount, String flatCode) {
        this.flatNo = flatNo;
        this.flatKey = flatKey;
        this.flatStatus = flatStatus;
        this.flatDescription = flatDescription;
        this.flatRent = flatRent;
        this.residentName = residentName;
        this.peopleNo = peopleNo;
        this.dueAmount = dueAmount;
        this.flatCode = flatCode;
    }
    public void scenechange(String name) throws IOException {
        Stage stage = FlatProApplication.stage;
        Parent parent = FXMLLoader.load(getClass().getResource(name));
        Scene scene = new Scene(parent);
        stage.setScene(scene);
        stage.show();
    }

    public String getFlatNo() {
        return flatNo;
    }

    public String getFlatKey() {
        return flatKey;
    }

    public String getFlatStatus() {
        return flatStatus;
    }

    public String getFlatDescription() {
        return flatDescription;
    }

    public int getFlatRent() {
        return flatRent;
    }

    public String getResidentName() {
        return residentName;
    }

    public int getPeopleNo() {
        return peopleNo;
    }

    public int getDueAmount() {
        return dueAmount;
    }

    public void setFlatNo(String flatNo) {
        this.flatNo = flatNo;
    }

    public void setFlatKey(String flatKey) {
        this.flatKey = flatKey;
    }

    public void setFlatStatus(String flatStatus) {
        this.flatStatus = flatStatus;
    }

    public void setFlatDescription(String flatDescription) {
        this.flatDescription = flatDescription;
    }

    public void setFlatRent(int flatRent) {
        this.flatRent = flatRent;
    }

    public void setResidentName(String residentName) {
        this.residentName = residentName;
    }

    public void setPeopleNo(int peopleNo) {
        this.peopleNo = peopleNo;
    }

    public void setDueAmount(int dueAmount) {
        this.dueAmount = dueAmount;
    }

    public String getFlatCode() {
        return flatCode;
    }

    public void setFlatCode(String flatCode) {
        this.flatCode = flatCode;
    }

    public void payment(int pay){
        int due = dueAmount-pay;
         setDueAmount(due);
    }

}
