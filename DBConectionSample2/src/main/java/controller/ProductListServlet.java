package controller;

import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import dao.ProductDAO;
import model.Product;

/**
 * Servlet implementation class ProductListServlet
 */
@WebServlet("/ProductListServlet")
public class ProductListServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    /**
     * @see HttpServlet#HttpServlet()
     */
    public ProductListServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

    /**
     * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
     */
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            ProductDAO    dao         = new ProductDAO();
            List<Product> productList = dao.findAll();
            // 取得件数を表示する
            System.out.println("商品取得件数：" + productList.size());
            // 商品情報を1件ずつ表示する
            for (Product product : productList) {
                System.out.println(
                        product.getId() + " : "
                                + product.getProductName() + " : "
                                + product.getPrice() + "円");
            }
            request.setAttribute("productList", productList);
            // JSPに処理を転送する
            request.getRequestDispatcher(
                    "/WEB-INF/views/product-list.jsp").forward(request, response);

        } catch (Exception e) {
            // エラー内容をTomcatのコンソールに出力する
            e.printStackTrace();

            // Servletの例外として通知する
            throw new ServletException(
                    "商品一覧の取得に失敗しました。", e);
        }

    }

    /**
     * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
     */
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // TODO Auto-generated method stub
        doGet(request, response);
    }

}
