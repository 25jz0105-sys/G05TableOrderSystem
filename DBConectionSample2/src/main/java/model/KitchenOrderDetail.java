
package model;

public class KitchenOrderDetail {
    private int    id;
    private int    productId;
    private String productName;
    private int    quantity;
    private int    tableNumber;
    private String status;

    public KitchenOrderDetail() {}

    public KitchenOrderDetail(int id, int productId, String productName,
            int quantity, int tableNumber, String status) {
        this.id          = id;
        this.productId   = productId;
        this.productName = productName;
        this.quantity    = quantity;
        this.tableNumber = tableNumber;
        this.status      = status;
    }

    public int getId() {
        return id;
    }

    public int getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getTableNumber() {
        return tableNumber;
    }

    public String getStatus() {
        return status;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void setTableNumber(int tableNumber) {
        this.tableNumber = tableNumber;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
