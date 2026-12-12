package com.example.gestioncataloge.service;

import com.example.gestioncataloge.entities.Categorie;

import java.util.List;

public interface IserviceCategorie {
    void addCategorie(Categorie c);
    void deleteCategorie(Long id) ;
    Categorie getCategorie(Long id);
    List<Categorie> getAllCategories();
}
