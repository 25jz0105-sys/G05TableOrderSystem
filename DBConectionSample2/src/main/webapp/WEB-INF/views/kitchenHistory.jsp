<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>キッチン注文歴史</title>
<link rel="stylesheet"
      href="${pageContext.request.contextPath}/css/kitchen-history.css">
</head>
<body>

    <div class="page-header">
        <h2>注文歴史</h2>
        <a class="back-button"
           href="${pageContext.request.contextPath}/KitchenServlet">
            キッチン画面へ戻る
        </a>
    </div>

    <div class="history-list">

        <c:if test="${empty orderList}">
            <p class="empty-message">歴史注文はありません。</p>
        </c:if>

        <c:forEach var="detail" items="${orderList}">
            <div class="history-card">

                <div class="card-header">
                    <h3>${detail.productName}</h3>
                    <span class="quantity">
                        数量：${detail.quantity}
                    </span>
                </div>

                <div class="card-info">
                    <span>テーブル：${detail.tableNumber}</span>
                    <span>受付順：${detail.id}</span>
                    <span class="status">
                        状態：${detail.status}
                    </span>
                </div>

            </div>
        </c:forEach>

    </div>

</body>
</html>