<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Mes essais — Concessionnaire Automobile</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 0; background: #f4f6f9; color: #222; }
        header { background: #1e3a5f; color: #fff; padding: 16px 32px; display: flex; justify-content: space-between; align-items: center; }
        header h1 { margin: 0; font-size: 20px; }
        nav a { color: #fff; text-decoration: none; margin-left: 16px; font-weight: bold; }
        .container { max-width: 1000px; margin: 28px auto; background: #fff; padding: 24px; border-radius: 8px; box-shadow: 0 2px 6px rgba(0,0,0,0.08); }
        h2 { margin-top: 0; color: #1e3a5f; }
        table { width: 100%; border-collapse: collapse; margin-top: 16px; }
        th, td { padding: 12px 14px; border-bottom: 1px solid #e2e8f0; text-align: left; }
        th { background: #edf2f7; color: #2d3748; }
        .alert { padding: 12px 16px; border-radius: 6px; margin-bottom: 16px; }
        .alert-ok { background: #c6f6d5; color: #22543d; }
        .alert-err { background: #fed7d7; color: #822727; }
        .empty { padding: 24px; text-align: center; color: #666; }
    </style>
</head>
<body>
<header>
    <h1>Concessionnaire Automobile</h1>
    <nav>
        <a href="${pageContext.request.contextPath}/vitrine">Vitrine</a>
        <a href="${pageContext.request.contextPath}/mes-essais">Mes essais</a>
        <c:if test="${not empty sessionScope.utilisateur}">
            <span>(<c:out value="${sessionScope.utilisateur.nom}"/> - <c:out value="${sessionScope.utilisateur.role}"/>)</span>
            <a href="${pageContext.request.contextPath}/auth?action=logout">Déconnexion</a>
        </c:if>
    </nav>
</header>

<div class="container">
    <h2>
        <c:choose>
            <c:when test="${sessionScope.utilisateur.role == 'VENDEUR'}">Tous les essais planifiés</c:when>
            <c:otherwise>Mes demandes d'essai</c:otherwise>
        </c:choose>
    </h2>

    <c:if test="${not empty sessionScope.flashOk}">
        <div class="alert alert-ok"><c:out value="${sessionScope.flashOk}"/></div>
        <c:remove var="flashOk" scope="session"/>
    </c:if>
    <c:if test="${not empty sessionScope.flashErr}">
        <div class="alert alert-err"><c:out value="${sessionScope.flashErr}"/></div>
        <c:remove var="flashErr" scope="session"/>
    </c:if>

    <c:choose>
        <c:when test="${empty essais}">
            <p class="empty">Aucune demande d'essai enregistrée.</p>
        </c:when>
        <c:otherwise>
            <table>
                <thead>
                <tr>
                    <th>ID</th>
                    <th>Véhicule</th>
                    <th>Date souhaitée</th>
                    <th>Statut</th>
                    <c:if test="${sessionScope.utilisateur.role == 'VENDEUR'}">
                        <th>Client</th>
                    </c:if>
                </tr>
                </thead>
                <tbody>
                <c:forEach var="e" items="${essais}">
                    <tr>
                        <td>${e.id}</td>
                        <td><c:out value="${e.vehicule.marque}"/> <c:out value="${e.vehicule.modele}"/></td>
                        <td>${e.dateEssai}</td>
                        <td><c:out value="${e.statut}"/></td>
                        <c:if test="${sessionScope.utilisateur.role == 'VENDEUR'}">
                            <td><c:out value="${e.client.nom}"/> (<c:out value="${e.client.email}"/>)</td>
                        </c:if>
                    </tr>
                </c:forEach>
                </tbody>
            </table>
        </c:otherwise>
    </c:choose>
</div>
</body>
</html>
