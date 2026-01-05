<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login</title>
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"
	rel="stylesheet">
</head>
<body class="bg-light">

	<div class="container mt-5">
		<div class="card shadow p-4 text-center"
			style="max-width: 450px; margin: auto;">

			<h1
				style="font-family: Georgia, serif; color: #2c3e50; margin-bottom: 0;">
				Accedi</h1>
			<h2
				style="font-family: 'Trebuchet MS', sans-serif; font-style: italic; font-size: 30px; color: #3498db; margin-top: 0;">
				Agenzia Immobiliare</h2>

			<form method="post" class="text-start mt-4">

				<c:if test="${not empty errore}">
					<div class="alert alert-danger">${errore}</div>
				</c:if>


				<div class="mb-3">
					<label class="form-label">Email</label> <input type="text"
						name="email" class="form-control">
				</div>

				<div class="mb-3">
					<label class="form-label">Password</label> <input type="password"
						name="password" class="form-control">
				</div>

				<div class="d-grid gap-2 mt-4">
					<input type="submit" value="Accedi" class="btn btn-primary btn-lg">
				</div>
			</form>

			<form action="${pageContext.request.contextPath}/" method="get"
				class="mt-3">
				<button type="submit" class="btn btn-outline-secondary">Torna
					alla Home</button>
			</form>


		</div>
	</div>

</body>
</html>