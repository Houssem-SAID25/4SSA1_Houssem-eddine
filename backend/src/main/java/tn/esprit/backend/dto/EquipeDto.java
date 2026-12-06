package tn.esprit.backend.dto;

import tn.esprit.backend.entity.Equipe;

public record EquipeDto(Long id, String nom, String specialite, EntrepriseDto entreprise) {

    public Equipe toEntity() {
        Equipe equipe = new Equipe();
        equipe.setId(id);
        equipe.setNom(nom);
        equipe.setSpecialite(specialite);
        if (entreprise != null) {
            equipe.setEntreprise(entreprise.toEntity());
        }
        return equipe;
    }
}
