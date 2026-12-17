
package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import db.DBManager;
import model.KitchenOrderDetail;

public class OrderDetailsDAO {

    public List<KitchenOrderDetail> findKitchenOrders()
            throws SQLException {

        List<KitchenOrderDetail> orderList = new ArrayList<>();

        String sql =
                "SELECT " +
                        "OD.ID, " +
                        "OD.PRODUCT_ID, " +
                        "P.PRODUCT_NAME, " +
                        "OD.QUANTITY, " +
                        "T.ID AS TABLE_ID, " +
                        "OD.DETAIL_STATUS " +
                        "FROM ORDER_DETAILS OD " +
                        "JOIN PRODUCTS P ON OD.PRODUCT_ID = P.ID " +
                        "JOIN ORDERS O ON OD.ORDER_ID = O.ID " +
                        "JOIN TABLES T ON O.TABLE_ID = T.ID " +
                        "WHERE OD.DETAIL_STATUS NOT IN (?, ?) " +
                        "ORDER BY OD.ID ASC";

        try (Connection conn = DBManager.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, "配膳終了");
            pstmt.setString(2, "調理済み");

            try (ResultSet rs = pstmt.executeQuery()) {

                while (rs.next()) {

                    KitchenOrderDetail detail =
                            new KitchenOrderDetail(
                                    rs.getInt("ID"),
                                    rs.getInt("PRODUCT_ID"),
                                    rs.getString("PRODUCT_NAME"),
                                    rs.getInt("QUANTITY"),
                                    rs.getInt("TABLE_ID"),
                                    rs.getString("DETAIL_STATUS"));

                    orderList.add(detail);
                }
            }
        }

        return orderList;
    }

    public boolean advanceKitchenStatus(int detailId)
            throws SQLException {

        String sql =
                "UPDATE ORDER_DETAILS " +
                        "SET DETAIL_STATUS = CASE " +
                        "WHEN DETAIL_STATUS = ? THEN ? " +
                        "WHEN DETAIL_STATUS = ? THEN ? " +
                        "END " +
                        "WHERE ID = ? " +
                        "AND DETAIL_STATUS IN (?, ?)";

        try (Connection conn = DBManager.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, "調理待ち");
            pstmt.setString(2, "調理中");

            pstmt.setString(3, "調理中");
            pstmt.setString(4, "調理済み");

            pstmt.setInt(5, detailId);

            pstmt.setString(6, "調理待ち");
            pstmt.setString(7, "調理中");

            return pstmt.executeUpdate() == 1;
        }
    }

    public List<KitchenOrderDetail> findKitchenHistory()
            throws SQLException {

        List<KitchenOrderDetail> orderList = new ArrayList<>();

        String sql =
                "SELECT " +
                        "OD.ID, " +
                        "OD.PRODUCT_ID, " +
                        "P.PRODUCT_NAME, " +
                        "OD.QUANTITY, " +
                        "T.ID AS TABLE_ID, " +
                        "OD.DETAIL_STATUS " +
                        "FROM ORDER_DETAILS OD " +
                        "JOIN PRODUCTS P ON OD.PRODUCT_ID = P.ID " +
                        "JOIN ORDERS O ON OD.ORDER_ID = O.ID " +
                        "JOIN TABLES T ON O.TABLE_ID = T.ID " +
                        "WHERE OD.DETAIL_STATUS IN (?, ?) " +
                        "ORDER BY OD.ID DESC";

        try (Connection conn = DBManager.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, "調理済み");
            pstmt.setString(2, "配膳終了");

            try (ResultSet rs = pstmt.executeQuery()) {

                while (rs.next()) {

                    KitchenOrderDetail detail =
                            new KitchenOrderDetail(
                                    rs.getInt("ID"),
                                    rs.getInt("PRODUCT_ID"),
                                    rs.getString("PRODUCT_NAME"),
                                    rs.getInt("QUANTITY"),
                                    rs.getInt("TABLE_ID"),
                                    rs.getString("DETAIL_STATUS"));

                    orderList.add(detail);
                }
            }
        }

        return orderList;
    }
}
