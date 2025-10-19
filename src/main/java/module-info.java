module bd.edu.seu.flatpro {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
            
                            
    opens bd.edu.seu.flatpro to javafx.fxml;
    exports bd.edu.seu.flatpro;
    exports bd.edu.seu.flatpro.model;
    opens bd.edu.seu.flatpro.model to javafx.fxml;
}