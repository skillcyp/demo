module org.example.demo20 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens org.example.demo20 to javafx.fxml;
    exports org.example.demo20;
}