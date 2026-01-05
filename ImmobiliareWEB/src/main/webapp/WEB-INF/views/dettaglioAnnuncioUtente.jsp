<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%> <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Dettaglio Annuncio</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

<div class="container mt-5 mb-5">
    <div class="card shadow p-4" style="max-width: 700px; margin: auto;">

        <h1 class="text-center" style="font-family: Georgia, serif; color: #2c3e50; margin-bottom: 5px;">
            Dettaglio Annuncio
        </h1>
        <h2 class="text-center" style="font-family: 'Trebuchet MS', sans-serif; font-style: italic; font-size: 24px; color: #3498db; margin-top: 0;">
            Agenzia Immobiliare
        </h2>

        <hr>
        
        <c:if test="${not empty errore}">
            <div class="alert alert-danger">
                ${errore}
            </div>
        </c:if>

        <h5 style="color: #2c3e50;"> Informazioni Generali</h5>
        <div class="row">
            <div class="col-md-6">
                <p><strong>Prezzo:</strong> € ${annuncioDettaglio.prezzo}</p>
                <p><strong>Zona:</strong> ${annuncioDettaglio.zona}</p>
            </div>
            <div class="col-md-6">
                <p><strong>Descrizione:</strong> ${annuncioDettaglio.descrizione}</p>
            </div>
        </div>

        <hr>

        <h5 style="color: #2c3e50;"> Caratteristiche</h5>
        <div class="row">
            <div class="col-md-4">
                <p><strong>Superficie:</strong> ${annuncioDettaglio.mq} mq</p>
            </div>
            <div class="col-md-4">
                <p><strong>Numero Stanze:</strong> ${annuncioDettaglio.numero_stanze}</p>
            </div>
            <div class="col-md-4">
                <p><strong>Piano:</strong> ${annuncioDettaglio.piano}</p>
            </div>
        </div>

        <hr>

       
        <div class="row">
            <div class="col-md-6">
                <p><strong>Ascensore:</strong>
                    <c:choose>
                        <c:when test="${annuncioDettaglio.esiste_ascensore == 1}"><span class="badge bg-success">Sì</span></c:when>
                        <c:otherwise><span class="badge bg-secondary">No</span></c:otherwise>
                    </c:choose>
                </p>
                <p><strong>Garage:</strong>
                    <c:choose>
                        <c:when test="${annuncioDettaglio.esiste_garage == 1}"><span class="badge bg-success">Sì</span></c:when>
                        <c:otherwise><span class="badge bg-secondary">No</span></c:otherwise>
                    </c:choose>
                </p>
            </div>
            <div class="col-md-6">
                <p><strong>Terrazzo:</strong>
                    <c:choose>
                        <c:when test="${annuncioDettaglio.esiste_terrazzo == 1}"><span class="badge bg-success">Sì</span></c:when>
                        <c:otherwise><span class="badge bg-secondary">No</span></c:otherwise>
                    </c:choose>
                </p>
                <p><strong>Posto Auto:</strong>
                    <c:choose>
                        <c:when test="${annuncioDettaglio.esiste_posto_auto_assegnato == 1}"><span class="badge bg-success">Sì</span></c:when>
                        <c:otherwise><span class="badge bg-secondary">No</span></c:otherwise>
                    </c:choose>
                </p>
            </div>
        </div>

        <c:if test="${annuncioDettaglio.spese_aggiuntive != null and annuncioDettaglio.spese_aggiuntive != ''}">
            <hr>
            <h5 style="color: #2c3e50;"> Spese Aggiuntive</h5>
            <p>${annuncioDettaglio.spese_aggiuntive}</p>
        </c:if>

        <hr>

        <div class="text-muted text-center">
            <p><em> Data pubblicazione: ${annuncioDettaglio.data_pubblicazione}</em></p>
            <p><em> Visualizzazioni: ${annuncioDettaglio.numero_visualizzazioni}</em></p>
        </div>

        

        <div class="d-flex justify-content-center gap-2">
            <form action="ricercaAnnunci" method="get" style="display:inline;">
                <button type="submit" class="btn btn-success"> Torna alla Ricerca</button>
            </form>

            <form action="${pageContext.request.contextPath}/utente/home" method="get" style="display:inline;">
                <button type="submit" class="btn btn-outline-secondary"> Torna alla Home</button>
            </form>
        </div>

    </div>
</div>

</body>
</html>