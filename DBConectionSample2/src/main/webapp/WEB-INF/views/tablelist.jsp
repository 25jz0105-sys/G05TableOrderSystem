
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
    		<a href="TableStatusServlet?page=table">テーブル状態</a>
   			<a href="HallDetailServlet?page=waiting">提供待ち</a>
    		<a href="HallDetailServlet?page=history">提供済み</a>
		</nav>
	
		<main>
			<c:when test="${param.page eq empty or param.page eq 'table'}"
				<section class="availableClass">
					<c:forEach var="table" items="${tableList }">
						<c:if test="${table.tableStatus eq '空席' }">
							<div class="tableRow">
								<span>テーブル番号:${table.tableId }</span>
								<form action="TableStatusServlet" method="post">
									<input type="hidden" name="tableId" value="${table.tableId}">
									<input type="number" name="guestCount" min="1" required>
									<button type="submit">人数を入力</button>
								
								</form>
							</div>
						</c:if>
					</c:forEach>
				</section>
				<section class="unavailableClass">
					<c:forEach var="table" items="${tableList }">
						<c:if test="${table.tableStatus eq '利用中' }">
							<div class="tableRow">
								<span>テーブル番号:${table.tableId }</span>
								<span>${table.tableStatus }</span>
								<span>人数:${table.guestCount }</span>
							</div>
						</c:if>
					</c:forEach>
				</section>
			</c:when>
			<c:when test="${param.page eq waiting }">
				<div>
					<div>
						<span>orderdetail.prodcutname</span><span>   orderdetail.productnumber</span>
						<span>orderdetail.tableid</span><span>orderdetail.date</span>
					</div>
					<div>
						<button type="submit">提供完了</button>
					</div>
				</div>
			</c:when>
			<c:when test="${param.page eq history}">
			</c:when>
		</main>
    


	</div>

</body>
</html>
