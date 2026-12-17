package model;

import java.io.Serializable;

public class TableStatus implements Serializable {
    int    tableId;
    String tableStatus;
    int    guestCount;

    public TableStatus() {}

    public TableStatus(int tableId, String tableStatus, int guestCount) {

        this.tableId     = tableId;
        this.tableStatus = tableStatus;
        this.guestCount  = guestCount;
    }

    public int getTableId() {
        return tableId;
    }

    public void setId(int tableId) {
        this.tableId = tableId;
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
