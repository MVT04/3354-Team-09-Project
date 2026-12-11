module team09.p3 {
    requires javafx.controls;
    requires javafx.fxml;

    //requires org.controlsfx.controls;

    opens team09.p3 to javafx.fxml;
    exports team09.p3;
}