package controllers;

import dao.UserDAO;
import models.User;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class LoginController {

    @FXML private TextField loginField;
    @FXML private PasswordField passwordField;
    @FXML private Label messageLabel;

    private UserDAO userDAO = new UserDAO();

    @FXML
    private void handleLogin() {
        String login = loginField.getText().trim();
        String pass = passwordField.getText().trim();
        if (login.isEmpty() || pass.isEmpty()) {
            messageLabel.setText("Заполните все поля");
            return;
        }
        User user = userDAO.authenticate(login, pass);
        if (user != null) {
            openMainWindow(user);
        } else {
            messageLabel.setText("Неверный логин или пароль");
        }
    }

    private void openMainWindow(User user) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/main.fxml"));
            Parent root = loader.load();
            MainController mainController = loader.getController();
            mainController.initData(user);

            Stage stage = (Stage) loginField.getScene().getWindow();
            stage.setScene(new Scene(root, 800, 600));
            stage.setTitle("Управление запасами - " + user.getLogin());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void handleRegister() {
        try {
            // Загружаем форму регистрации в текущее окно
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/register.fxml"));
            Parent root = loader.load();
            Stage stage = (Stage) loginField.getScene().getWindow();
            stage.setScene(new Scene(root, 400, 350));
            stage.setTitle("Регистрация");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}