package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import db.DBManager;
import model.TableStatus;

public class TableStatusDao {

    public List<TableStatus> findAll() throws SQLException {
        final String      sql       =
                """
                                                SELECT T.ID,
                                                       T.TABLE_STATUS,
                                                       T.TABLE_NUMBER,
                                                       O.CUSTOM_NUMBER
                                                FROM TABLES T LEFT JOIN ORDERS O
                                                ON T.ID = O.TABLE_ID
                        AND O.PAY_STATUS = '会計待ち'
                                                ORDER BY T.ID ASC
                                                """;
        List<TableStatus> tableList = new ArrayList<>();
        try (Connection con = DBManager.getConnection();
                // SQL実行の準備
                PreparedStatement pstmt = con.prepareStatement(sql);
                ResultSet rs = pstmt.executeQuery()) {

            // 検索結果を1件ずつ取得する
            while (rs.next()) {
                // 検索結果からProductオブジェクトを生成する
                TableStatus tableStatus = new TableStatus(
                        rs.getInt("ID"),
                        rs.getInt("TABLE_NUMBER"),
                        rs.getString("TABLE_STATUS"),
                        rs.getInt("CUSTOM_NUMBER"));
                // 商品オブジェクトをリストに追加する
                tableList.add(tableStatus);
            }
        }
        // 取得した商品一覧を呼び出し元に返す 表示は受け取ったメソッドで
        return tableList;

    }
}
