<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isErrorPage="true" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Erreur — Concessionnaire Automobile</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 0; background: #f4f6f9; color: #222; }
        header { background: #1e3a5f; color: #fff; padding: 16px 32px; }
        header h1 { margin: 0; font-size: 20px; }
        .container { max-width: 600px; margin: 40px auto; background: #fff; padding: 28px; border-radius: 8px; box-shadow: 0 2px 6px rgba(0,0,0,0.08); }
        h2 { margin-top: 0; color: #c53030; }
        a.btn { display: inline-block; margin-top: 16px; padding: 10px 16px; background: #1e3a5f; color: #fff; text-decoration: none; border-radius: 4px; }
    </style>
</head>
<body>
<header>
    <h1>Concessionnaire Automobile</h1>
</header>
<div class="container">
    <h2>Une erreur est survenue</h2>
    <p>
        <strong>Code HTTP :</strong>
        <c:out value="${requestScope['jakarta.servlet.error.status_code']}" default="Inconnu"/>
    </p>
    <c:if test="${not empty requestScope['jakarta.servlet.error.message']}">
        <p>
            <strong>Message :</strong>
            <c:out value="${requestScope['jakarta.servlet.error.message']}"/>
        </p>
    </c:if>
    <a class="btn" href="${pageContext.request.contextPath}/vitrine">Retour à la vitrine</a>
</div>
</body>
</html>
