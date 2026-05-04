module org.example.practicagit {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.practicagit to javafx.fxml;
    exports org.example.practicagit;
}