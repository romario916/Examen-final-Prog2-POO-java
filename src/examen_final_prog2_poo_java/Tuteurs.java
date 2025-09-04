package examen_final_prog2_poo_java;

import java.time.LocalDate;
import java.util.Objects;

public class Tuteurs {
    //attribut
    private int id;
    private String nom;
    private String prenom;
    private LocalDate dateNaissance;
    private String email;
    private String telephone;
    private String description;

    //constructeur
    public Tuteurs(int id, String nom, String prenom, LocalDate dateNaissance, String email, String telephone, String description) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.dateNaissance = dateNaissance;
        this.email = email;
        this.telephone = telephone;
        this.description = description;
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

    public String getDescription() {
        return description;
    }

    @Override
    public String toString() {
        return "Tuteurs{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", prenom='" + prenom + '\'' +
                ", dateNaissance=" + dateNaissance +
                ", email='" + email + '\'' +
                ", telephone='" + telephone + '\'' +
                ", description='" + description + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Tuteurs tuteurs = (Tuteurs) o;
        return id == tuteurs.id && Objects.equals(nom, tuteurs.nom) && Objects.equals(prenom, tuteurs.prenom) && Objects.equals(dateNaissance, tuteurs.dateNaissance) && Objects.equals(email, tuteurs.email) && Objects.equals(telephone, tuteurs.telephone) && Objects.equals(description, tuteurs.description);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, nom, prenom, dateNaissance, email, telephone, description);
    }
}
