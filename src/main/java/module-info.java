module com.example.productivitybuddy {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.productivitybuddy to javafx.fxml;
    exports com.example.productivitybuddy;
    exports com.example.productivitybuddy.controllers;
    opens com.example.productivitybuddy.controllers to javafx.fxml;
}