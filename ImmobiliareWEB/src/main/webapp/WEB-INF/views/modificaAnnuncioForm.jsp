<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Modifica Annuncio</title>
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"
	rel="stylesheet">
</head>
<body class="bg-light">

	<div class="container mt-5 mb-5">
		<div class="card shadow p-4" style="max-width: 600px; margin: auto;">

			<h1 class="text-center"
				style="font-family: Georgia, serif; color: #2c3e50; margin-bottom: 5px;">
				Modifica Annuncio</h1>
			<h2 class="text-center"
				style="font-family: 'Trebuchet MS', sans-serif; font-style: italic; font-size: 24px; color: #3498db; margin-top: 0;">
				Agenzia Immobiliare</h2>

			<hr>
			
			
			<c:if test="${not empty errore}">
				<div class="alert alert-danger">${errore}</div>
			</c:if>
			
			
			<form action="modificaAnnuncio" method="post">
				<input type="hidden" name="id" value="${annuncio.id}"> <input
					type="hidden" name="utente_id" value="${annuncio.utente_id}">

				<h5 style="color: #2c3e50;">Dati Principali</h5>

				<div class="mb-3">
					<label class="form-label">Titolo:</label> <input type="text"
						name="titolo" value="${annuncio.titolo}" 
						class="form-control">
				</div>

				<div class="mb-3">
					<label class="form-label">Tipologia Annuncio:</label> <select
						name="tipologia_annuncio_id"  class="form-select">
						<c:forEach var="tipo" items="${tipologiaAnnuncio}">
							<option value="${tipo.id}"
								${annuncio.tipologia_annuncio_id == tipo.id ? 'selected' : ''}>${tipo.nome}</option>
						</c:forEach>
					</select>
				</div>

				<div class="mb-3">
					<label class="form-label">Tipologia Immobile:</label> <select
						name="tipologia_immobile_id"  class="form-select">
						<c:forEach var="tipo" items="${tipologiaImmobile}">
							<option value="${tipo.id}"
								${annuncio.tipologia_immobile_id == tipo.id ? 'selected' : ''}>${tipo.nome}</option>
						</c:forEach>
					</select>
				</div>

				<div class="mb-3">
					<label class="form-label">Città:</label> <select name="citta_id"
						 class="form-select">
						<c:forEach var="c" items="${citta}">
							<option value="${c.id}"
								${annuncio.citta_id == c.id ? 'selected' : ''}>${c.nome}</option>
						</c:forEach>
					</select>
				</div>

				<div class="mb-3">
					<label class="form-label">Prezzo (€):</label> <input type="number"
						name="prezzo" value="${annuncio.prezzo}"
						class="form-control">
				</div>

				<div class="mb-3">
					<label class="form-label">Zona:</label> <input type="text"
						name="zona" value="${annuncio.zona}" class="form-control">
				</div>

				<div class="mb-3">
					<label class="form-label">Descrizione:</label>
					<textarea name="descrizione" rows="4" class="form-control">${annuncio.descrizione}</textarea>
				</div>

				<hr>

				<h5 style="color: #2c3e50;">Caratteristiche</h5>

				<div class="row">
					<div class="col-md-6 mb-3">
						<label class="form-label">Metri Quadrati:</label> <input
							type="number" name="mq" value="${annuncio.mq}"
							class="form-control">
					</div>

					<div class="col-md-6 mb-3">
						<label class="form-label">Numero Stanze:</label> <input
							type="number" name="numero_stanze"
							value="${annuncio.numero_stanze}" class="form-control">
					</div>
				</div>

				<div class="row">
					<div class="col-md-6 mb-3">
						<label class="form-label">Piano:</label> <input type="number"
							name="piano" value="${annuncio.piano}" class="form-control">
					</div>

					<div class="col-md-6 mb-3">
						<label class="form-label">Ascensore:</label> <select
							name="esiste_ascensore" class="form-select">
							<option value="0"
								${annuncio.esiste_ascensore == 0 ? 'selected' : ''}>No</option>
							<option value="1"
								${annuncio.esiste_ascensore == 1 ? 'selected' : ''}>Sì</option>
						</select>
					</div>
				</div>

				<div class="row">
					<div class="col-md-6 mb-3">
						<label class="form-label">Garage:</label> <select
							name="esiste_garage" class="form-select">
							<option value="0"
								${annuncio.esiste_garage == 0 ? 'selected' : ''}>No</option>
							<option value="1"
								${annuncio.esiste_garage == 1 ? 'selected' : ''}>Sì</option>
						</select>
					</div>

					<div class="col-md-6 mb-3">
						<label class="form-label">Posto Auto Assegnato:</label> <select
							name="esiste_posto_auto_assegnato" class="form-select">
							<option value="0"
								${annuncio.esiste_posto_auto_assegnato == 0 ? 'selected' : ''}>No</option>
							<option value="1"
								${annuncio.esiste_posto_auto_assegnato == 1 ? 'selected' : ''}>Sì</option>
						</select>
					</div>
				</div>

				<div class="mb-3">
					<label class="form-label">Terrazzo:</label> <select
						name="esiste_terrazzo" class="form-select">
						<option value="0"
							${annuncio.esiste_terrazzo == 0 ? 'selected' : ''}>No</option>
						<option value="1"
							${annuncio.esiste_terrazzo == 1 ? 'selected' : ''}>Sì</option>
					</select>
				</div>

				<div class="mb-3">
					<label class="form-label">Spese Aggiuntive:</label>
					<textarea name="spese_aggiuntive" rows="2" class="form-control">${annuncio.spese_aggiuntive}</textarea>
				</div>

				<div class="d-grid mt-4">
					<button type="submit" class="btn btn-success btn-lg">Salva
						Modifiche</button>
				</div>

			</form>

			<form action="listaAnnunci" method="get" class="d-grid mt-3">
				<button type="submit" class="btn btn-outline-secondary">
					Annulla</button>
			</form>

		</div>
	</div>

</body>
</html>