<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Home Cliente</title>
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"
	rel="stylesheet">
</head>
<body class="bg-light">

	<div class="container mt-5">
		<div class="card shadow p-4 text-center"
			style="max-width: 500px; margin: auto;">

			<h1
				style="font-family: Georgia, serif; color: #2c3e50; margin-bottom: 5px;">
				HOME CLIENTE</h1>
			<h2
				style="font-family: 'Trebuchet MS', sans-serif; font-style: italic; font-size: 24px; color: #3498db; margin-top: 0;">
				Agenzia Immobiliare</h2>

			<hr>

			<c:if test="${not empty errore}">
				<div class="alert alert-danger">${errore}</div>
			</c:if>

			<form action="listaAnnunciCliente" method="get" class="d-grid mb-2">
				<button type="submit" class="btn btn-primary">I miei
					Annunci</button>
			</form>

			<form action="updatePassword" method="get" class="d-grid mb-4">
				<button type="submit" class="btn btn-outline-secondary">Cambia
					Password</button>
			</form>

			<hr>

			<form action="${pageContext.request.contextPath}/" method="get"
				class="d-grid">
				<button type="submit" class="btn btn-outline-dark">Logout</button>
			</form>

		</div>
	</div>

</body>
</html>