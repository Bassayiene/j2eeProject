package ensa.etudiant.model;

public class Etudiant {

    public Etudiant(String nom, String cni) {
        this.nom = nom;
        this.cni = cni;
    }

    private String nom;
    private String cni;

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setCni(String cni) {
        this.cni = cni;
    }

    public String getNom() {
        return nom;
    }

    public String getCni() {
        return cni;
    }

    @Override
    public String toString() {
        return nom +" : " + cni;
    }
    

}