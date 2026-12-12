package com.example.mcpserver.tools;

import com.example.mcpserver.entities.Categorie;
import com.example.mcpserver.entities.Produit;
import com.example.mcpserver.respository.CategorieRepository;
import com.example.mcpserver.respository.ProduitRepository;
import lombok.AllArgsConstructor;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Component;

import java.util.*;

@Component
@AllArgsConstructor
public class ProductTools {

    private ProduitRepository produitRepository;
    private CategorieRepository categorieRepository;

    @McpTool(name = "getProduct",
            description = "retourne le produit a partir de son id")
    public Produit getProduit(
            @McpToolParam(description = "id de produit") Long id) {
        return produitRepository.findById(id).orElse(null);
    }

    @McpTool(name = "getProducts", description = "retourne la liste de tous les produits")
    public List<Produit> getAllProducts() {
        return produitRepository.findAll();
    }

    // DEFI 1 : Statistiques
    @McpTool(name = "getCatalogueStatistics",
            description = "Fournit des statistiques cles sur le catalogue  total, prix moyen, produit le plus cher et le moins cher")
    public Map<String, Object> getCatalogueStatistics() {

        // 1. Recuperer tous les produits
        List<Produit> produits = produitRepository.findAll();
        Map<String, Object> stats = new HashMap<>();

        if (produits.isEmpty()) {
            stats.put("totalArticles", 0);
            stats.put("message", "Le catalogue est vide.");
            return stats;
        }

        // 2. Calculs deterministes avec l'API Stream
        DoubleSummaryStatistics resume = produits.stream()
                .mapToDouble(Produit::getPrix)
                .summaryStatistics();

        double prixMoyen = Math.round(resume.getAverage() * 100.0) / 100.0;

        Produit plusCher = produits.stream()
                .max(Comparator.comparingDouble(Produit::getPrix))
                .orElseThrow();

        Produit moinsCher = produits.stream()
                .min(Comparator.comparingDouble(Produit::getPrix))
                .orElseThrow();

        // 3. Retourner les indicateurs
        stats.put("totalArticles", resume.getCount());
        stats.put("prixMoyen", prixMoyen);
        stats.put("produitLePlusCher", Map.of("nom", plusCher.getNom(), "prix", plusCher.getPrix()));
        stats.put("produitLeMoinsCher", Map.of("nom", moinsCher.getNom(), "prix", moinsCher.getPrix()));

        return stats;
    }

    // Creation
    @McpTool(name = "createProduct",
            description = "Cree et enregistre un nouveau produit dans la base de donnees MySQL")
    public Produit createProduct(
            @McpToolParam(description = "Nom commercial du produit", required = true) String nom,
            @McpToolParam(description = "Prix de vente en dinars (positif)", required = true) double prix,
            @McpToolParam(description = "Quantite initiale en stock", required = true) int quantite,
            @McpToolParam(description = "Description detaillee du produit", required = true) String description,
            @McpToolParam(description = "Nom de la categorie du produit", required = true) String nomCategorie) {

        // 1. Validation defensive
        if (nom == null || nom.isBlank()) {
            throw new IllegalArgumentException("Le nom du produit est obligatoire.");
        }
        if (prix <= 0) {
            throw new IllegalArgumentException("Prix invalide : " + prix + ". Le prix doit être strictement positif.");
        }
        if (quantite < 0) {
            throw new IllegalArgumentException("Quantité invalide : " + quantite + ". La quantité doit être positive ou nulle.");
        }

        Categorie c = categorieRepository.findByNom(nomCategorie);

        // 2. Instancier l'entite
        Produit p = new Produit();
        p.setNom(nom.trim());
        p.setPrix(prix);
        p.setQuantite(quantite);
        p.setCategorie(c);

        return produitRepository.save(p);
    }
}