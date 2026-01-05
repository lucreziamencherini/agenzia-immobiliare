<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%> <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Risultati Ricerca</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

<div class="container mt-5 mb-5">
    <div class="card shadow p-4">

        <h1 class="text-center" style="font-family: Georgia, serif; color: #2c3e50; margin-bottom: 5px;">
            Risultati Ricerca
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

        <c:if test="${empty risultatiRicerca}">
            <div class="alert alert-warning text-center">
                Nessun annuncio trovato con i criteri selezionati.
            </div>
        </c:if>

        <c:if test="${not empty risultatiRicerca}">
            <p class="text-center"><strong>Trovati ${risultatiRicerca.size()} annunci:</strong></p>

            <div class="table-responsive">
                <table class="table table-striped table-hover table-bordered">
                    <thead class="table-dark">
                        <tr>
                            <th>Titolo</th>
                            <th>Prezzo</th>
                            <th>Zona</th>
                            <th>MQ</th>
                            <th>Stanze</th>
                            <th>Azioni</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="annuncio" items="${risultatiRicerca}">
                            <tr>
                                <td>${annuncio.titolo}</td>
                                <td>€ ${annuncio.prezzo}</td>
                                <td>${annuncio.zona}</td>
                                <td>${annuncio.mq}</td>
                                <td>${annuncio.numero_stanze}</td>
                                <td>
                                    <form action="dettaglioAnnuncio" method="get" style="display:inline;">
                                        <input type="hidden" name="id" value="${annuncio.id}">
                                        <button type="submit" class="btn btn-primary btn-sm">Dettaglio Annuncio</button>
                                    </form>
                                </td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </div>
        </c:if>

        <hr>

        <div class="d-flex justify-content-center gap-2">
            <form action="ricercaAnnunci" method="get" style="display:inline;">
                <button type="submit" class="btn btn-success"> Nuova Ricerca</button>
            </form>

            <form action="${pageContext.request.contextPath}/utente/home" method="get" style="display:inline;">
                <button type="submit" class="btn btn-outline-secondary">Torna alla Home</button>
            </form>
        </div>

    </div>
</div>

</body>
</html>