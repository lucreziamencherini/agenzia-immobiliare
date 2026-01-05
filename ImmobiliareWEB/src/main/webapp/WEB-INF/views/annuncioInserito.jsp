<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>ANNUNCIO INSERITO</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

<div class="container mt-5">
    <div class="card shadow p-4 text-center" style="max-width: 500px; margin: auto;">

        <h1 style="font-family: Georgia, serif; color: #2c3e50; margin-bottom: 5px;">
            Annuncio inserito con successo!
        </h1>
        <h2 style="font-family: 'Trebuchet MS', sans-serif; font-style: italic; font-size: 24px; color: #3498db; margin-top: 0;">
            Agenzia Immobiliare
        </h2>

        <hr>

        <form action="${pageContext.request.contextPath}/amministratore/listaAnnunci" method="get" class="d-grid mb-2">
            <button type="submit" class="btn btn-success btn-lg">Vai alla lista annunci</button>
        </form>

        <form action="${pageContext.request.contextPath}/amministratore/home" method="get" class="d-grid">
            <button type="submit" class="btn btn-outline-secondary">Torna alla Home

    </div>
</div>

</body>
</html>