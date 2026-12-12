package com.example.gestioncataloge;

import com.example.gestioncataloge.entities.Categorie;
import com.example.gestioncataloge.entities.Produit;
import com.example.gestioncataloge.respository.CategorieRepository;
import com.example.gestioncataloge.respository.ProduitRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class GestionCatalogeApplication {

    @Bean
    CommandLineRunner commandLineRunner(ProduitRepository produitRepository, CategorieRepository categorieRepository) {
        return args ->
        {
            Categorie c1 = new Categorie(null,"informatique",null) ;
            Categorie c2 = Categorie.builder().nom("electronique").build();
            categorieRepository.save(c1);
            categorieRepository.save(c2);

            produitRepository.save(Produit.builder()
                    .nom("pc")
                    .categorie(c1)
                    .prix(100)
                    .quantite(10)
                    .build());
            produitRepository.save(Produit.builder()
                    .nom("clavier")
                    .categorie(c1)
                    .prix(50)
                    .quantite(10)
                    .build());
            produitRepository.save(Produit.builder()
                    .nom("smartphone")
                    .categorie(c2)
                    .prix(5000)
                    .quantite(10)
                    .build()) ;

        } ;
    }

    public static void main(String[] args) {
        SpringApplication.run(GestionCatalogeApplication.class, args);
    }

}
