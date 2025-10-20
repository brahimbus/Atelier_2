<%@ page contentType="text/html;charset=UTF-8" language="java" %> <%@ taglib
prefix="c" uri="http://java.sun.com/jsp/jstl/core" %> <%@ taglib prefix="fmt"
uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html>
  <head>
    <title>Votre Panier</title>
    <link
      href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css"
      rel="stylesheet"
    />
  </head>
  <body>
    <div class="container mt-5">
      <h1>Votre Panier</h1>

      <c:if test="${empty panier.lignes}">
        <div class="alert alert-info">Votre panier est vide.</div>
      </c:if>

      <c:if test="${not empty panier.lignes}">
        <table class="table">
          <thead>
            <tr>
              <th>Produit</th>
              <th>Prix unitaire</th>
              <th>Quantité</th>
              <th>Total</th>
              <th>Action</th>
            </tr>
          </thead>
          <tbody>
            <c:forEach var="ligne" items="${panier.lignes}">
              <tr>
                <td>${ligne.produit.nom}</td>
                <td>
                  <fmt:formatNumber
                    value="${ligne.produit.prix}"
                    type="currency"
                    currencySymbol="€"
                  />
                </td>
                <td>${ligne.quantite}</td>
                <td>
                  <fmt:formatNumber
                    value="${ligne.prix}"
                    type="currency"
                    currencySymbol="€"
                  />
                </td>
                <td>
                  <a
                    href="${pageContext.request.contextPath}/panier?action=supprimer&ligneId=${ligne.id}"
                    class="btn btn-danger btn-sm"
                  >
                    Supprimer
                  </a>
                </td>
              </tr>
            </c:forEach>
          </tbody>
          <tfoot>
            <tr>
              <td colspan="3" class="text-end">
                <strong>Total du panier:</strong>
              </td>
              <td>
                <fmt:formatNumber
                  value="${panier.total}"
                  type="currency"
                  currencySymbol="€"
                />
              </td>
              <td></td>
            </tr>
          </tfoot>
        </table>

        <div class="d-flex justify-content-between mt-3">
          <a
            href="${pageContext.request.contextPath}/vitrine"
            class="btn btn-secondary"
          >
            Continuer vos achats
          </a>
          <a
            href="${pageContext.request.contextPath}/commande?action=creation"
            class="btn btn-primary"
          >
            Passer la commande
          </a>
        </div>
      </c:if>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/js/bootstrap.bundle.min.js"></script>
  </body>
</html>
