<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
    
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>ダッシュボード</title>
    <link rel="stylesheet"-->
<!--          href="${pageContext.request.contextPath}/css/style.css">-->
</head>
<body>

    <h1>ダッシュボード</h1>
    <p><c:out value="${resultMessage}" /></p>
    <p><c:out value="[${loginId }][${loginUserName }][${loginUserRole }]"/></p> 
    <p>
        <a href="${pageContext.request.contextPath}/LoginServlet">
            ログイン画面
        </a>
    </p>
    <p>
        <a href="${pageContext.request.contextPath}/RegisterServlet">
            新規ユーザー登録
        </a>
    </p>
</body>
</html>
