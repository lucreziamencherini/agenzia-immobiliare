<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%> <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Modifica Utente</title>
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"
	rel="stylesheet">
</head>
<body class="bg-light">

	<div class="container mt-5">
		<div class="card shadow p-4" style="max-width: 500px; margin: auto;">

			<h1 class="text-center"
				style="font-family: Georgia, serif; color: #2c3e50; margin-bottom: 5px;">
				Modifica dati anagrafici cliente</h1>
			<h2 class="text-center"
				style="font-family: 'Trebuchet MS', sans-serif; font-style: italic; font-size: 24px; color: #3498db; margin-top: 0;">
				Agenzia Immobiliare</h2>

			<c:if test="${not empty errore}">
				<div class="alert alert-danger">${errore}</div>
			</c:if>

			<form action="updateCliente" method="post">
				<input type="hidden" name="id" value="${id}">

				<div class="mb-3">
					<label class="form-label">Nome</label> <input type="text"
						name="nome" class="form-control">
				</div>

				<div class="mb-3">
					<label class="form-label">Cognome</label> <input type="text"
						name="cognome" class="form-control">
				</div>


				<div class="d-grid mt-4">
					<button type="submit" class="btn btn-success btn-lg">Salva</button>
				</div>

			</form>

			<form action="${pageContext.request.contextPath}/amministratore/home"
				method="get" class="d-grid mt-3">
				<button type="submit" class="btn btn-outline-secondary">
					Torna alla home</button>
			</form>

		</div>
	</div>

</body>
</html>