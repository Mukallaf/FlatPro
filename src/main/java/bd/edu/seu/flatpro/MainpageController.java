package bd.edu.seu.flatpro;

import bd.edu.seu.flatpro.model.Flat;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class MainpageController {
    @FXML
    public void onLandlordButtonClick() throws IOException {
        scenechange("landlord-login.fxml");
    }

    public   void scenechange(String name) throws IOException {
        Stage stage = FlatProApplication.stage;
        Parent parent = FXMLLoader.load(getClass().getResource(name));
        Scene scene = new Scene(parent);
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    public void onResidentButtonClick() throws IOException {
        scenechange("resident-login.fxml");
    }
    @FXML
    public void registerBuilding() throws IOException {
        scenechange("buildingregister-view.fxml");
    }
}
