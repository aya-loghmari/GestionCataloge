package com.example.gestioncataloge.respository;

import com.example.gestioncataloge.entities.Categorie;
import com.example.gestioncataloge.entities.Produit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface CategorieRepository extends JpaRepository<Categorie,Long> {

}
