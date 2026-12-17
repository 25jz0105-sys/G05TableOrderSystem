
package controller;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import dao.OrderDetailsDAO;
import model.KitchenOrderDetail;
import model.KitchenProductGroup;

@WebServlet("/KitchenServlet")
public class KitchenServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        OrderDetailsDAO dao = new OrderDetailsDAO();

        try {

            String sort = request.getParameter("sort");

            if (sort == null || sort.isEmpty()) {
                sort = "product";
            }

            List<KitchenOrderDetail> orderList =
                    dao.findKitchenOrders();

            if ("time".equals(sort)) {

                request.setAttribute("orderList", orderList);

            }
            else {

                Map<Integer, KitchenProductGroup> groupMap =
                        new LinkedHashMap<>();

                for (KitchenOrderDetail detail : orderList) {

                    int productId = detail.getProductId();

                    KitchenProductGroup group =
                            groupMap.get(productId);

                    if (group == null) {
                        group = new KitchenProductGroup(
                                productId,
                                detail.getProductName());

                        groupMap.put(productId, group);
                    }

                    group.setTotalQuantity(
                            group.getTotalQuantity()
                                    + detail.getQuantity());

                    group.getDetails().add(detail);
                }

                List<KitchenProductGroup> productGroups =
                        new ArrayList<>(groupMap.values());

                productGroups.sort(
                        (a, b) -> Integer.compare(
                                b.getTotalQuantity(),
                                a.getTotalQuantity()));

                request.setAttribute(
                        "productGroups", productGroups);
            }

            request.setAttribute("sort", sort);

            request.getRequestDispatcher(
                    "/WEB-INF/views/kitchen.jsp").forward(request, response);

        } catch (SQLException e) {
            getServletContext().log(
                    "KitchenServlet Error", e);

            throw new ServletException(e);
        }
    }

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String idText = request.getParameter("detailId");
        String sort   = request.getParameter("sort");

        if (!"time".equals(sort)) {
            sort = "product";
        }

        try {
            int             detailId = Integer.parseInt(idText);
            OrderDetailsDAO dao      = new OrderDetailsDAO();
            boolean         updated  = dao.advanceKitchenStatus(detailId);
            if (!updated) {
                getServletContext().log(
                        "Kitchen status update failed. ID: " + detailId);
            }
            response.sendRedirect(
                    request.getContextPath()
                            + "/KitchenServlet?sort=" + sort);

        } catch (NumberFormatException e) {
            throw new ServletException("Invalid detail ID", e);
        } catch (SQLException e) {
            getServletContext().log(
                    "KitchenServlet Update Error", e);
            throw new ServletException(e);
        }
    }

}
