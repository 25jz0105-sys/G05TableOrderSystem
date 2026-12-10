package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import db.DBManager;
import model.Product;

public class ProductDAO {
//    Oracleデータベースへの接続情報 static final で定数化
//    実際の環境に合わせて変更する
//    private static final String HOST_NAME    = "10.40.112.10";  // 8号館地下サーバー
//    private static final String PORT_NO      = "1521";
//    private static final String SERVICE_NAME = "dbsys.jz.jec.ac.jp";
//
//    private static final String USER     = "g2505";
//    private static final String PASSWORD = "pass";
//    private static final String URL      =
//            "jdbc:oracle:thin:@" + HOST_NAME + ":" + PORT_NO + "/" + SERVICE_NAME;

    /**
     * 商品一覧を取得するメソッド
     * 
     * @return 商品一覧リスト（カテゴリ名付き）
     * @throws SQLException データベースアクセスエラー
     */
    public List<Product> findId(int id) throws SQLException {
        // 商品一覧を取得するSQL
        // 商品テーブルとカテゴリテーブルを結合する
        final String sql =
                """
                        SELECT  P.ID,
                                P.CATEGORY_ID,
                                C.CATEGORIES_NAMES      AS CATEGORY_NAME,
                                P.PRODUCT_NAME,
                                P.PRODUCT_PRICE,
                                P.PRODUCT_STATUS,
                                P.PRODUCT_IMG,
                                P.DESCRIPTION,
                                P.CREATE_DATE
                        FROM PRODUCTS P
                        JOIN CATEGORIES C ON P.CATEGORY_ID = C.ID
                        WHERE P.ID = ?
                        """;
        // 検索結果を格納するリスト
        List<Product> productList = new ArrayList<>();

        // データベースに接続してSQLを実行する
        try (Connection con = DBManager.getConnection();
                // SQL実行の準備
                PreparedStatement pstmt = con.prepareStatement(sql)) {

            // SQLのパラメータ ?　に商品IDを設定する
            pstmt.setInt(1, id);
            // SQLを実行して検索結果を取得
            try (ResultSet rs = pstmt.executeQuery()) {

                // 検索結果を1件ずつ取得する
                while (rs.next()) {
                    // 検索結果からProductオブジェクトを生成する
                    Product product = new Product(
                            rs.getInt("ID"),
                            rs.getInt("CATEGORY_ID"),
                            rs.getString("CATEGORY_NAME"),
                            rs.getString("PRODUCT_NAME"),
                            rs.getInt("PRODUCT_PRICE"),
                            rs.getTimestamp("CREATE_DATE"),
                            rs.getString("PRODUCT_IMG"));
                    // 商品オブジェクトをリストに追加する
                    productList.add(product);
                }
            }
            // 取得した商品一覧を呼び出し元に返す 表示は受け取ったメソッドで
            return productList;
        }
    }

    public List<Product> findName(String name) throws SQLException {
        // 商品一覧を取得するSQL
        // 商品テーブルとカテゴリテーブルを結合する
        final String sql =
                """
                        SELECT  P.ID,
                                P.CATEGORY_ID,
                                C.CATEGORIES_NAMES      AS CATEGORY_NAME,
                                P.PRODUCT_NAME,
                                P.PRODUCT_PRICE,
                                P.PRODUCT_STATUS,
                                P.PRODUCT_IMG,
                                P.DESCRIPTION,
                                P.CREATE_DATE
                        FROM PRODUCTS P
                        JOIN CATEGORIES C ON P.CATEGORY_ID = C.ID
                        WHERE P.PRODUCT_NAME LIKE ?
                        """;
        // 検索結果を格納するリスト
        List<Product> productList = new ArrayList<>();

        // データベースに接続してSQLを実行する
        try (Connection con = DBManager.getConnection();
                // SQL実行の準備
                PreparedStatement pstmt = con.prepareStatement(sql)) {

            // SQLのパラメータ ?　に商品IDを設定する
            pstmt.setString(1, "%" + name + "%");
            // SQLを実行して検索結果を取得
            try (ResultSet rs = pstmt.executeQuery()) {

                // 検索結果を1件ずつ取得する
                while (rs.next()) {
                    // 検索結果からProductオブジェクトを生成する
                    Product product = new Product(
                            rs.getInt("ID"),
                            rs.getInt("CATEGORY_ID"),
                            rs.getString("CATEGORY_NAME"),
                            rs.getString("PRODUCT_NAME"),
                            rs.getInt("PRODUCT_PRICE"),
                            rs.getTimestamp("CREATE_DATE"),
                            rs.getString("PRODUCT_IMG"));
                    // 商品オブジェクトをリストに追加する
                    productList.add(product);
                }
            }
            // 取得した商品一覧を呼び出し元に返す 表示は受け取ったメソッドで
            return productList;
        }
    }

