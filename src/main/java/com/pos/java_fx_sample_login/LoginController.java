package com.pos.java_fx_sample_login;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class LoginController {

    // ─── Hardcoded credentials ─────────────────────────────────────────────
    private static final String VALID_EMAIL    = "admin@test.com";
    private static final String VALID_PASSWORD = "Admin@1234";

    // ─── FXML fields ───────────────────────────────────────────────────────
    @FXML private TextField     emailField;
    @FXML private PasswordField passwordField;
    @FXML private Label         emailError;
    @FXML private Label         passwordError;
    @FXML private Label         loginError;

    @FXML
    private void handleLogin() {
        clearErrors();

        String email    = emailField.getText().trim();
        String password = passwordField.getText().trim();
        boolean valid   = true;

        if (email.isEmpty()) {
            showError(emailError, "Email is required.");
            valid = false;
        } else if (!isValidEmail(email)) {
            showError(emailError, "Enter a valid email address.");
            valid = false;
        }

        if (password.isEmpty()) {
            showError(passwordError, "Password is required.");
            valid = false;
        } else if (password.length() < 6) {
            showError(passwordError, "Password must be at least 6 characters.");
            valid = false;
        }

        if (!valid) return;

        if (email.equals(VALID_EMAIL) && password.equals(VALID_PASSWORD)) {
            navigate("/fxml/Dashboard.fxml", emailField, 1100, 680, true);
        } else {
            showError(loginError, "Invalid email or password.");
        }
    }

    @FXML
    private void handleGoToRegister() {
        navigate("/fxml/Register.fxml", emailField, 900, 620, false);
    }

    // ─── Helpers ───────────────────────────────────────────────────────────
    private void navigate(String fxmlPath, javafx.scene.Node source,
                          int w, int h, boolean resizable) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));
            Parent root = loader.load();
            Scene scene = new Scene(root, w, h);
            scene.getStylesheets().add(
                    getClass().getResource("/css/style.css").toExternalForm()
            );
            Stage stage = (Stage) source.getScene().getWindow();
            stage.setResizable(resizable);
            stage.setScene(scene);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void showError(Label label, String msg) {
        label.setText(msg);
        label.setVisible(true);
        label.setManaged(true);
    }

    private void clearErrors() {
        for (Label l : new Label[]{emailError, passwordError, loginError}) {
            l.setVisible(false);
            l.setManaged(false);
        }
    }

    private boolean isValidEmail(String email) {
        return email.matches("^[\\w.+\\-]+@[a-zA-Z0-9.\\-]+\\.[a-zA-Z]{2,}$");
    }
}