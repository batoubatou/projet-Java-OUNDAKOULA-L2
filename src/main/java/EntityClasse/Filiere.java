/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package EntityClasse;

/**
 *
 * @author HP
 */
public class Filiere {
    private  int idFiliere;
    private  String libelle;
    private  String description;

    public Filiere() {
    }

    public Filiere(int idFiliere, String libelle, String description) {
        this.idFiliere = idFiliere;
        this.libelle = libelle;
        this.description = description;
    }

    public int getIdFiliere() {
        return idFiliere;
    }

    public void setIdFiliere(int idFiliere) {
        this.idFiliere = idFiliere;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
    
    
}



