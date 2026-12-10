package com.sesame.etudiants.repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.sesame.etudiants.model.Etudiant;

@Repository
public class EtudiantRepository {

    private final List<Etudiant> etudiants = new ArrayList<>();
    private long prochainId = 4;

    public EtudiantRepository() {
        etudiants.add(new Etudiant(1L, "Amine", "amine@sesame.tn", "Informatique"));
        etudiants.add(new Etudiant(2L, "Youssef", "youssef@sesame.tn", "Informatique"));
        etudiants.add(new Etudiant(3L, "Sara", "sara@sesame.tn", "Gestion"));
    }

    public List<Etudiant> findAll() {
        return etudiants;
    }

    public Etudiant findById(Long id) {
        return etudiants.stream()
                .filter(etudiant -> etudiant.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public List<Etudiant> findByFiliere(String filiere) {
        return etudiants.stream()
                .filter(etudiant -> etudiant.getFiliere().equals(filiere))
                .toList();
    }

    public Etudiant save(Etudiant etudiant) {
        etudiant.setId(prochainId++);
        etudiants.add(etudiant);
        return etudiant;
    }

    public boolean deleteById(Long id) {
        Etudiant etudiant = findById(id);
        if (etudiant == null) {
            return false;
        }
        etudiants.remove(etudiant);
        return true;
    }
}
