<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html>
<head>
    <title>Notre Catalogue</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
    <div class="container mt-5">
        <div class="d-flex justify-content-between align-items-center mb-4">
            <h1>Nos Produits</h1>
            <a href="${pageContext.request.contextPath}/panier" class="btn btn-primary">
                Voir le panier
            </a>
        </div>
        
        <div class="row row-cols-1 row-cols-md-3 g-4">
            <c:forEach var="produit" items="${produits}">
                <div class="col">
                    <div class="card h-100">
                        <div class="card-body">
                            <h5 class="card-title">${produit.nom}</h5>
                            <p class="card-text">${produit.description}</p>
                            <p class="card-text">
                                <strong>Prix: </strong>
                                <fmt:formatNumber value="${produit.prix}" type="currency" currencySymbol="€"/>
                            </p>
                            <p class="card-text">
                                <small class="text-muted">
                                    Catégorie: ${produit.categorie.nom}
                                </small>
                            </p>
                            
                            <form action="${pageContext.request.contextPath}/panier" method="get">
                                <input type="hidden" name="action" value="ajouter">
                                <input type="hidden" name="produitId" value="${produit.id}">
                                <div class="input-group mb-3">
                                    <input type="number" name="quantite" class="form-control" value="1" min="1" max="${produit.quantiteStock}">
                                    <button type="submit" class="btn btn-success">Ajouter au panier</button>
                                </div>
                            </form>
                        </div>
                    </div>
                </div>
            </c:forEach>
        </div>
    </div>
    
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>