package examen_final_prog2_poo_java;

import java.time.LocalDate;
import java.util.Objects;

public class Etudiants {
 //attribut
 private int id;
    private String nom;
    private String prenom;
    private LocalDate dateNaissance;
    private String email;
    private String telephone;
    private String groupe;
    private Tuteurs tuteur;

    //constructeur
    public Etudiants(int id, String nom, String prenom, LocalDate dateNaissance, String email, String telephone, String groupe, Tuteurs tuteur) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.dateNaissance = dateNaissance;
        this.email = email;
        this.telephone = telephone;
        this.groupe = groupe;
        this.tuteur = tuteur;
    }

    //getter

    public int getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public LocalDate getDateNaissance() {
        return dateNaissance;
    }

    public String getEmail() {
        return email;
    }

    public String getTelephone() {
        return telephone;
    }

    public String getGroupe() {
        return groupe;
    }

    public Tuteurs getTuteur() {
        return tuteur;
    }

    @Override
    public String toString() {
        return "Etudiants{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", prenom='" + prenom + '\'' +
                ", dateNaissance=" + dateNaissance +
                ", email='" + email + '\'' +
                ", telephone='" + telephone + '\'' +
                ", groupe='" + groupe + '\'' +
                ", tuteur=" + tuteur +
                '}';
    }

    @Override
    public boolean equals(Object obj) {
        return super.equals(obj);
    }
}
