<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%-- JSTL Coreライブラリを使用する --%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>商品一覧</title>
<style>
    .product-image {
        width: 200px;
        height:200px;
        object-fit: cover;
    }
</style>
</head>

<body>

<h1>商品一覧</h1>

<%-- 商品が存在しない場合 --%>
<c:if test="${empty productList}">
    <p>商品が登録されていません。</p>
</c:if>

<%-- 商品が存在する場合 --%>
<c:if test="${not empty productList}">
    <table border="1">
        <tr>
            <th>ID</th>
            <th>画像</th>
            <th>商品名</th>
            <th>価格</th>
            <th>登録日時</th>
        </tr>

        <c:forEach var="product" items="${productList}">
        <tr>
          <td>
            <c:out value="${product.id}"/>
          </td>
           
          <%-- 商品画像を表示する --%>
          <td>
            <c:choose>
              <%-- 画像URLが設定されている場合 --%>
              <c:when test="${not empty product.imageUrl}">
                <img src="${pageContext.request.contextPath}/images/${product.imageUrl}"
                     alt="<c:out value='${product.productName}'/>" class="product-image">
              </c:when>
              <%-- 画像URLが未設定の場合 --%>
              <c:otherwise>
                <span>画像なし</span>
              </c:otherwise>
            </c:choose>
          </td>
    
          <td>
            <c:out value="${product.productName}"/>
          </td>
           
          <td class="price">
            <fmt:formatNumber value="${product.price}" pattern="#,##0"/> 円
          </td>
    
          <td class="date">
            <c:if test="${not empty product.createDate}">
              <fmt:formatDate value="${product.createDate}" pattern="yyyy/MM/dd HH:mm"/>
            </c:if>
          </td>
        </tr>
      </c:forEach>

    </table>
</c:if>

</body>
</html>
