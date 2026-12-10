package model;

import java.io.Serializable;

public class TableStatus implements Serializable {
    int    id;
    int    tableNo;
    String tableStatus;
    int    guestCount;

    public TableStatus() {}

    public TableStatus(int id, int tableNo, String tableStatus, int guestCount) {
        super();
        this.id          = id;
        this.tableNo     = tableNo;
        this.tableStatus = tableStatus;
        this.guestCount  = guestCount;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getTableNo() {
        return tableNo;
    }

    public void setTableNo(int tableNo) {
        this.tableNo = tableNo;
    }

    public String getTableStatus() {
        return tableStatus;
    }

    public void setTableStatus(String tableStatus) {
        this.tableStatus = tableStatus;
    }

    public int getGuestCount() {
        return guestCount;
    }

    public void setGuestCount(int guestCount) {
        this.guestCount = guestCount;
    }

}
