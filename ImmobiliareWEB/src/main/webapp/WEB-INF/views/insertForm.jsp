<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%> <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Inserisci Cliente</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

<div class="container mt-5">
    <div class="card shadow p-4" style="max-width: 500px; margin: auto;">

        <h1 class="text-center" style="font-family: Georgia, serif; color: #2c3e50; margin-bottom: 5px;">
           Inserisci Cliente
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

       <form action="${pageContext.request.contextPath}/amministratore/insert" method="post" class="mt-3">

            <div class="mb-3">
                <label class="form-label">Nome</label>
                <input type="text" name="nome" class="form-control">
            </div>

            <div class="mb-3">
                <label class="form-label">Cognome</label>
                <input type="text" name="cognome" class="form-control">
            </div>

            <div class="mb-3">
                <label class="form-label">Email</label>
                <input type="text" name="email" class="form-control">
            </div>

            <div class="mb-3">
                <label class="form-label">Password</label>
                <input type="password" name="password" class="form-control">
            </div>

            <div class="mb-3">
                <label class="form-label">Telefono</label>
                <input type="text" name="telefono" class="form-control">
            </div>

            <input type="hidden" name="ruolo_id" value="2">

            <div class="d-grid mt-4">
                <button type="submit" class="btn btn-primary btn-lg">Salva</button>
            </div>

        </form>

        <form action="${pageContext.request.contextPath}/amministratore/home" method="get" class="mt-3">
            <div class="d-grid">
                <button type="submit" class="btn btn-outline-secondary">Torna indietro</button>
            </div>
        </form>

    </div>
</div>

</body>
</html>