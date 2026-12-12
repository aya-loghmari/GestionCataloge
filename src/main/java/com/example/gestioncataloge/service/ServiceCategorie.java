package com.example.gestioncataloge.service;

import com.example.gestioncataloge.entities.Categorie;
import com.example.gestioncataloge.entities.Produit;
import com.example.gestioncataloge.respository.CategorieRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@AllArgsConstructor
@Service
public class ServiceCategorie implements IserviceCategorie {
    private CategorieRepository categorieRepository ;

    @Override
    public void addCategorie(Categorie c) {
        categorieRepository.save(c) ;
    }

    @Override
    public void deleteCategorie(Long id) {
        Categorie c = categorieRepository.findById(id).orElse(null) ;
        if(c!=null)
        {
            for (Produit p : c.getProduits())
                p.setCategorie(null);
        }
        categorieRepository.deleteById(id);
    }

    @Override
    public Categorie getCategorie(Long id) {
        return categorieRepository.findById(id).orElse(null) ;
    }

    @Override
    public List<Categorie> getAllCategories() {
        return categorieRepository.findAll() ;
    }
}
