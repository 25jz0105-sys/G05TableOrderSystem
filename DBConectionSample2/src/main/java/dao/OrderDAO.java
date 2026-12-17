package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import db.DBManager;
import model.Order;

public class OrderDAO {

    public int createOrder(Order order) throws SQLException {
        final String insertSql =
                """
                        INSERT INTO ORDERS (ID,CUSTOM_NUMBER,PAY_STATUS,TABLE_ID)
                        VALUES(SEQ_ORDERS.NEXTVAL,?,'会計待ち',?)
                        """;
        final String updateSql =
                """
                        UPDATE TABLES
                        SET TABLE_STATUS = '利用中'
                        WHERE ID = ?
                            AND TABLE_STATUS = '空席'

                        """;
        try (Connection con = DBManager.getConnection()) {
            con.setAutoCommit(false);
            // ⇧　データベースの接続と自動commitを閉める
            try {

                try (PreparedStatement pstmt = con.prepareStatement(insertSql)) {
                    // 
                    pstmt.setInt(1, order.getGuestNumber());
                    pstmt.setInt(2, order.getTableId());

                    int insertCount = pstmt.executeUpdate();
                    if (insertCount != 1) {
                        throw new SQLException("注文の生成に失敗しました");
                    }
                }

                try (PreparedStatement pstmt = con.prepareStatement(updateSql)) {
                    pstmt.setInt(1, order.getTableId());

                    int updateCount = pstmt.executeUpdate();
                    if (updateCount != 1) {
                        throw new SQLException("テーブルの更新に失敗しました");
                    }
                }
                con.commit();
                return 1;
            } catch (SQLException e) {
                con.rollback();
                throw e;
            }

        }
    }
}
