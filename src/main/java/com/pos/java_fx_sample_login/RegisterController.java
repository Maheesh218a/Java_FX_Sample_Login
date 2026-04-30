package com.pos.java_fx_sample_login;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class RegisterController {

    @FXML private TextField     nameField;
    @FXML private TextField     emailField;
    @FXML private TextField     mobileField;
    @FXML private PasswordField passwordField;
    @FXML private PasswordField confirmPasswordField;
    @FXML private ComboBox<String> genderCombo;

    @FXML private Label nameError;
    @FXML private Label emailError;
    @FXML private Label mobileError;
    @FXML private Label passwordError;
    @FXML private Label confirmPasswordError;
    @FXML private Label genderError;
    @FXML private Label successMessage;

    @FXML
    public void initialize() {
        genderCombo.getItems().addAll("Male", "Female", "Other", "Prefer not to say");
    }

    @FXML
    private void handleRegister() {
        clearErrors();

        String name            = nameField.getText().trim();
        String email           = emailField.getText().trim();
        String mobile          = mobileField.getText().trim();
        String password        = passwordField.getText().trim();
        String confirmPassword = confirmPasswordField.getText().trim();
        String gender          = genderCombo.getValue();
        boolean valid          = true;

        if (name.isEmpty()) {
            showError(nameError, "Full name is required.");
            valid = false;
        } else if (!name.matches("^[a-zA-Z ]{3,50}$")) {
            showError(nameError, "Name must be 3–50 letters only (no numbers/symbols).");
            valid = false;
        }

        if (email.isEmpty()) {
            showError(emailError, "Email is required.");
            valid = false;
        } else if (!isValidEmail(email)) {
            showError(emailError, "Enter a valid email address.");
            valid = false;
        }

        if (mobile.isEmpty()) {
            showError(mobileError, "Mobile number is required.");
            valid = false;
        } else if (!isValidMobile(mobile)) {
            showError(mobileError, "Enter a valid mobile number (e.g. 0771234567).");
            valid = false;
        }

        if (gender == null) {
            showError(genderError, "Please select a gender.");
            valid = false;
        }

        if (password.isEmpty()) {
            showError(passwordError, "Password is required.");
            valid = false;
        } else if (password.length() < 8) {
            showError(passwordError, "Password must be at least 8 characters.");
            valid = false;
        } else if (!password.matches(".*[A-Z].*")) {
            showError(passwordError, "Must contain at least one uppercase letter.");
            valid = false;
        } else if (!password.matches(".*[0-9].*")) {
            showError(passwordError, "Must contain at least one digit.");
            valid = false;
        } else if (!password.matches(".*[!@#$%^&*()_+\\-=\\[\\]{};':\"\\\\|,.<>/?].*")) {
            showError(passwordError, "Must contain at least one special character.");
            valid = false;
        }

        if (confirmPassword.isEmpty()) {
            showError(confirmPasswordError, "Please confirm your password.");
            valid = false;
        } else if (!confirmPassword.equals(password)) {
            showError(confirmPasswordError, "Passwords do not match.");
            valid = false;
        }

        if (valid) {
            successMessage.setText("Registration successful!");
            successMessage.setVisible(true);
            successMessage.setManaged(true);
            clearForm();
        }
    }

    @FXML
    private void handleGoToLogin() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/Login.fxml"));
            Parent root = loader.load();
            Scene scene = new Scene(root, 900, 600);
            scene.getStylesheets().add(
                    getClass().getResource("/css/style.css").toExternalForm()
            );
            Stage stage = (Stage) nameField.getScene().getWindow();
            stage.setResizable(false);
            stage.setScene(scene);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ─── Helpers ───────────────────────────────────────────────────────────
    private void showError(Label label, String msg) {
        label.setText(msg);
        label.setVisible(true);
        label.setManaged(true);
    }

    private void clearErrors() {
        for (Label l : new Label[]{nameError, emailError, mobileError,
                passwordError, confirmPasswordError, genderError}) {
            l.setVisible(false);
            l.setManaged(false);
        }
        successMessage.setVisible(false);
        successMessage.setManaged(false);
    }

    private void clearForm() {
        nameField.clear();
        emailField.clear();
        mobileField.clear();
        passwordField.clear();
        confirmPasswordField.clear();
        genderCombo.setValue(null);
    }

    private boolean isValidEmail(String email) {
        return email.matches("^[\\w.+\\-]+@[a-zA-Z0-9.\\-]+\\.[a-zA-Z]{2,}$");
    }

    private boolean isValidMobile(String mobile) {
        return mobile.matches("^(\\+\\d{1,3})?[0-9]{9,15}$");
    }
}