package com.example.gestioncataloge.service;
import com.example.gestioncataloge.entities.Produit ;

import java.util.List ;

public interface IserviceProduit {
    void addProduct(Produit p);
    void updateProduct(Long id, Produit p);
    void deleteProduct(Long id);
    Produit getProduit(Long id);
    List<Produit> getAllProduits();
    List<Produit> getProductByMC(String mc);
}
