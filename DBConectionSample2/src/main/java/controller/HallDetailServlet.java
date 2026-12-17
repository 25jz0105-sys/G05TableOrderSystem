package controller;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/HallDetailServlet")
public class HallDetailServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    /**
     * @see HttpServlet#HttpServlet()
     */
    public HallDetailServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

    /**
     * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
     */
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // TODO Auto-generated method stub
        try {
            TableStatusDao    dao       = new TableStatusDao();
            List<TableStatus> tableList = dao.findAll();
            for (TableStatus tableStatus : tableList) {
                System.out.println(tableStatus.getTableId()
                        + ":" + tableStatus.getGuestCount() + ":" + tableStatus.getTableStatus());
            }
            request.setAttribute("tableList", tableList);
            // JSPに処理を転送する
            request.getRequestDispatcher(
                    "/WEB-INF/views/tablelist.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            throw new ServletException(
                    "テーブル状態一覧を取得失敗しました。", e);
        }
    }