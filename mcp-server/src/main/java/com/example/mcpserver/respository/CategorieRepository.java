package com.example.mcpserver.respository;

import com.example.mcpserver.entities.Categorie;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CategorieRepository extends JpaRepository<Categorie,Long> {

    List<Categorie> findByNomContains(String mc);

    Categorie findByNom(String nomcategorie);

}
