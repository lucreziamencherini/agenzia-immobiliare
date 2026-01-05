<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>

<html>
<head>
<meta charset="UTF-8">
<title>inserisci annuncio</title>
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"
	rel="stylesheet">
</head>
<body class="bg-light">

	<div class="container mt-5 mb-5">
		<div class="card shadow p-4" style="max-width: 600px; margin: auto;">

			<h1 class="text-center"
				style="font-family: Georgia, serif; color: #2c3e50; margin-bottom: 5px;">
				Inserisci nuovo annuncio</h1>
			<h2 class="text-center"
				style="font-family: 'Trebuchet MS', sans-serif; font-style: italic; font-size: 24px; color: #3498db; margin-top: 0;">
				Agenzia Immobiliare</h2>

			<hr>

			<c:if test="${not empty errore}">
				<div class="alert alert-danger">${errore}</div>
			</c:if>

			<form action="inserisciAnnuncio" method="post">

				<h5 style="color: #2c3e50;">DATI PRINCIPALI</h5>

				<div class="mb-3">
					<label class="form-label">Cliente proprietario:</label> <select
						id="utente_id" name="utente_id" required class="form-select">
						<c:forEach items="${clienti}" var="u">
							<c:if test="${u.ruolo_id == 2}">
								<option value="${u.id}">${u.nome}${u.cognome}</option>
							</c:if>
						</c:forEach>
					</select>
				</div>

				<div class="mb-3">
					<label class="form-label">Tipologia annuncio:</label> <select
						name="tipologia_annuncio_id" required class="form-select">
						<option value="">Vendita o Affitto</option>
						<c:forEach var="tipo" items="${tipologiaAnnuncio}">
							<option value="${tipo.id}">${tipo.nome}</option>
						</c:forEach>
					</select>
				</div>

				<div class="mb-3">
					<label class="form-label">Tipologia Immobile:</label> <select
						name="tipologia_immobile_id" required class="form-select">
						<option value="">seleziona tipologia</option>
						<c:forEach var="tipo" items="${tipologiaImmobile}">
							<option value="${tipo.id}">${tipo.nome}</option>
						</c:forEach>
					</select>
				</div>

				<div class="mb-3">
					<label class="form-label">Città:</label> <select name="citta_id"
						required class="form-select">
						<option value="">Seleziona Città</option>
						<c:forEach var="c" items="${citta}">
							<option value="${c.id}">${c.nome}</option>
						</c:forEach>
					</select>
				</div>

				<div class="mb-3">
					<label class="form-label">Titolo:</label> <input type="text"
						name="titolo" required class="form-control">
				</div>

				<div class="mb-3">
					<label class="form-label">Descrizione:</label>
					<textarea name="descrizione" rows="4" class="form-control"></textarea>
				</div>

				<div class="mb-3">
					<label class="form-label">Prezzo:</label> <input type="number"
						name="prezzo" required class="form-control"> <small
						class="text-muted">Inserisci il prezzo senza punti (es:
						150000 non 150.000)</small>
				</div>
				
				<div class="mb-3">
					<label class="form-label">Zona:</label> <input type="text"
						name="zona" class="form-control">
				</div>

				<hr>

				<h5 style="color: #2c3e50;">Caratteristiche:</h5>

				<div class="row">
					<div class="col-md-6 mb-3">
						<label class="form-label">Metri Quadrati:</label> <input
							type="number" name="mq" class="form-control">
					</div>

					<div class="col-md-6 mb-3">
						<label class="form-label">Numero Stanze:</label> <input
							type="number" name="numero_stanze" class="form-control">
					</div>
				</div>

				<div class="row">
					<div class="col-md-6 mb-3">
						<label class="form-label">Piano:</label> <input type="number"
							name="piano" class="form-control">
					</div>

					<div class="col-md-6 mb-3">
						<label class="form-label">Ascensore:</label> <select
							name="esiste_ascensore" class="form-select">
							<option value="0">No</option>
							<option value="1">Si</option>
						</select>
					</div>
				</div>

				<div class="row">
					<div class="col-md-6 mb-3">
						<label class="form-label">Garage:</label> <select
							name="esiste_garage" class="form-select">
							<option value="0">No</option>
							<option value="1">Si</option>
						</select>
					</div>

					<div class="col-md-6 mb-3">
						<label class="form-label">Posto Auto Assegnato:</label> <select
							name="esiste_posto_auto_assegnato" class="form-select">
							<option value="0">No</option>
							<option value="1">Si</option>
						</select>
					</div>
				</div>

				<div class="mb-3">
					<label class="form-label">Terrazzo:</label> <select
						name="esiste_terrazzo" class="form-select">
						<option value="0">No</option>
						<option value="1">Si</option>
					</select>
				</div>

				<div class="mb-3">
					<label class="form-label">Spese Aggiuntive:</label>
					<textarea name="spese_aggiuntive" rows="2" class="form-control"></textarea>
				</div>

				<div class="d-grid mt-4">
					<button type="submit" class="btn btn-success btn-lg">Salva
						Annuncio</button>
				</div>

			</form>

			<form action="${pageContext.request.contextPath}/amministratore/home"
				method="get" class="d-grid mt-3">
				<button type="submit" class="btn btn-outline-secondary">Torna
					alla home</button>
			</form>

		</div>
	</div>

</body>
</html>