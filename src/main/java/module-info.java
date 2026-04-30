module com.pos.java_fx_sample_login {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.pos.java_fx_sample_login to javafx.fxml;
    exports com.pos.java_fx_sample_login;
}