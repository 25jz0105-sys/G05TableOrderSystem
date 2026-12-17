<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>キッチン注文歴史</title>
</head>
<body>
<h2>注文歴史</h2>
<a href="${pageContext.request.contextPath}/KitchenServlet">キッチン画面へ戻る</a>
<br>
<c:forEach var="detail" items="${orderList}">
<table border="1" width="100%">
	<tr>
		<th>
			${detail.productName}
		</th>
		<th>
		数量：${detail.quantity}
		</th>
	</tr>
	<tr>
		<td>テーブル: ${detail.tableNumber})</td>
		<td>受付順:${detail.id}</td>
		<td>状態:${detail.status}</td>
	</tr>
</table>
<c:if test="${empty orderList}">
        <p>歴史注文はありません。</p>
    </c:if>
</c:forEach>
</body>
</html>