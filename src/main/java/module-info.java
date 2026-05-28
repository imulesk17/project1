module com.mycompany.fxmlapp {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.mycompany.fxmlapp to javafx.fxml;
    exports com.mycompany.fxmlapp;
}
