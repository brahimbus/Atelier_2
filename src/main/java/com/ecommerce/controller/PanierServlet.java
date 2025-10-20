package com.ecommerce.controller;

import com.ecommerce.model.*;
import javax.inject.Inject;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/panier/*")
public class PanierServlet extends HttpServlet {
    
    @PersistenceContext
    private EntityManager em;
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String action = request.getParameter("action");
        
        if (action == null) {
            action = "afficher";
        }
        
        switch (action) {
            case "afficher":
                afficherPanier(request, response);
                break;
            case "ajouter":
                ajouterAuPanier(request, response);
                break;
            case "supprimer":
                supprimerDuPanier(request, response);
                break;
            default:
                response.sendError(HttpServletResponse.SC_BAD_REQUEST);
        }
    }
    
    private void afficherPanier(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        Internaute internaute = (Internaute) request.getSession().getAttribute("internaute");
        if (internaute != null) {
            request.setAttribute("panier", internaute.getPanier());
        }
        request.getRequestDispatcher("/WEB-INF/panier.jsp").forward(request, response);
    }
    
    private void ajouterAuPanier(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        Long produitId = Long.parseLong(request.getParameter("produitId"));
        int quantite = Integer.parseInt(request.getParameter("quantite"));
        
        Internaute internaute = (Internaute) request.getSession().getAttribute("internaute");
        if (internaute != null) {
            Produit produit = em.find(Produit.class, produitId);
            if (produit != null) {
                internaute.getPanier().ajouterProduit(produit, quantite);
                em.merge(internaute.getPanier());
            }
        }
        response.sendRedirect(request.getContextPath() + "/panier?action=afficher");
    }
    
    private void supprimerDuPanier(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        Long ligneId = Long.parseLong(request.getParameter("ligneId"));
        
        Internaute internaute = (Internaute) request.getSession().getAttribute("internaute");
        if (internaute != null) {
            Panier panier = internaute.getPanier();
            panier.getLignes().removeIf(ligne -> ligne.getId().equals(ligneId));
            panier.calculerTotal();
            em.merge(panier);
        }
        response.sendRedirect(request.getContextPath() + "/panier?action=afficher");
    }
}