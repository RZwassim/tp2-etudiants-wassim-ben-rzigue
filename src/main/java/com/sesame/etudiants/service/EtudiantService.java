package com.sesame.etudiants.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.sesame.etudiants.model.Etudiant;
import com.sesame.etudiants.repository.EtudiantRepository;

@Service
public class EtudiantService {

    private final EtudiantRepository etudiantRepository;

    public EtudiantService(EtudiantRepository etudiantRepository) {
        this.etudiantRepository = etudiantRepository;
    }

    public List<Etudiant> lister() {
        return etudiantRepository.findAll();
    }

    public Etudiant trouver(Long id) {
        return etudiantRepository.findById(id);
    }

    public List<Etudiant> rechercherParFiliere(String filiere) {
        return etudiantRepository.findByFiliere(filiere);
    }

    public boolean supprimer(Long id) {
        return etudiantRepository.deleteById(id);
    }

    public Etudiant creer(Etudiant etudiant) {
        if (etudiant.getNom() == null || etudiant.getNom().isBlank()
                || etudiant.getEmail() == null || etudiant.getEmail().isBlank()) {
            throw new IllegalArgumentException();
        }
        return etudiantRepository.save(etudiant);
    }
}
