
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!--<link rel="stylesheet"href="${pageContext.request.contextPath}/css/kitchen.css">-->

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>厨房管理</title>
</head>

<body>

    <div class="header">

        <button class="active" type="button">
            注文受け済み
        </button>

        <button type="button">
            調理済み
        </button>

        <button type="button">
            <a href="${pageContext.request.contextPath}/KitchenHistoryServlet">
			    注文歴史
			</a>
        </button>

    </div>

    <div align="right">

        <a href="${pageContext.request.contextPath}/KitchenServlet?sort=product">
            商品数順
        </a>

        <a href="${pageContext.request.contextPath}/KitchenServlet?sort=time">
            時間順
        </a>

    </div>

    <br>

    <c:choose>

        <%-- 時間順：每筆訂單獨立顯示 --%>
        <c:when test="${sort == 'time'}">

            <c:forEach var="detail" items="${orderList}">

                <table border="1" width="100%">

                    <tr>
                        <th align="left">
                            ${detail.productName}
                        </th>

                        <th>
                            数量： ${detail.quantity}
                        </th>
                    </tr>

                    <tr>
                        <td>
                            テーブル：${detail.tableNumber}
                        </td>

<!--                        <td>-->
<!--                            受付順 ID：${detail.id}-->
<!--                        </td>-->

                        <td>

                            <c:choose>

                                <c:when test="${detail.status == '調理待ち'}">

                                    <form action="${pageContext.request.contextPath}/KitchenServlet"
                                          method="post">

                                        <input type="hidden"
                                               name="detailId"
                                               value="${detail.id}">

                                        <input type="hidden"
                                               name="sort"
                                               value="${sort}">

                                        <button type="submit">
                                            調理開始
                                        </button>

                                    </form>

                                </c:when>

                                <c:when test="${detail.status == '調理中'}">

                                    <form action="${pageContext.request.contextPath}/KitchenServlet"
                                          method="post">

                                        <input type="hidden"
                                               name="detailId"
                                               value="${detail.id}">

                                        <input type="hidden"
                                               name="sort"
                                               value="${sort}">

                                        <button type="submit">
                                            調理済み
                                        </button>

                                    </form>

                                </c:when>

                                <c:when test="${detail.status == '調理済み'}">
                                    調理済み
                                </c:when>

                                <c:otherwise>
                                    ${detail.status}
                                </c:otherwise>

                            </c:choose>

                        </td>
                    </tr>

                </table>

                <br>

            </c:forEach>

        </c:when>


        <%-- 商品数順：保留原本商品分組設計 --%>
        <c:otherwise>

            <c:forEach var="group" items="${productGroups}">

                <table border="1" width="100%">

                    <tr>
                        <th align="left">
                            ${group.productName}
                        </th>

                        <th>
                            全体： ${group.totalQuantity}
                        </th>
                    </tr>

                </table>

                <c:forEach var="detail" items="${group.details}">

                    <table border="1" width="100%">

                        <tr>

                            <td>
                                テーブル：${detail.tableNumber}
                            </td>

                            <td>
                                数量： ${detail.quantity}
                            </td>

                            <td>

                                <c:choose>

                                    <c:when test="${detail.status == '調理待ち'}">

                                        <form action="${pageContext.request.contextPath}/KitchenServlet"
                                              method="post">

                                            <input type="hidden"
                                                   name="detailId"
                                                   value="${detail.id}">

                                            <input type="hidden"
                                                   name="sort"
                                                   value="${sort}">

                                            <button type="submit">
                                                調理開始
                                            </button>

                                        </form>

                                    </c:when>

                                    <c:when test="${detail.status == '調理中'}">

                                        <form action="${pageContext.request.contextPath}/KitchenServlet"
                                              method="post">

                                            <input type="hidden"
                                                   name="detailId"
                                                   value="${detail.id}">

                                            <input type="hidden"
                                                   name="sort"
                                                   value="${sort}">

                                            <button type="submit">
                                                調理済み
                                            </button>

                                        </form>

                                    </c:when>

                                    <c:when test="${detail.status == '調理済み'}">
                                        調理済み
                                    </c:when>

                                    <c:otherwise>
                                        ${detail.status}
                                    </c:otherwise>

                                </c:choose>

                            </td>

                        </tr>

                    </table>

                </c:forEach>

                <br>

            </c:forEach>

        </c:otherwise>

    </c:choose>




<!--<script src="${pageContext.request.contextPath}/js/glass.js"></script>-->

</body>
</html>
