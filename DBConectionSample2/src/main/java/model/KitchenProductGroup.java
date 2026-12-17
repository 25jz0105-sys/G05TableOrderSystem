package model;

import java.util.ArrayList;
import java.util.List;

public class KitchenProductGroup {

    private int                      productId;
    private String                   productName;
    private int                      totalQuantity;
    private List<KitchenOrderDetail> details;

    public KitchenProductGroup() {
        details = new ArrayList<>();
    }

    public KitchenProductGroup(int productId, String productName) {
        this.productId     = productId;
        this.productName   = productName;
        this.totalQuantity = 0;
        this.details       = new ArrayList<>();
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public int getTotalQuantity() {
        return totalQuantity;
    }

    public void setTotalQuantity(int totalQuantity) {
        this.totalQuantity = totalQuantity;
    }

    public List<KitchenOrderDetail> getDetails() {
        return details;
    }

    public void setDetails(List<KitchenOrderDetail> details) {
        this.details = details;
    }
}
