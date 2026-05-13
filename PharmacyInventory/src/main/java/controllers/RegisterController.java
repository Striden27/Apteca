package controllers;

import dao.UserDAO;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class RegisterController {

    @FXML private TextField loginField;
    @FXML private PasswordField passwordField;
    @FXML private PasswordField confirmPasswordField;
    @FXML private Label messageLabel;

    private UserDAO userDAO = new UserDAO();

    @FXML
    private void handleRegister() {
        String login = loginField.getText().trim();
        String password = passwordField.getText().trim();
        String confirm = confirmPasswordField.getText().trim();

        // Валидация
        if (login.isEmpty() || password.isEmpty() || confirm.isEmpty()) {
            messageLabel.setText("Все поля должны быть заполнены");
            return;
        }

        if (!password.equals(confirm)) {
            messageLabel.setText("Пароли не совпадают");
            return;
        }

        if (password.length() < 8) {
            messageLabel.setText("Пароль должен содержать не менее 8 символов");
            return;
        }

        boolean hasLetter = false;
        boolean hasDigit = false;
        for (char c : password.toCharArray()) {
            if (Character.isLetter(c)) hasLetter = true;
            if (Character.isDigit(c)) hasDigit = true;
        }
        if (!hasLetter || !hasDigit) {
            messageLabel.setText("Пароль должен содержать буквы и цифры");
            return;
        }

        boolean success = userDAO.register(login, password);
        if (success) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Успех");
            alert.setHeaderText(null);
            alert.setContentText("Регистрация прошла успешно! Теперь вы можете войти.");
            alert.showAndWait();

            // Возвращаемся на форму входа
            handleBackToLogin();
        } else {
            messageLabel.setText("Ошибка: логин уже существует или проблема с БД");
        }
    }

    @FXML
    private void handleBackToLogin() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/login.fxml"));
            Parent root = loader.load();
            Stage stage = (Stage) loginField.getScene().getWindow();
            stage.setScene(new Scene(root, 400, 300));
            stage.setTitle("Аптека - Авторизация");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}