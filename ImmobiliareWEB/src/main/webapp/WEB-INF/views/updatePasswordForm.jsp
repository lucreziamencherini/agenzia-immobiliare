<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%> <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Cambio Password</title>
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"
	rel="stylesheet">
</head>
<body class="bg-light">

	<div class="container mt-5">
		<div class="card shadow p-4" style="max-width: 450px; margin: auto;">

			<h1 class="text-center"
				style="font-family: Georgia, serif; color: #2c3e50; margin-bottom: 5px;">
				Cambia Password</h1>
			<h2 class="text-center"
				style="font-family: 'Trebuchet MS', sans-serif; font-style: italic; font-size: 24px; color: #3498db; margin-top: 0;">
				Agenzia Immobiliare</h2>

			<hr>
			<c:if test="${not empty errore}">
				<div class="alert alert-danger">${errore}</div>
			</c:if>
			<form action="updatePassword" method="post">

				<input type="hidden" name="id" value="${sessionScope.utente.id}">

				<div class="mb-3">
					<label class="form-label">Nuova Password:</label> <input
						type="password" name="password" class="form-control">
				</div>

				<div class="d-grid mt-4">
					<button type="submit" class="btn btn-success btn-lg">Salva
						Nuova Password</button>
				</div>

			</form>

			<div class="d-grid mt-3">
				<a href="home" class="btn btn-outline-secondary"> Torna alla
					Home</a>
			</div>

		</div>
	</div>

</body>
</html>