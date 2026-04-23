module com.example.prg_fx_lights_hra {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.prg_fx_lights_hra to javafx.fxml;
    exports com.example.prg_fx_lights_hra;
}