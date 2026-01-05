<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Lista Annunci</title>
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"
	rel="stylesheet">
</head>
<body class="bg-light">

	<div class="container mt-5 mb-5">
		<div class="card shadow p-4">

			<h1 class="text-center"
				style="font-family: Georgia, serif; color: #2c3e50; margin-bottom: 5px;">
				Lista Annunci</h1>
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
							<th>Titolo</th>
							<th>Prezzo</th>
							<th>Zona</th>
							<th>Visualizzazioni</th>
							<th>Stato</th>
							<th>Azioni</th>
						</tr>
					</thead>
					<tbody>
						<c:forEach var="annuncio" items="${annunci}">
							<tr>
								<td>${annuncio.id}</td>
								<td>${annuncio.titolo}</td>
								<td>€ ${annuncio.prezzo}</td>
								<td>${annuncio.zona}</td>
								<td>${annuncio.numero_visualizzazioni}</td>
								<td><c:choose>
										<c:when test="${annuncio.data_rimozione != null}">
											<span class="badge bg-danger">Venduto/Affittato</span>
										</c:when>
										<c:otherwise>
											<span class="badge bg-success">Disponibile</span>
										</c:otherwise>
									</c:choose></td>
								<td>
									<form action="dettaglioAnnuncio" method="get"
										style="display: inline;">
										<input type="hidden" name="id" value="${annuncio.id}">
										<button type="submit" class="btn btn-primary btn-sm">
											Dettaglio</button>
									</form>

									<form action="modificaAnnuncio" method="get"
										style="display: inline;">
										<input type="hidden" name="id" value="${annuncio.id}">
										<button type="submit" class="btn btn-success btn-sm">
											Modifica</button>
									</form> <c:if test="${annuncio.data_rimozione == null}">
									
									
									
									
										<form action="vendutoAffittato" method="post"
											style="display: inline;">
											<input type="hidden" name="id" value="${annuncio.id}">
											<button type="submit" class="btn btn-warning btn-sm">Venduto/
												Affittato</button>
										</form>
									</c:if>

									<form action="eliminaAnnuncio" method="post"
										style="display: inline;">
										<input type="hidden" name="id" value="${annuncio.id}">
										<button type="submit" onclick="return confirm('Sei sicuro?')"
											class="btn btn-danger btn-sm">Elimina</button>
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
				<button type="submit" class="btn btn-outline-secondary">
					Torna alla Home</button>
			</form>

		</div>
	</div>

</body>
</html>