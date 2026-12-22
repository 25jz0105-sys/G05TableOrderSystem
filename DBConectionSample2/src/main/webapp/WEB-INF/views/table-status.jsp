
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>テーブル管理</title>

<link rel="stylesheet"
    href="${pageContext.request.contextPath}/css/table-status.css">
</head>

<body>

<div class="container">

    <header class="page-header">
        <div>
            <h1>テーブル管理</h1>
            <p>各テーブルの利用状況を確認できます。</p>
        </div>

        <button onclick="location.reload()">更新</button>
    </header>

    <!-- 状態統計 -->
    <section class="summary">

        <div class="summary-card">
            <span>総テーブル数</span>
            <strong><c:out value="${tableList.size()}"/></strong>
        </div>

        <div class="summary-card available">
            <span>空席</span>
            <strong>${emptyCount}</strong>
        </div>

        <div class="summary-card occupied">
            <span>利用中</span>
            <strong>${occupiedCount}</strong>
        </div>

    </section>

    <!-- テーブル一覧 -->
    <section class="table-section">

        <h2>テーブル一覧</h2>

        <div class="table-grid">

            <c:forEach var="table" items="${tableList}">

                <div class="table-card">

                    <div class="table-top">
                        <h3>Table ${table.id}</h3>

                        <span class="status">
                            <c:out value="${table.tableStatus}"/>
                        </span>
                    </div>

                    <div class="table-icon">
                        <span>♟</span>
                    </div>

                    <div class="table-bottom">
                        <c:choose>
                            <c:when test="${table.tableStatus == '空席'}">
                                <span class="available-text">空席</span>
                            </c:when>

                            <c:when test="${table.tableStatus == '利用中'}">
                                <span class="occupied-text">利用中</span>
                            </c:when>

                            <c:otherwise>
                                <span>
                                    <c:out value="${table.tableStatus}"/>
                                </span>
                            </c:otherwise>
                        </c:choose>
                    </div>

                </div>

            </c:forEach>

        </div>

        <c:if test="${empty tableList}">
            <p class="empty-message">
                テーブル情報がありません。
            </p>
        </c:if>

    </section>

</div>

</body>
</html>
