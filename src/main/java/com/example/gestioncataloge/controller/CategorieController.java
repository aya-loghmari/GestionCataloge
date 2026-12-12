package com.example.gestioncataloge.controller;

import com.example.gestioncataloge.entities.Categorie;
import com.example.gestioncataloge.service.IserviceCategorie;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/categorie")
public class CategorieController {

    private IserviceCategorie serviceCategorie ;

    @GetMapping("/all")
    public List<Categorie> getAll() {
        return serviceCategorie.getAllCategories() ;
    }

    @GetMapping("/{id}")
    public Categorie getCategorie(@PathVariable Long id) {
        return serviceCategorie.getCategorie(id) ;
    }

    @DeleteMapping("/delete/{id}")
    public void deleteCategorie(@PathVariable Long id) {
        serviceCategorie.deleteCategorie(id);
    }

    @PostMapping("/add")
    public void addCategorie(@RequestBody Categorie c) {
        serviceCategorie.addCategorie(c);
    }
}
