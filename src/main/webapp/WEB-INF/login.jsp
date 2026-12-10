<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Connexion — Concessionnaire Automobile</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 0; background: #f4f6f9; color: #222; }
        header { background: #1e3a5f; color: #fff; padding: 16px 32px; display: flex; justify-content: space-between; align-items: center; }
        header h1 { margin: 0; font-size: 20px; }
        nav a { color: #fff; text-decoration: none; margin-left: 16px; font-weight: bold; }
        .container { max-width: 440px; margin: 40px auto; background: #fff; padding: 28px; border-radius: 8px; box-shadow: 0 2px 6px rgba(0,0,0,0.08); }
        h2 { margin-top: 0; color: #1e3a5f; }
        label { display: block; margin-top: 12px; font-weight: bold; }
        input[type="email"], input[type="password"] { width: 100%; padding: 10px; margin-top: 6px; border: 1px solid #cbd5e0; border-radius: 4px; box-sizing: border-box; }
        button { width: 100%; margin-top: 18px; padding: 10px; background: #1e3a5f; color: #fff; border: none; border-radius: 4px; font-size: 15px; cursor: pointer; }
        button:hover { background: #2c5282; }
        .alert-err { padding: 10px 14px; background: #fed7d7; color: #822727; border-radius: 6px; margin-bottom: 14px; }
        .demo { margin-top: 20px; padding: 12px; background: #edf2f7; border-radius: 6px; font-size: 13px; }
    </style>
</head>
<body>
<header>
    <h1>Concessionnaire Automobile</h1>
    <nav>
        <a href="${pageContext.request.contextPath}/vitrine">Vitrine</a>
    </nav>
</header>

<div class="container">
    <h2>Connexion</h2>

    <c:if test="${not empty sessionScope.flashErr}">
        <div class="alert-err"><c:out value="${sessionScope.flashErr}"/></div>
        <c:remove var="flashErr" scope="session"/>
    </c:if>

    <form method="post" action="${pageContext.request.contextPath}/auth">
        <label for="email">Email</label>
        <input id="email" type="email" name="email" required placeholder="client@concession.ma"/>

        <label for="motDePasse">Mot de passe</label>
        <input id="motDePasse" type="password" name="motDePasse" required placeholder="••••••••"/>

        <button type="submit">Se connecter</button>
    </form>

    <div class="demo">
        <strong>Comptes de test :</strong><br/>
        Client : <code>client@concession.ma</code> / <code>client123</code><br/>
        Vendeur : <code>vendeur@concession.ma</code> / <code>vendeur123</code>
    </div>
</div>
</body>
</html>
