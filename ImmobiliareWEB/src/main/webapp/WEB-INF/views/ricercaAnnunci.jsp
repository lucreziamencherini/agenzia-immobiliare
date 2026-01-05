<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Ricerca Annunci</title>
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"
	rel="stylesheet">
</head>
<body class="bg-light">

	<div class="container mt-5 mb-5">
		<div class="card shadow p-4" style="max-width: 700px; margin: auto;">

			<h1 class="text-center"
				style="font-family: Georgia, serif; color: #2c3e50; margin-bottom: 5px;">
				Ricerca Annunci</h1>
			<h2 class="text-center"
				style="font-family: 'Trebuchet MS', sans-serif; font-style: italic; font-size: 24px; color: #3498db; margin-top: 0;">
				Agenzia Immobiliare</h2>

			<hr>

			<c:if test="${not empty errore}">
				<div class="alert alert-danger">${errore}</div>
			</c:if>

			<form action="ricercaAnnunci" method="post">

				<h5 style="color: #2c3e50;">Tipologia</h5>

				<div class="row">
					<div class="col-md-6 mb-3">
						<label class="form-label">Tipo di Annuncio</label> <select
							name="tipologia_annuncio_id" class="form-select">
							<option value="">-- Tutti --</option>
							<c:forEach var="tipo" items="${listaTipologiaAnnuncio}">
								<option value="${tipo.id}">${tipo.nome}</option>
							</c:forEach>
						</select>
					</div>

					<div class="col-md-6 mb-3">
						<label class="form-label">Tipo di Immobile</label> <select
							name="tipologia_immobile_id" class="form-select">
							<option value="">-- Tutti --</option>
							<c:forEach var="tipo" items="${listaTipologiaImmobile}">
								<option value="${tipo.id}">${tipo.nome}</option>
							</c:forEach>
						</select>
					</div>
				</div>

				<div class="mb-3">
					<label class="form-label">Città</label> <select name="citta_id"
						class="form-select">
						<option value="">-- Tutte --</option>
						<c:forEach var="citta" items="${listaCitta}">
							<option value="${citta.id}">${citta.nome}</option>
						</c:forEach>
					</select>
				</div>

				<hr>

				<h5 style="color: #2c3e50;">Prezzo</h5>

				<div class="row">
					<div class="col-md-6 mb-3">
						<label class="form-label">Da:</label> <input type="number"
							name="prezzo_min" placeholder="Min €" class="form-control">
					</div>

					<div class="col-md-6 mb-3">
						<label class="form-label">A:</label> <input type="number"
							name="prezzo_max" placeholder="Max €" class="form-control">
					</div>
				</div>

				<hr>



				<div class="row">
					<div class="col-md-6 mb-3">
						<label class="form-label">MQ minimi:</label> <input type="number"
							name="mq_min" placeholder="MQ" class="form-control">
					</div>

					<div class="col-md-6 mb-3">
						<label class="form-label">Stanze minime:</label> <input
							type="number" name="stanze_min" placeholder="Stanze"
							class="form-control">
					</div>
				</div>

				<hr>

				<h5 style="color: #2c3e50;">Caratteristiche</h5>

				<div class="row">
					<div class="col-md-6">
						<div class="form-check mb-2">
							<input type="checkbox" name="esiste_ascensore" value="1"
								class="form-check-input"> <label
								class="form-check-label">Con Ascensore</label>
						</div>

						<div class="form-check mb-2">
							<input type="checkbox" name="esiste_garage" value="1"
								class="form-check-input"> <label
								class="form-check-label">Con Garage</label>
						</div>

						<div class="form-check mb-2">
							<input type="checkbox" name="esiste_terrazzo" value="1"
								class="form-check-input"> <label
								class="form-check-label">Con Terrazzo</label>
						</div>
					</div>

					<div class="col-md-6">
						<div class="form-check mb-2">
							<input type="checkbox" name="esiste_posto_auto" value="1"
								class="form-check-input"> <label
								class="form-check-label">Con Posto Auto</label>
						</div>

						<div class="form-check mb-2">
							<input type="checkbox" name="senza_spese" value="1"
								class="form-check-input"> <label
								class="form-check-label">Senza Spese Aggiuntive</label>
						</div>
					</div>
				</div>

				<hr>



				<div class="row">
					<div class="col-md-6 mb-3">
						<label class="form-label">Zona:</label> <input type="text"
							name="zona" class="form-control">
					</div>

					<div class="col-md-6 mb-3">
						<label class="form-label">Titolo contiene:</label> <input
							type="text" name="titolo" class="form-control">
					</div>
				</div>

				<hr>

				<h5 style="color: #2c3e50;">Ordinamento</h5>

				<div class="mb-3">
					<select name="ordinamento" class="form-select">
						<option value="recente">Più recenti prima</option>
						<option value="vecchio">Meno recenti prima</option>
					</select>
				</div>

				<div class="d-grid mt-4">
					<button type="submit" class="btn btn-success btn-lg">
						Cerca</button>
				</div>

			</form>

			<form action="${pageContext.request.contextPath}/utente/home"
				method="get" class="d-grid mt-3">
				<button type="submit" class="btn btn-outline-secondary">
					Torna alla Home</button>
			</form>

		</div>
	</div>

</body>
</html>