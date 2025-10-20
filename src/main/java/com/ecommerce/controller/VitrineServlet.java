package com.ecommerce.controller;

import com.ecommerce.model.Produit;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/vitrine")
public class VitrineServlet extends HttpServlet {
    
    @PersistenceContext
    private EntityManager em;
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String categorieId = request.getParameter("categorieId");
        List<Produit> produits;
        
        if (categorieId != null && !categorieId.isEmpty()) {
            produits = em.createQuery("SELECT p FROM Produit p WHERE p.categorie.id = :categorieId", Produit.class)
                        .setParameter("categorieId", Long.parseLong(categorieId))
                        .getResultList();
        } else {
            produits = em.createQuery("SELECT p FROM Produit p", Produit.class)
                        .getResultList();
        }
        
        request.setAttribute("produits", produits);
        request.getRequestDispatcher("/WEB-INF/vitrine.jsp").forward(request, response);
    }
}