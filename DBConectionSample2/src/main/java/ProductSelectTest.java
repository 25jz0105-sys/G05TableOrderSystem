import java.sql.SQLException;
import java.time.format.DateTimeFormatter;
import java.util.List;
import dao.ProductDAO;
import model.Product;

public class ProductSelectTest {
    public static void main(String[] args) {
//        step2();
//        step2b();//カテゴリー表示
//        step3b();
        step4();
    }

    public static void step4() {
        System.out.println("\t\t\t--------------------------step4");
        // ProductDAOのオブジェクトを生成する
        ProductDAO dao = new ProductDAO();
        try {
            // 日時表示用フォーマッター設定
            DateTimeFormatter formatter =
                    DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm:ss");

            // 4-1 DAOを呼び出して商品一覧を取得する
            System.out.println("\t\t\t4-1 findAll();");
            List<Product> productList = dao.findAll();
            // 商品リストの内容を表示
            displayProductList(productList, formatter);

            int searchId = 20;
            System.out.println("\t\t\t4-2 findId(" + searchId + ")");
            productList = dao.findId(searchId);

            if (productList.size() > 0) {
                displayProductList(productList, formatter);
            }
            else {
                System.out.println("商品ID：" + searchId + " は見つかりませんでした！");
            }

            String searchName = "ピザ";
            System.out.println("\t\t\t4-3 findName(" + searchName + ")");
            productList = dao.findName(searchName);
            if (productList.size() > 0) {
                displayProductList(productList, formatter);
            }
            else {
                System.out.println("商品名：" + searchName + "は見つかりませんでした！");
            }

            int searchCategoryId = 2;
            System.out.println("\t\t\t4-4 findCategoryId(" + searchCategoryId + ")");
            productList = dao.findCategoryId(searchCategoryId);

            if (productList.size() > 0) {
                displayProductList(productList, formatter);
            }
            else {
                System.out.println("カテゴリID：" + searchCategoryId + "は見つかりませんでした！");
            }

        } catch (SQLException e) {
            // DAOから通知されたデータベースエラーを処理する
            System.out.println("商品情報の取得に失敗しました。");
            System.out.println("エラーコード：" + e.getErrorCode());
            System.out.println("エラー内容：" + e.getMessage());
            // 詳細なエラー情報を表示する
            e.printStackTrace();
        }
    }

    /**
     * Productリスト全件表示メソッド
     * 
     * @param productList 商品一覧リスト
     * @param formatter 日時のフォーマッター
     */
    public static void displayProductList(List<Product> productList,
            DateTimeFormatter formatter) {
        System.out.println("商品一覧");
        System.out.println("--------------------------------");
        // 商品データが0件かチェック場合
        if (!productList.isEmpty()) {
            for (Product product : productList) {
                System.out.println("商品ID：" + product.getId());
                System.out.println("カテゴリID：" + product.getCategoryId());
                System.out.println("カテゴリ名：" + product.getCategoryName());
                System.out.println("商品名：" + product.getProductName());
                System.out.println("価格　：" + product.getPrice() + "円");
                System.out.println("登録日時：" + product.getCreateDate());
                System.out.println("登録日時：" +
                        product.getCreateDate().toLocalDateTime().format(formatter));
                System.out.println("----------------------------");
            }
            // 商品件数を表示する
            System.out.println("商品件数：" + productList.size() + "件");
        }
        else {
            System.out.println("商品データが登録されていません。");
        }
    }

}
