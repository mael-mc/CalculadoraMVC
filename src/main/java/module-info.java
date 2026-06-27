module ec.edu.espoch.calculadoramvc {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.base;

    opens ec.edu.espoch.calculadoramvc.controller.interfaces to javafx.fxml;
    exports ec.edu.espoch.calculadoramvc;
    exports ec.edu.espoch.calculadoramvc.controller.interfaces;
}