    public List<Product> findCategoryId(int id) throws SQLException {
        // 商品一覧を取得するSQL
        // 商品テーブルとカテゴリテーブルを結合する
        final String sql =
                """
                        SELECT  P.ID,
                                P.CATEGORY_ID,
                                C.CATEGORIES_NAMES      AS CATEGORY_NAME,
                                P.PRODUCT_NAME,
                                P.PRODUCT_PRICE,
                                P.PRODUCT_STATUS,
                                P.PRODUCT_IMG,
                                P.DESCRIPTION,
                                P.CREATE_DATE
                        FROM PRODUCTS P
                        JOIN CATEGORIES C ON P.CATEGORY_ID = C.ID
                        WHERE P.CATEGORY_ID = ?
                        """;
        // 検索結果を格納するリスト
        List<Product> productList = new ArrayList<>();

        // データベースに接続してSQLを実行する
        try (Connection con = DBManager.getConnection();
                // SQL実行の準備
                PreparedStatement pstmt = con.prepareStatement(sql)) {

            // SQLのパラメータ ?　に商品IDを設定する
            pstmt.setInt(1, id);
            // SQLを実行して検索結果を取得
            try (ResultSet rs = pstmt.executeQuery()) {

                // 検索結果を1件ずつ取得する
                while (rs.next()) {
                    // 検索結果からProductオブジェクトを生成する
                    Product product = new Product(
                            rs.getInt("ID"),
                            rs.getInt("CATEGORY_ID"),
                            rs.getString("CATEGORY_NAME"),
                            rs.getString("PRODUCT_NAME"),
                            rs.getInt("PRODUCT_PRICE"),
                            rs.getTimestamp("CREATE_DATE"),
                            rs.getString("PRODUCT_IMG"));
                    // 商品オブジェクトをリストに追加する
                    productList.add(product);
                }
            }
            // 取得した商品一覧を呼び出し元に返す 表示は受け取ったメソッドで
            return productList;
        }
    }

    public List<Product> findAll() throws SQLException {
        // 商品一覧を取得するSQL
        // 商品テーブルとカテゴリテーブルを結合する
        final String sql =
                """
                        SELECT  P.ID,
                                P.CATEGORY_ID,
                                C.CATEGORIES_NAMES      AS CATEGORY_NAME,
                                P.PRODUCT_NAME,
                                P.PRODUCT_PRICE,
                                P.PRODUCT_STATUS,
                                P.PRODUCT_IMG,
                                P.DESCRIPTION,
                                P.CREATE_DATE
                        FROM PRODUCTS P
                        JOIN CATEGORIES C ON P.CATEGORY_ID = C.ID
                        ORDER BY P.ID ASC
                        """;
        // 検索結果を格納するリスト
        List<Product> productList = new ArrayList<>();

        // データベースに接続してSQLを実行する
        try (Connection con = DBManager.getConnection();
                // SQL実行の準備
                PreparedStatement pstmt = con.prepareStatement(sql);
                // SQLを実行して検索結果を取得
                ResultSet rs = pstmt.executeQuery()) {

            // 検索結果を1件ずつ取得する
            while (rs.next()) {
                // 検索結果からProductオブジェクトを生成する
                Product product = new Product(
                        rs.getInt("ID"),
                        rs.getInt("CATEGORY_ID"),
                        rs.getString("CATEGORY_NAME"),
                        rs.getString("PRODUCT_NAME"),
                        rs.getInt("PRODUCT_PRICE"),
                        rs.getTimestamp("CREATE_DATE"),
                        rs.getString("PRODUCT_IMG"));
                // 商品オブジェクトをリストに追加する
                productList.add(product);
            }
        }
        // 取得した商品一覧を呼び出し元に返す 表示は受け取ったメソッドで
        return productList;
    }

}
