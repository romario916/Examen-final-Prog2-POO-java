package examen_final_prog2_poo_java;

import java.time.Instant;
import java.time.LocalDateTime;

public class Examen {
    private int id;
    private String titre;
    private Cours cours;
    private LocalDateTime dateHeure;
    private int coefficient;

    //cconstructeur
    public Examen(int id, String titre, Cours cours, LocalDateTime dateHeure, int coefficient) {
        this.id = id;
        this.titre = titre;
        this.cours = cours;
        this.dateHeure = dateHeure;
        this.coefficient = coefficient;
    }

    //getter
    public int getId() {
        return id;
    }

    public String getTitre() {
        return titre;
    }

    public Cours getCours() {
        return cours;
    }

    public LocalDateTime getDateHeure() {
        return dateHeure;
    }

    public int getCoefficient() {
        return coefficient;
    }

    @Override
    public String toString() {
        return "Examen{" +
                "id=" + id +
                ", titre='" + titre + '\'' +
                ", cours=" + cours +
                ", dateHeure=" + dateHeure +
                ", coefficient=" + coefficient +
                '}';
    }



}

