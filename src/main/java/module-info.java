module com.e1ide {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;
    requires java.sql;
    requires com.google.gson;
//    requires com.e1ide;
//    requires com.e1ide;

    opens com.e1ide to com.google.gson, javafx.fxml;
    exports com.e1ide;
}