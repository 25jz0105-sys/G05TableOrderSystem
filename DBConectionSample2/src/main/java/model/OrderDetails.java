package model;

public class OrderDetails {
    private int    id;
    private int    quantity;
    private String status;
    private int    unitPrice;
    private int    orderId;
    private int    productId;

    public OrderDetails() {};

    public OrderDetails(int id, int quantity, String status, int unitPrice, int orderId,
            int productId) {
        super();
        this.id        = id;
        this.quantity  = quantity;
        this.status    = status;
        this.unitPrice = unitPrice;
        this.orderId   = orderId;
        this.productId = productId;
    };

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public int getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(int unitPrice) {
        this.unitPrice = unitPrice;
    }

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }
}
