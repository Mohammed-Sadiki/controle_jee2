<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Vitrine — Concessionnaire Automobile</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 0; background: #f4f6f9; color: #222; }
        header { background: #1e3a5f; color: #fff; padding: 16px 32px; display: flex; justify-content: space-between; align-items: center; }
        header h1 { margin: 0; font-size: 20px; }
        nav a { color: #fff; text-decoration: none; margin-left: 16px; font-weight: bold; }
        nav a:hover { text-decoration: underline; }
        .container { max-width: 1000px; margin: 28px auto; background: #fff; padding: 24px; border-radius: 8px; box-shadow: 0 2px 6px rgba(0,0,0,0.08); }
        h2 { margin-top: 0; color: #1e3a5f; }
        table { width: 100%; border-collapse: collapse; margin-top: 16px; }
        th, td { padding: 12px 14px; border-bottom: 1px solid #e2e8f0; text-align: left; }
        th { background: #edf2f7; color: #2d3748; }
        .badge { padding: 4px 10px; border-radius: 12px; font-size: 12px; font-weight: bold; }
        .neuf { background: #c6f6d5; color: #22543d; }
        .occasion { background: #feebc8; color: #744210; }
        .empty { padding: 24px; text-align: center; color: #666; }
        .alert { padding: 12px 16px; border-radius: 6px; margin-bottom: 16px; }
        .alert-ok { background: #c6f6d5; color: #22543d; }
        .alert-err { background: #fed7d7; color: #822727; }
    </style>
</head>
<body>
<header>
    <h1>Concessionnaire Automobile</h1>
    <nav>
        <a href="${pageContext.request.contextPath}/vitrine">Vitrine</a>
        <a href="${pageContext.request.contextPath}/mes-essais">Mes essais</a>
        <c:choose>
            <c:when test="${not empty sessionScope.utilisateur}">
                <span>(${sessionScope.utilisateur.nom} - ${sessionScope.utilisateur.role})</span>
                <a href="${pageContext.request.contextPath}/auth?action=logout">Déconnexion</a>
            </c:when>
            <c:otherwise>
                <a href="${pageContext.request.contextPath}/auth">Connexion</a>
            </c:otherwise>
        </c:choose>
    </nav>
</header>

<div class="container">
    <h2>Véhicules disponibles</h2>

    <c:if test="${not empty sessionScope.flashOk}">
        <div class="alert alert-ok"><c:out value="${sessionScope.flashOk}"/></div>
        <c:remove var="flashOk" scope="session"/>
    </c:if>
    <c:if test="${not empty sessionScope.flashErr}">
        <div class="alert alert-err"><c:out value="${sessionScope.flashErr}"/></div>
        <c:remove var="flashErr" scope="session"/>
    </c:if>

    <c:choose>
        <c:when test="${empty vehicules}">
            <p class="empty">Aucun véhicule disponible pour le moment.</p>
        </c:when>
        <c:otherwise>
            <table>
                <thead>
                <tr>
                    <th>ID</th>
                    <th>Marque</th>
                    <th>Modèle</th>
                    <th>Année</th>
                    <th>État</th>
                    <th>Prix</th>
                    <th>Essai</th>
                    <c:if test="${sessionScope.utilisateur.role == 'VENDEUR'}">
                        <th>Vente</th>
                    </c:if>
                </tr>
                </thead>
                <tbody>
                <c:forEach var="v" items="${vehicules}">
                    <tr>
                        <td>${v.id}</td>
                        <td><c:out value="${v.marque}"/></td>
                        <td><c:out value="${v.modele}"/></td>
                        <td>${v.annee}</td>
                        <td>
                            <c:choose>
                                <c:when test="${v.neuf}">
                                    <span class="badge neuf">Neuf</span>
                                </c:when>
                                <c:otherwise>
                                    <span class="badge occasion">Occasion</span>
                                </c:otherwise>
                            </c:choose>
                        </td>
                        <td><fmt:formatNumber value="${v.prix}" type="number" maxFractionDigits="0"/> MAD</td>
                        <td>
                            <c:choose>
                                <c:when test="${not empty sessionScope.utilisateur}">
                                    <form method="post" action="${pageContext.request.contextPath}/essai" style="display:flex; gap:6px; align-items:center;">
                                        <input type="hidden" name="vehiculeId" value="${v.id}"/>
                                        <input type="date" name="dateEssai" required/>
                                        <button type="submit" style="padding:5px 10px; background:#1e3a5f; color:#fff; border:none; border-radius:4px; cursor:pointer;">Essayer</button>
                                    </form>
                                </c:when>
                                <c:otherwise>
                                    <a href="${pageContext.request.contextPath}/auth">Connexion requise</a>
                                </c:otherwise>
                            </c:choose>
                        </td>
                        <c:if test="${sessionScope.utilisateur.role == 'VENDEUR'}">
                            <td>
                                <form method="post" action="${pageContext.request.contextPath}/vente">
                                    <input type="hidden" name="vehiculeId" value="${v.id}"/>
                                    <button type="submit" style="padding:5px 10px; background:#2f855a; color:#fff; border:none; border-radius:4px; cursor:pointer;">Vendre</button>
                                </form>
                            </td>
                        </c:if>
                    </tr>
                </c:forEach>
                </tbody>
            </table>

            <c:if test="${sessionScope.utilisateur.role == 'VENDEUR'}">
                <div style="margin-top:20px; padding:14px; background:#edf2f7; border-radius:6px;">
                    <form method="post" action="${pageContext.request.contextPath}/vente" style="display:flex; gap:10px; align-items:center;">
                        <label for="venteId"><strong>Vente par ID :</strong></label>
                        <input id="venteId" type="number" name="vehiculeId" min="1" required placeholder="ID véhicule" style="padding:6px; width:130px;"/>
                        <button type="submit" style="padding:6px 12px; background:#2f855a; color:#fff; border:none; border-radius:4px; cursor:pointer;">Enregistrer la vente</button>
                    </form>
                </div>
            </c:if>
        </c:otherwise>
    </c:choose>
</div>
</body>
</html>
