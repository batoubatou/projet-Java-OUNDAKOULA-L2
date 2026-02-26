/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package EntityClasse;

/**
 *
 * @author HP
 */
public class Etudiant {
    private  int Matricule;
    private  String prenom;
    private  String nom;
    private  int age;
    private  int ideFiliere;

    public Etudiant() {
    }

    public Etudiant(int Matricule, String prenom, String nom, int age, int ideFiliere) {
        this.Matricule = Matricule;
        this.prenom = prenom;
        this.nom = nom;
        this.age = age;
        this.ideFiliere = ideFiliere;
    }

    public int getMatricule() {
        return Matricule;
    }

    public void setMatricule(int Matricule) {
        this.Matricule = Matricule;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getIdeFiliere() {
        return ideFiliere;
    }

    public void setIdeFiliere(int ideFiliere) {
        this.ideFiliere = ideFiliere;
    }
    
    
    
}
