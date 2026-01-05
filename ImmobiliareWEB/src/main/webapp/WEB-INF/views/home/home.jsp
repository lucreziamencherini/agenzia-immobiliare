<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>PAGINA HOME</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

<div class="container mt-5">
    <div class="card shadow p-4 text-center">
        
        <h1 style="font-family: Georgia, serif; color: #2c3e50; margin-bottom: 0;">
            Benvenuto
        </h1>
        <h2 style="font-family: 'Trebuchet MS', sans-serif; font-style: italic; font-size: 45px; color: #3498db; margin-top: 0;">
            Agenzia Immobiliare
        </h2>
        
        <p class="text-muted">Cosa vuoi fare?</p>
        
        <div class="d-flex justify-content-center gap-3 mt-4">
            <form action="${pageContext.request.contextPath}/registrazione" method="get">
                <button type="submit" class="btn btn-success btn-lg">Registrati</button>
            </form>
            
            <form action="${pageContext.request.contextPath}/login/enter" method="get">
                <button type="submit" class="btn btn-primary btn-lg">Accedi</button>
            </form>
        </div>
    </div>
</div>

</body>
</html>