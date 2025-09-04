package examen_final_prog2_poo_java;

import java.time.Instant;

public class Notes {
//attribut
  private double valeur;
  private Instant date;
  private String motif;

  //constructeur

    public Notes(double valeur, Instant date, String motif) {
        this.valeur = valeur;
        this.date = date;
        this.motif = motif;
    }

    //getter

    public double getValeur() {
        return valeur;
    }

    public Instant getDate() {
        return date;
    }

    public String getMotif() {
        return motif;
    }

    @Override
    public String toString() {
        return "Notes{" +
                "valeur=" + valeur +
                ", date=" + date +
                ", motif='" + motif + '\'' +
                '}';
    }
}
