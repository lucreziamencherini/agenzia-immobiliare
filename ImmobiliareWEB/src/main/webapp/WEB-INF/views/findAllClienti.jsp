<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Lista Clienti</title>
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"
	rel="stylesheet">
</head>
<body class="bg-light">

	<div class="container mt-5 mb-5">
		<div class="card shadow p-4">

			<h1 class="text-center"
				style="font-family: Georgia, serif; color: #2c3e50; margin-bottom: 5px;">
				Lista Clienti</h1>
			<h2 class="text-center"
				style="font-family: 'Trebuchet MS', sans-serif; font-style: italic; font-size: 24px; color: #3498db; margin-top: 0;">
				Agenzia Immobiliare</h2>

			<hr>

			<c:if test="${not empty errore}">
				<div class="alert alert-danger">${errore}</div>
			</c:if>

			<div class="table-responsive">
				<table class="table table-striped table-hover table-bordered">
					<thead class="table-dark">
						<tr>
							<th>ID</th>
							<th>NOME</th>
							<th>COGNOME</th>
							<th>EMAIL</th>
							<th>PASSWORD</th>
							<th>TELEFONO</th>
							<th>RUOLO ID</th>
							<th>AZIONI</th>
						</tr>
					</thead>
					<tbody>
						<c:forEach var="utente" items="${lista}">
							<tr>
								<td>${utente.id}</td>
								<td>${utente.nome}</td>
								<td>${utente.cognome}</td>
								<td>${utente.email}</td>
								<td>${utente.password}</td>
								<td>${utente.telefono}</td>
								<td>${utente.ruolo_id}</td>
								<td>
									<form action="updateCliente" method="get">
										<input type="hidden" name="id" value="${utente.id}">
										<button type="submit" class="btn btn-success btn-sm">Modifica</button>
									</form>
								</td>
							</tr>
						</c:forEach>
					</tbody>
				</table>
			</div>

			<form action="${pageContext.request.contextPath}/amministratore/home"
				method="get" class="d-grid mt-3"
				style="max-width: 300px; margin: auto;">
				<button type="submit" class="btn btn-outline-secondary">Torna
					alla home</button>
			</form>

		</div>
	</div>

</body>
</html>