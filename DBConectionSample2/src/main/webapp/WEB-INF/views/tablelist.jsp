
<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>テーブル状態一覧</title>
</head>

<body>
	
	<div class="container">
		<header>
			<h1>テーブル状態一覧</h1>
		</header>
	
    	<nav>
    		<a href="a">テーブル状態</a>
    		<a href="a">提供待ち</a>
    		<a href="a">提供済み</a>
    	</nav>
	
		<main>
			<section class="availableClass">
				<c:forEach var="table" items="${tableList }">
					<c:if test="${table.tableStatus eq '空席' }">
						<div class="tableRow">
							<span>テーブル番号:${table.tableNo }</span>
							<button type="button">人数を入力する</button>
						</div>
					</c:if>
				</c:forEach>
			</section>
			<section class="unavailableClass">
				<c:forEach var="table" items="${tableList }">
					<c:if test="${table.tableStatus eq '利用中' }">
						<div class="tableRow">
							<span>テーブル番号:${table.tableNo }</span>
							<span>${table.tableStatus }</span>
							<span>人数:${table.guestCount }</span>
						</div>
					</c:if>
				</c:forEach>
			</section>
		</main>
    


	</div>

</body>
</html>
