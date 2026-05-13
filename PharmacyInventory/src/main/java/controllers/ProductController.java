package controllers;

import dao.ProductDAO;
import models.Product;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.math.BigDecimal;
import java.net.URL;
import java.util.ResourceBundle;

public class ProductController implements Initializable {

    @FXML private TableView<Product> adminProductTable;
    @FXML private TableColumn<Product, Integer> idCol;
    @FXML private TableColumn<Product, String> nameCol;
    @FXML private TableColumn<Product, String> descCol;
    @FXML private TableColumn<Product, BigDecimal> priceCol;
    @FXML private TableColumn<Product, Integer> qtyCol;

    @FXML private TextField nameField, descField, priceField, qtyField;
    @FXML private TextField editNameField, editDescField, editPriceField;
    @FXML private Label messageLabel;

    private ProductDAO productDAO = new ProductDAO();
    private ObservableList<Product> productList;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        idCol.setCellValueFactory(new PropertyValueFactory<>("id"));
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        descCol.setCellValueFactory(new PropertyValueFactory<>("description"));
        priceCol.setCellValueFactory(new PropertyValueFactory<>("price"));
        qtyCol.setCellValueFactory(new PropertyValueFactory<>("totalQuantity"));
        loadProducts();
        adminProductTable.getSelectionModel().selectedItemProperty().addListener((obs, old, newSel) -> {
            if (newSel != null) {
                editNameField.setText(newSel.getName());
                editDescField.setText(newSel.getDescription());
                editPriceField.setText(newSel.getPrice() != null ? newSel.getPrice().toString() : "");
            }
        });
    }

    private void loadProducts() {
        productList = FXCollections.observableArrayList(productDAO.getAllProducts());
        adminProductTable.setItems(productList);
    }

    @FXML
    private void handleAddProduct() {
        String name = nameField.getText().trim();
        if (name.isEmpty()) {
            messageLabel.setText("Введите название");
            return;
        }
        String desc = descField.getText().trim();
        BigDecimal price;
        try {
            price = new BigDecimal(priceField.getText().trim());
        } catch (Exception e) {
            messageLabel.setText("Некорректная цена");
            return;
        }
        int qty;
        try {
            qty = Integer.parseInt(qtyField.getText().trim());
            if (qty < 0) throw new NumberFormatException();
        } catch (Exception e) {
            messageLabel.setText("Количество должно быть целым неотрицательным");
            return;
        }

        Product p = new Product(0, name, desc, price, qty);
        if (productDAO.addProduct(p)) {
            messageLabel.setText("Товар добавлен");
            loadProducts();
            nameField.clear(); descField.clear(); priceField.clear(); qtyField.clear();
        } else {
            messageLabel.setText("Ошибка добавления");
        }
    }

    @FXML
    private void handleUpdateProduct() {
        Product selected = adminProductTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            messageLabel.setText("Выберите товар в таблице");
            return;
        }
        String name = editNameField.getText().trim();
        if (!name.isEmpty()) selected.setName(name);
        String desc = editDescField.getText().trim();
        if (!desc.isEmpty()) selected.setDescription(desc);
        String priceText = editPriceField.getText().trim();
        if (!priceText.isEmpty()) {
            try {
                selected.setPrice(new BigDecimal(priceText));
            } catch (Exception e) {
                messageLabel.setText("Некорректная цена");
                return;
            }
        }
        if (productDAO.updateProduct(selected)) {
            messageLabel.setText("Обновлено");
            loadProducts();
        } else {
            messageLabel.setText("Ошибка обновления");
        }
    }
}