package controller;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import dao.OrderDetailsDAO;
import model.KitchenOrderDetail;

/**
 * Servlet implementation class KitchenHistoryServlet
 */
@WebServlet("/KitchenHistoryServlet")
public class KitchenHistoryServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    /**
     * @see HttpServlet#HttpServlet()
     */
    public KitchenHistoryServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

    /**
     * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
     */
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        OrderDetailsDAO dao = new OrderDetailsDAO();

        try {
            List<KitchenOrderDetail> orderList = dao.findKitchenHistory();
            request.setAttribute("orderList", orderList);
            request.getRequestDispatcher(
                    "/WEB-INF/views/kitchenHistory.jsp").forward(request, response);
        } catch (SQLException e) {
            getServletContext().log(
                    "KitchenOrderHistoryServlet Error", e);
            throw new ServletException(e);
        }
    }

    /**
     * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
     */
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

    }

}
