module com.aron.economicsim.economicsimulation {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.aron.economicsim.economicsimulation to javafx.fxml;
    exports com.aron.economicsim.economicsimulation;
}