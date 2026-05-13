package models;

import java.math.BigDecimal;

public class Product {
    private int id;
    private String name;
    private String description;
    private BigDecimal price;
    private int totalQuantity;

    // Конструктор по умолчанию
    public Product() {}

    // Конструктор с параметрами (используется в ProductController)
    public Product(int id, String name, String description, BigDecimal price, int totalQuantity) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.totalQuantity = totalQuantity;
    }

    // Геттеры и сеттеры
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }

    public int getTotalQuantity() { return totalQuantity; }
    public void setTotalQuantity(int totalQuantity) { this.totalQuantity = totalQuantity; }
}