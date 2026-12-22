package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import db.DBManager;
import model.RestaurantTable;

public class TablesDAO {

    public List<RestaurantTable> findAll() throws SQLException {

        List<RestaurantTable> tableList = new ArrayList<>();

        String sql = """
                SELECT ID, TABLE_STATUS
                FROM TABLES
                ORDER BY ID ASC
                """;

        try (Connection conn = DBManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {

                int id = rs.getInt("ID");
                String tableStatus = rs.getString("TABLE_STATUS");

                RestaurantTable table =
                        new RestaurantTable(id, tableStatus);

                tableList.add(table);
            }
        }

        return tableList;
    }
}