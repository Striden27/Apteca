package controllers;

import dao.IncomingDAO;
import dao.ProductDAO;
import models.Product;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;

import java.net.URL;
import java.time.LocalDate;
import java.util.ResourceBundle;

public class IncomingController implements Initializable {

    @FXML private ComboBox<Product> productCombo;
    @FXML private TextField quantityField;
    @FXML private DatePicker expirationDatePicker;
    @FXML private Label messageLabel;

    private ProductDAO productDAO = new ProductDAO();
    private IncomingDAO incomingDAO = new IncomingDAO();

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        loadProducts();
        // Отображаем название товара в комбобоксе
        productCombo.setConverter(new javafx.util.StringConverter<Product>() {
            @Override
            public String toString(Product product) {
                return product == null ? "" : product.getName();
            }
            @Override
            public Product fromString(String s) {
                return null;
            }
        });
    }

    private void loadProducts() {
        ObservableList<Product> products = FXCollections.observableArrayList(productDAO.getAllProducts());
        productCombo.setItems(products);
    }

    @FXML
    private void handleAddIncoming() {
        Product selected = productCombo.getValue();
        if (selected == null) {
            messageLabel.setText("Выберите товар");
            return;
        }
        String qtyText = quantityField.getText().trim();
        if (qtyText.isEmpty()) {
            messageLabel.setText("Введите количество");
            return;
        }
        int qty;
        try {
            qty = Integer.parseInt(qtyText);
            if (qty <= 0) throw new NumberFormatException();
        } catch (NumberFormatException e) {
            messageLabel.setText("Количество должно быть положительным числом");
            return;
        }
        LocalDate expDate = expirationDatePicker.getValue();
        if (expDate == null) {
            messageLabel.setText("Выберите срок годности");
            return;
        }
        boolean success = incomingDAO.addIncoming(selected.getId(), qty, expDate);
        if (success) {
            messageLabel.setText("Поступление записано");
            quantityField.clear();
            expirationDatePicker.setValue(null);
            // Можно обновить таблицу в первой вкладке, если нужно – через вызов MainController.
        } else {
            messageLabel.setText("Ошибка при записи");
        }
    }
}