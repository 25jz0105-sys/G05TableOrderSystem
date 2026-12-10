package controller;

import java.io.IOException;
import java.sql.SQLException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import dao.UserDAO;
import logic.AuthLogic;
import model.User;

/**
 * Servlet implementation class LoginServlet
 */
@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    // パスワード照合用
    private final AuthLogic authLogic = new AuthLogic();

    // ユーザー情報取得用
    private final UserDAO userDAO = new UserDAO();

    /**
     * @see HttpServlet#HttpServlet()
     */
    public LoginServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

    /**
     * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
     */
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // 文字コードを設定
        request.setCharacterEncoding("UTF-8");

        // ログイン画面へ転送
        request.getRequestDispatcher(
                "/WEB-INF/views/login.jsp")
                .forward(request, response);
    }

    /**
     * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
     */
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // 文字コードを設定
        request.setCharacterEncoding("UTF-8");

        // セッションを取得（存在しない場合はnull）
        HttpSession session = request.getSession(false);

        String requestToken = request.getParameter("csrfToken");

        // フォームから入力値を取得
        String loginId  = request.getParameter("loginId");
        String password = request.getParameter("password");

        // 入力チェック
        if (loginId == null || loginId.isBlank()
                || password == null || password.isEmpty()) {

            showError(request, response,
                    "ログインIDとパスワードを入力してください。");
            return;
        }

        try {
            // ログインIDからユーザー情報を取得
            User user = userDAO.findByLoginId(loginId);
            System.out.print(loginId + ":" + user);
            // ユーザーが存在しない場合
            if (user == null) {
                showError(request, response,
                        "ログインIDまたはパスワードが違います。");
                return;
            }

            // アカウント状態を確認
            if (!"ACTIVE".equals(user.getStatus())) {
                showError(request, response,
                        "ユーザーが有効ではありません。");
                return;
            }

            // BCryptでパスワードを照合
            boolean matched = authLogic.checkPassword(
                    password, user.getPassword());

            if (!matched) {
                showError(request, response,
                        "ログインIDまたはパスワードが違います。。");
                return;
            }

            // パスワードハッシュはセッションに保存しない
            session.setAttribute("loginUserId", user.getId());
            session.setAttribute("loginId", user.getLoginId());
            session.setAttribute("loginUserName", user.getName());
            session.setAttribute("loginUserRole", user.getRole());

            // とりあえず dashbord.jspにフォワード
            request.setAttribute("resultMessage", "ログインに成功しました");
            request.getRequestDispatcher("/WEB-INF/views/dashboard.jsp")
                    .forward(request, response);

            return;

        } catch (SQLException e) {

            // DBエラーはログに記録し、利用者には詳細を見せない
            getServletContext().log("ログイン処理でDBエラーが発生しました。", e);

            response.sendError(
                    HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
        }
    }

    // エラーメッセージを設定してログイン画面へ戻す
    private void showError(HttpServletRequest request,
            HttpServletResponse response,
            String message)
            throws ServletException, IOException {

        request.setAttribute("errorMessage", message);
        request.getRequestDispatcher(
                "/WEB-INF/views/login.jsp")
                .forward(request, response);
    }

}
