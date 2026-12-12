package com.example.gestioncataloge.tools;

import com.example.gestioncataloge.entities.Produit;
import com.example.gestioncataloge.respository.ProduitRepository;
import lombok.AllArgsConstructor;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;
import java.util.Map;
import java.util.HashMap;
import java.util.Comparator;

import java.util.List;

@Component
@AllArgsConstructor
public class ProductTools {

    private ProduitRepository produitRepository ;

    @Tool(name="getProduct", description = "retourne le produit à partir de son id")
    Produit getProduit(@ToolParam(description = "l'id du produit") Long id) {
        return  produitRepository.findById(id).orElse(null);
    }

    @Tool(name = "getProducts", description = "retourner la liste de tous les produits existant dans ma base de donnée")
    public List<Produit> getAllProduits() {
        return produitRepository.findAll() ;
    }


    @Tool(
            name = "getCatalogueStatistics",
            description = "Fournit des statistiques clés sur le catalogue : nombre total de produits, prix moyen, produit le plus cher et produit le moins cher"
    )
    public Map<String, Object> getCatalogueStatistics() {

        List<Produit> produits = produitRepository.findAll();

        Map<String, Object> statistiques = new HashMap<>();

        statistiques.put("totalArticles", produits.size());

        if (produits.isEmpty()) {
            statistiques.put("prixMoyen", 0.00);
            statistiques.put("produitPlusCher", "Aucun produit");
            statistiques.put("produitMoinsCher", "Aucun produit");
            return statistiques;
        }

        double prixMoyen = produits.stream()
                .mapToDouble(Produit::getPrix)
                .average()
                .orElse(0.0);

        prixMoyen = Math.round(prixMoyen * 100.0) / 100.0;

        Produit plusCher = produits.stream()
                .max(Comparator.comparingDouble(Produit::getPrix))
                .get();

        Produit moinsCher = produits.stream()
                .min(Comparator.comparingDouble(Produit::getPrix))
                .get();

        statistiques.put("prixMoyen", prixMoyen);
        statistiques.put("produitPlusCher", plusCher.getNom()
                + " (" + plusCher.getPrix() + " dinars)");
        statistiques.put("produitMoinsCher", moinsCher.getNom()
                + " (" + moinsCher.getPrix() + " dinars)");

        return statistiques;
    }

}
