package model;

import java.io.Serializable;
import java.sql.Timestamp;

public class Order implements Serializable {
    private int       orderId;
    private int       guestNumber;
    private Timestamp paymentDate;
    private int       paymentAccount;
    private String    payStatus;
    private String    payMethod;
    private int       tableId;

    public Order(int orderId, int guestNumber, Timestamp paymentDate, int paymentAccount,
            String payStatus, String payMethod, int tableId) {
        this.orderId        = orderId;
        this.guestNumber    = guestNumber;
        this.paymentDate    = paymentDate;
        this.paymentAccount = paymentAccount;
        this.payStatus      = payStatus;
        this.payMethod      = payMethod;
        this.tableId        = tableId;
    }

    public Order(int guestNumber, int tableId) {
        this.guestNumber = guestNumber;
        this.tableId     = tableId;
        this.payStatus   = "会計待ち";
    }

    public Order() {}

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public int getGuestNumber() {
        return guestNumber;
    }

    public void setGuestNumber(int guestNumber) {
        this.guestNumber = guestNumber;
    }

    public Timestamp getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(Timestamp paymentDate) {
        this.paymentDate = paymentDate;
    }

    public int getPaymentAccount() {
        return paymentAccount;
    }

    public void setPaymentAccount(int paymentAccount) {
        this.paymentAccount = paymentAccount;
    }

    public String getPayStatus() {
        return payStatus;
    }

    public void setPayStatus(String payStatus) {
        this.payStatus = payStatus;
    }

    public String getPayMethod() {
        return payMethod;
    }

    public void setPayMethod(String payMethod) {
        this.payMethod = payMethod;
    }

    public int getTableId() {
        return tableId;
    }

    public void setTableId(int tableId) {
        this.tableId = tableId;
    }

}
