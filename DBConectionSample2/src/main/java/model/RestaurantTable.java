package model;

public class RestaurantTable {

    private int id;
    private String tableStatus;

    public RestaurantTable(int id, String tableStatus) {
        this.id = id;
        this.tableStatus = tableStatus;
    }

    public int getId() {
        return id;
    }

    public String getTableStatus() {
        return tableStatus;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setTableStatus(String tableStatus) {
        this.tableStatus = tableStatus;
    }
}