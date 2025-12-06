module org.example.dbconnectivity {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens org.example.dbconnectivity to javafx.fxml;
    exports org.example.dbconnectivity;
}