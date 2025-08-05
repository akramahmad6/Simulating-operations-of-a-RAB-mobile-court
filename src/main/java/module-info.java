module com.example.simulatingoperationsofarabmobilecourt {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.simulatingoperationsofarabmobilecourt to javafx.fxml;
    exports com.example.simulatingoperationsofarabmobilecourt;
}