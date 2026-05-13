package controllers;

import dao.ProductDAO;
import models.Product;
import models.User;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.IOException;

public class MainController {

    @FXML private TabPane tabPane;
    @FXML private TableView<Product> productTable;

    private User currentUser;
    private ProductDAO productDAO = new ProductDAO();
    private boolean columnsAdded = false; // флаг для однократного создания колонок

    public void initData(User user) {
        this.currentUser = user;
        // Первоначальная загрузка (колонки добавятся один раз)
        loadProductTable();

        // При переключении на вкладку "Склад" обновляем данные
        Tab warehouseTab = tabPane.getTabs().get(0);
        warehouseTab.setOnSelectionChanged(event -> {
            if (warehouseTab.isSelected()) {
                loadProductTable(); // данные обновятся, колонки уже есть
            }
        });

        // Если администратор, добавить вкладку управления товарами
        if ("ADMIN".equals(user.getRole())) {
            addAdminTab();
        }
    }

    private void loadProductTable() {
        // Создаём колонки только один раз
        if (!columnsAdded) {
            TableColumn<Product, String> nameCol = new TableColumn<>("Название");
            nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));

            TableColumn<Product, String> descCol = new TableColumn<>("Описание");
            descCol.setCellValueFactory(new PropertyValueFactory<>("description"));

            TableColumn<Product, Number> quantityCol = new TableColumn<>("Количество");
            quantityCol.setCellValueFactory(new PropertyValueFactory<>("totalQuantity"));

            TableColumn<Product, Number> priceCol = new TableColumn<>("Цена");
            priceCol.setCellValueFactory(new PropertyValueFactory<>("price"));

            productTable.getColumns().addAll(nameCol, descCol, quantityCol, priceCol);
            columnsAdded = true;
        }

        // Обновляем данные
        ObservableList<Product> products = FXCollections.observableArrayList(productDAO.getAllProducts());
        productTable.setItems(products);
    }

    private void addAdminTab() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/product_tab.fxml"));
            Tab adminTab = new Tab("Управление товарами");
            adminTab.setContent(loader.load());
            adminTab.setClosable(false);
            tabPane.getTabs().add(adminTab);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}