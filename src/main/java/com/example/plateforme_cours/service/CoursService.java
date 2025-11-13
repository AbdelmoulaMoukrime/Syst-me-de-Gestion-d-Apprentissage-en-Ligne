package com.example.plateforme_cours.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Optional;
import java.util.List;

import com.example.plateforme_cours.model.Cours;
import com.example.plateforme_cours.model.SupportPedagogique;
import com.example.plateforme_cours.model.Utilisateur;
import com.example.plateforme_cours.repository.CoursRepository;
import com.example.plateforme_cours.repository.SupportPedagogiqueRepository;
import com.example.plateforme_cours.repository.UtilisateurRepository;

@Service
public class CoursService {

    @Autowired
    private CoursRepository coursRepository;

    @Autowired
    private UtilisateurRepository utilisateurRepository;

    @Autowired
    private SupportPedagogiqueRepository supportPedagogiqueRepository;

    //  publierCours
    public Cours publierCours(Cours cours, int createurId) {
        Optional<Utilisateur> createur = utilisateurRepository.findById(createurId);
        if (createur.isPresent()) {
            cours.setCreateur(createur.get());
            return coursRepository.save(cours);
        }
        return null;
    }

    //  mettreAJourCours
    public Cours mettreAJourCours(int id, Cours newCours) {
        Optional<Cours> coursOpt = coursRepository.findById(id);
        if (coursOpt.isPresent()) {
            Cours cours = coursOpt.get();
            cours.setTitre(newCours.getTitre());
            cours.setDescription(newCours.getDescription());
            return coursRepository.save(cours);
        }
        return null;
    }

    //  gererSupports (ajouter un support)
    public SupportPedagogique ajouterSupport(int coursId, SupportPedagogique support) {
        Optional<Cours> coursOpt = coursRepository.findById(coursId);
        if (coursOpt.isPresent()) {
            support.setCours(coursOpt.get());
            return supportPedagogiqueRepository.save(support);
        }
        return null;
    }

    // Liste des cours pour affichage
    public List<Cours> getAllCours() {
        return coursRepository.findAll();
    }
}
