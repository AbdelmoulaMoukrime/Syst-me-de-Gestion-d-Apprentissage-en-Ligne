package com.example.plateforme_cours.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.plateforme_cours.model.Cours;
import com.example.plateforme_cours.model.SupportPedagogique;
import com.example.plateforme_cours.service.CoursService;

import java.util.List;

@RestController
@RequestMapping("/api/cours")
public class CoursController {

    @Autowired
    private CoursService coursService;

    // Publier un nouveau cours
    @PostMapping("/publier/{createurId}")
    public Cours publierCours(@RequestBody Cours cours, @PathVariable int createurId) {
        return coursService.publierCours(cours, createurId);
    }

    // Mettre à jour un cours
    @PutMapping("/modifier/{id}")
    public Cours mettreAJourCours(@PathVariable int id, @RequestBody Cours newCours) {
        return coursService.mettreAJourCours(id, newCours);
    }

    // Gérer les supports (ajouter)
    @PostMapping("/{coursId}/supports")
    public SupportPedagogique ajouterSupport(@PathVariable int coursId, @RequestBody SupportPedagogique support) {
        return coursService.ajouterSupport(coursId, support);
    }

    // Lister tous les cours
    @GetMapping("/liste")
    public List<Cours> getAllCours() {
        return coursService.getAllCours();
    }
}
