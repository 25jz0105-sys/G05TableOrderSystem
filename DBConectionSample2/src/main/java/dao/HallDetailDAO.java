package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import db.DBManager;
import model.Product;

public class HallDetailDAO {

    public int findAllUnServered ()throws SQLException {
        final String findAllSql =
                """
                        SELECT O.TABLE_ID,O.QUANTITY,O.DETAIL_STATUS,P.PRODUCT_NAME
                        FROM ORDER_DETAIL O LEFT JOIN PRODUCT P
                        ON O.PRODUCT_ID = P.ID
                        WHERE O.DETAIL_STATUS = '調理済み'
                        """;
        
        List<OrderDetail> UnServeredDetail = new ArrayList<>();
        
        try (Connection con = DBManager.getConnection();
                // SQL実行の準備
                PreparedStatement pstmt = con.prepareStatement(findAllSql)) {

                ResultSet  = pstmt.executeQuery(){
            // SQLを実行して検索結果を取得
            

                // 検索結果を1件ずつ取得する
                while (rs.next()) {
                    // 検索結果からProductオブジェクトを生成する
                    OrderDetail orderDetail = new OrderDetail(
                            
                            // 
                            
//                            rs.getInt("ID"),
//                            rs.getInt("CATEGORY_ID"),
//                            rs.getString("CATEGORY_NAME"),
//                            rs.getString("PRODUCT_NAME"),
//                            rs.getInt("PRODUCT_PRICE"),
//                            rs.getTimestamp("CREATE_DATE"),
//                            rs.getString("PRODUCT_IMG"));
                            );
//                    // 商品オブジェクトをリストに追加する
                    UnServeredDetail.add(orderDetail);
                }
            }

        }
    }
}
