package com.example.gestioncataloge.controller;

import com.example.gestioncataloge.entities.Produit;
import com.example.gestioncataloge.service.IserviceProduit;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/product")
public class ProduitController {

    private IserviceProduit serviceProduit ;

    @GetMapping("/all")
    public List<Produit> getAll() {

        return serviceProduit.getAllProduits() ;
    }

    @GetMapping("/{id}")
    public Produit getProduit(@PathVariable Long id) {
        return serviceProduit.getProduit(id) ;

    }

    @GetMapping("/search")
    public List<Produit> getProductByMC(@RequestParam String mc) {
        return serviceProduit.getProductByMC(mc) ;
    }

    @DeleteMapping("/delete/{id}")
    public void deleteProduct(@PathVariable Long id) {
        serviceProduit.deleteProduct(id);
    }

    @PostMapping("/add")
    public void addProduct(@RequestBody Produit p) {
        serviceProduit.addProduct(p);
    }

    @PutMapping("/update/{id}")
    public void updateProduct(@PathVariable Long id,@RequestBody Produit p) {
        serviceProduit.updateProduct(id,p);
    }
}
