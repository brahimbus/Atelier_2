package com.ecommerce.model;

import javax.persistence.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Panier implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @OneToMany(cascade = CascadeType.ALL)
    private List<LignePanier> lignes = new ArrayList<>();
    
    @OneToOne(mappedBy = "panier")
    private Internaute internaute;
    
    private BigDecimal total = BigDecimal.ZERO;
    
    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public List<LignePanier> getLignes() {
        return lignes;
    }

    public void setLignes(List<LignePanier> lignes) {
        this.lignes = lignes;
    }

    public Internaute getInternaute() {
        return internaute;
    }

    public void setInternaute(Internaute internaute) {
        this.internaute = internaute;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }
    
    // Business methods
    public void ajouterProduit(Produit produit, int quantite) {
        LignePanier ligne = new LignePanier();
        ligne.setProduit(produit);
        ligne.setQuantite(quantite);
        ligne.setPrix(produit.getPrix().multiply(new BigDecimal(quantite)));
        this.lignes.add(ligne);
        calculerTotal();
    }
    
    public void calculerTotal() {
        this.total = BigDecimal.ZERO;
        for(LignePanier ligne : lignes) {
            this.total = this.total.add(ligne.getPrix());
        }
    }
}