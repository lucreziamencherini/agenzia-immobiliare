<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<html>
<head>
<meta charset="UTF-8">
<title>Home Amministratore</title>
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
				HOME AMMINISTRATORE</h1>
			<h2
				style="font-family: 'Trebuchet MS', sans-serif; font-style: italic; font-size: 24px; color: #3498db; margin-top: 0;">
				Agenzia Immobiliare</h2>

			<hr>

			<c:if test="${not empty errore}">
				<div class="alert alert-danger">${errore}</div>
			</c:if>

			<h5 class="text-start mt-3" style="color: #2c3e50;">Gestione
				Clienti</h5>

			<form action="insert" method="get" class="d-grid mb-2">
				<button type="submit" class="btn btn-primary">Inserisci
					Cliente</button>
			</form>

			<form action="findAllClienti" method="get" class="d-grid mb-2">
				<button type="submit" class="btn btn-primary">Visualizza/Modifica
					clienti</button>
			</form>



			<hr>

			<h5 class="text-start mt-3" style="color: #2c3e50;">Gestione
				Annunci</h5>

			<form action="inserisciAnnuncio" method="get" class="d-grid mb-2">
				<button type="submit" class="btn btn-success">Inserisci
					Annuncio</button>
			</form>

			<form action="listaAnnunci" method="get" class="d-grid mb-3">
				<button type="submit" class="btn btn-success">Visualizza
					Annunci</button>
			</form>

			<hr>



			<form action="updatePassword" method="get" class="d-grid mb-4">
				<button type="submit" class="btn btn-outline-secondary">Cambia
					Password</button>
			</form>


			<form action="${pageContext.request.contextPath}/" method="get"
				class="mt-3">
				<button type="submit" class="btn btn-outline-dark">Logout</button>
			</form>

		</div>
	</div>

</body>
</html>