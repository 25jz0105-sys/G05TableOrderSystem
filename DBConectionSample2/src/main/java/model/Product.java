package model;

import java.io.Serializable;
import java.sql.Timestamp;

public class Product implements Serializable {
    int id;

    int       categoryId;
    String    categoryName;
    String    productName;
    int       price;
    Timestamp createDate;
    String    imageUrl;

    public Product() {};

    public Product(int id, int categoryId, String categoryName, String productName, int price,
            Timestamp createDate, String imageUrl) {
        super();
        this.id           = id;
        this.categoryId   = categoryId;
        this.categoryName = categoryName;
        this.productName  = productName;
        this.price        = price;
        this.createDate   = createDate;
        this.imageUrl     = imageUrl;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public int getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(int categoryId) {
        this.categoryId = categoryId;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public Timestamp getCreateDate() {
        return createDate;
    }

    public void setCreateDate(Timestamp createDate) {
        this.createDate = createDate;
    }

    @Override
    public String toString() {
        return "Product [id=" + id + ", categoryId=" + categoryId + ", categoryName=" + categoryName
                + ", productName=" + productName + ", price=" + price + ", createDate=" + createDate
                + ", imageUrl=" + imageUrl + "]";
    }

    public static void main(String[] args) {
        // 1. インスタンス生成
        Product product = new Product();

        // 2. Setterでテストデータを格納（DBのJOIN結果を詰める想定）
        product.setId(101);
        product.setCategoryId(1);
        product.setCategoryName("PIZZA");
        product.setProductName("4種のチーズピザ");
        product.setPrice(1200);
        product.setCreateDate(Timestamp.valueOf("2026-11-13 15:04:20.567"));
        product.setImageUrl("mix-pizza.jpg");
        // 現在日時をセット
//      product.setCreateDate(new Timestamp(System.currentTimeMillis())); 

        // 3. Getterで個別に取り出して確認
        System.out.println("=== 個別取得テスト ===");
        System.out.println("商品ID　　：" + product.getId());
        System.out.println("カテゴリID：" + product.getCategoryId());
        System.out.println("カテゴリ　：" + product.getCategoryName());
        System.out.println("商品名　　：" + product.getProductName());
        System.out.println("価格　　　：" + product.getPrice() + "円");
        System.out.println("登録日時　：" + product.getCreateDate());
        System.out.println("写真　　　:" + product.getImageUrl());

        // 4. toString()で全項目をまとめて確認
        System.out.println("\n=== 一括出力テスト ===");
        System.out.println(product);  // toStringメソッドによる出力

    }

}
