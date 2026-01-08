package com.greenpulse.projectgreenpulse.rest;

import com.greenpulse.projectgreenpulse.entities.Produit;
import com.greenpulse.projectgreenpulse.repos.ProduitRepository;
import com.greenpulse.projectgreenpulse.service.ProduitService;
import jakarta.persistence.EntityManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ProduitRestController {

    @Autowired
    private ProduitService produitService;

    @Autowired
    private EntityManager entityManager;

    @Autowired
    private ProduitRepository produitRepository;

//    @PostMapping("/produits/check_nom")
//    public String verifierDoublonEmail(@Param("nom_grain") String nom, @Param("id") Integer id) {
//        return produitService.isProduitUnique(nom,id) ? "OK" : "Doublon";
//    }

    @GetMapping("/produits")
    public ResponseEntity<List<Produit>> getAllProducts(
            @RequestParam(required = false) String email,
            @RequestParam(required = false) String nom) {

        try {
            List<Produit> produits;

            if (nom != null) {
                produits = produitService.listProduitsParNom(nom);
            } else if (email != null) {
                produits = produitService.listProduitsParEmail(email);
            } else {
                produits = produitService.listAll();
            }

            if (produits == null || produits.isEmpty()) {
                return ResponseEntity.noContent().build();
            }

            return ResponseEntity.ok(produits);

        } catch (Exception e) {
            e.printStackTrace(); // utile pour repérer le problème
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    // MÉTHODES YANIS
    @GetMapping("/tendanceVente/top3Cher")
    public ResponseEntity<List<Produit>> getTop3ExpensiveProducts() {
        List<Produit> produits = produitService.produitsTop3Cher();
        return ResponseEntity.ok(produits);
    }

    @GetMapping("/tendanceVente/top3PasCher")
    public ResponseEntity<List<Produit>> getTop3CheapestProducts() {
        List<Produit> produits = produitService.produitsTop3PasCher();
        return ResponseEntity.ok(produits);
    }

    @GetMapping("/tendanceVente/recommandationMarche")
    public ResponseEntity<Produit> getMarketRecommendation() {
        Produit produit = produitService.recommandationMarche();
        return ResponseEntity.ok(produit);
    }

    @GetMapping("/tendanceVente/recommandationPasMarche")
    public ResponseEntity<Produit> getNotMarketRecommendation() {
        Produit produit = produitService.recommandationPasMarche();
        return ResponseEntity.ok(produit);
    }
}
