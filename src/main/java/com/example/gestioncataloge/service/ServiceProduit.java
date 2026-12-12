package com.example.gestioncataloge.service;

import com.example.gestioncataloge.entities.Produit;
import com.example.gestioncataloge.respository.ProduitRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@AllArgsConstructor
@Service

public class ServiceProduit implements IserviceProduit{
    private ProduitRepository produitRepository ;

    @Override
    public void addProduct(Produit p) {
        produitRepository.save(p) ;
    }

    @Override
    public void updateProduct(Long id, Produit p) {
        Produit pp = getProduit(id) ;
        if (pp!=null) {
            pp.setNom(p.getNom());
            pp.setPrix(p.getPrix());
            pp.setQuantite(p.getQuantite());
            pp.setCategorie(p.getCategorie());
            produitRepository.save(p) ;
        }

    }

    @Override
    public void deleteProduct(Long id) {
        produitRepository.deleteById(id);

    }

    @Override
    public Produit getProduit(Long id) {
        return produitRepository.findById(id).orElse(null) ;
    }

    @Override
    public List<Produit> getAllProduits() {
        return produitRepository.findAll() ;
    }

    @Override
    public List<Produit> getProductByMC(String mc) {
        return produitRepository.findByNomContains(mc) ;
    }
}
