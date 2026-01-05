<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>CLIENTE Modificato</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

<div class="container mt-5">
    <div class="card shadow p-4" style="max-width: 500px; margin: auto;">

        <h1 class="text-center" style="font-family: Georgia, serif; color: #2c3e50; margin-bottom: 5px;">
           CLIENTE MODIFICATO!
        </h1>
        <h2 class="text-center" style="font-family: 'Trebuchet MS', sans-serif; font-style: italic; font-size: 24px; color: #3498db; margin-top: 0;">
            Agenzia Immobiliare
        </h2>

        <hr>

     

        <form action="${pageContext.request.contextPath}/amministratore/home" method="get" class="d-grid">
            <button type="submit" class="btn btn-outline-secondary">Torna alla home</button>
        </form>

    </div>
</div>

</body>
</html>