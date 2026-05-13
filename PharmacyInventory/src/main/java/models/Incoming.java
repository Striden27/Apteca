package models;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Incoming {
    private int id;
    private int productId;
    private int quantity;
    private LocalDate expirationDate;
    private LocalDateTime incomingDate;

    public Incoming() {}
    public Incoming(int id, int productId, int quantity, LocalDate expirationDate, LocalDateTime incomingDate) {
        this.id = id; this.productId = productId; this.quantity = quantity;
        this.expirationDate = expirationDate; this.incomingDate = incomingDate;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getProductId() { return productId; }
    public void setProductId(int productId) { this.productId = productId; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public LocalDate getExpirationDate() { return expirationDate; }
    public void setExpirationDate(LocalDate expirationDate) { this.expirationDate = expirationDate; }
    public LocalDateTime getIncomingDate() { return incomingDate; }
    public void setIncomingDate(LocalDateTime incomingDate) { this.incomingDate = incomingDate; }
}