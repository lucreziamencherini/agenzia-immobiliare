<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Dettaglio Annuncio</title>
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"
	rel="stylesheet">
</head>
<body class="bg-light">

	<div class="container mt-5 mb-5">
		<div class="card shadow p-4" style="max-width: 700px; margin: auto;">

			<h1 class="text-center"
				style="font-family: Georgia, serif; color: #2c3e50; margin-bottom: 5px;">
				Dettaglio Annuncio</h1>
			<h2 class="text-center"
				style="font-family: 'Trebuchet MS', sans-serif; font-style: italic; font-size: 24px; color: #3498db; margin-top: 0;">
				Agenzia Immobiliare</h2>

			<hr>
			
			<c:if test="${not empty errore}">
            <div class="alert alert-danger">
                ${errore}
            </div>
        </c:if>

			<h3 class="text-center" style="color: #2c3e50;">${annuncio.titolo}</h3>

			<c:if test="${annuncio.data_rimozione != null}">
				<div class="alert alert-danger text-center">
					<strong>VENDUTO/AFFITTATO il:</strong> ${annuncio.data_rimozione}
				</div>
			</c:if>

			<hr>
			

			<h5 style="color: #2c3e50;">Informazioni Generali</h5>
			<div class="row">
				<div class="col-md-6">
					<p>
						<strong>ID:</strong> ${annuncio.id}
					</p>
					<p>
						<strong>Prezzo:</strong> € ${annuncio.prezzo}
					</p>
					<p>
						<strong>Zona:</strong> ${annuncio.zona}
					</p>
				</div>
				<div class="col-md-6">
					<p>
						<strong>Data Pubblicazione:</strong>
						${annuncio.data_pubblicazione}
					</p>
					<p>
						<strong>Visualizzazioni:</strong>
						${annuncio.numero_visualizzazioni}
					</p>
				</div>
			</div>
			<p>
				<strong>Descrizione:</strong> ${annuncio.descrizione}
			</p>

			<hr>


			<div class="row">
				<div class="col-md-6">
					<p>
						<strong>Metri Quadrati:</strong> ${annuncio.mq}
					</p>
					<p>
						<strong>Numero Stanze:</strong> ${annuncio.numero_stanze}
					</p>
					<p>
						<strong>Piano:</strong> ${annuncio.piano}
					</p>
					<p>
						<strong>Ascensore:</strong> ${annuncio.esiste_ascensore == 1 ? 'Sì' : 'No'}
					</p>
				</div>
				<div class="col-md-6">
					<p>
						<strong>Garage:</strong> ${annuncio.esiste_garage == 1 ? 'Sì' : 'No'}
					</p>
					<p>
						<strong>Posto Auto:</strong>
						${annuncio.esiste_posto_auto_assegnato == 1 ? 'Sì' : 'No'}
					</p>
					<p>
						<strong>Terrazzo:</strong> ${annuncio.esiste_terrazzo == 1 ? 'Sì' : 'No'}
					</p>
				</div>
			</div>

			<c:if
				test="${annuncio.spese_aggiuntive != null && annuncio.spese_aggiuntive != ''}">
				<p>
					<strong>Spese Aggiuntive:</strong> ${annuncio.spese_aggiuntive}
				</p>
			</c:if>

			<hr>

			<h5 style="color: #2c3e50;">CLIENTE PROPRIETARIO</h5>
			<p>
				<strong>Nome:</strong> ${cliente.nome} ${cliente.cognome}
			</p>
			<p>
				<strong>Email:</strong> ${cliente.email}
			</p>
			<p>
				<strong>Telefono:</strong> ${cliente.telefono}
			</p>

			<hr>

			<div class="d-flex justify-content-center gap-2">
				<form action="listaAnnunci" method="get" style="display: inline;">
					<button type="submit" class="btn btn-success">Torna alla
						Lista</button>
				</form>

				<form
					action="${pageContext.request.contextPath}/amministratore/home"
					method="get" style="display: inline;">
					<button type="submit" class="btn btn-outline-secondary">
						Torna alla Home</button>
				</form>
			</div>

		</div>
	</div>

</body>
</html>