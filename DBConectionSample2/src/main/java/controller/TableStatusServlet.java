package controller;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import dao.TablesDAO;
import model.RestaurantTable;

@WebServlet("/TableStatusServlet")
public class TableStatusServlet extends HttpServlet {

    private TablesDAO tablesDAO;

    @Override
    public void init() throws ServletException {
        tablesDAO = new TablesDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        try {

            List<RestaurantTable> tableList = tablesDAO.findAll();

           
            int emptyCount = 0;
            int occupiedCount = 0;

            for (RestaurantTable table : tableList) {

                String status = table.getTableStatus();

                if ("空席".equals(status)) {
                    emptyCount++;
                } else if ("使用中".equals(status)) {
                    occupiedCount++;
                }
            }

            
            request.setAttribute("tableList", tableList);
            request.setAttribute("emptyCount", emptyCount);
            request.setAttribute("occupiedCount", occupiedCount);

            
            request.getRequestDispatcher(
                    "/WEB-INF/views/table-status.jsp"
            ).forward(request, response);

        } catch (SQLException e) {
            throw new ServletException("テーブル情報の取得に失敗しました。", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        doGet(request, response);
    }
}