package examen_final_prog2_poo_java;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class NotesEleves {
    //attribut
    private Enseignants enseignants;
    private Examen examen;
    private List<Notes> notes = new ArrayList<>();

    //constructeur
    public NotesEleves(Enseignants enseignants, Examen examen, List<Notes> notes) {
        this.enseignants = enseignants;
        this.examen = examen;
        this.notes = notes;
    }

    //getter

    public Enseignants getEnseignants() {
        return enseignants;
    }

    public Examen getExamen() {
        return examen;
    }

    public List<Notes> getNotes() {
        return notes;
    }

    public void updateNotes(double nouvelleValeur, Instant date, String motif) {
        this.notes.add(new Notes(nouvelleValeur, date, motif));
    }

    public double getNotesAt(Instant t) {
        return notes.stream()
                .filter(h -> !h.getDate().isAfter(t))
                .max(Comparator.comparing(Notes::getDate))
                .map(Notes::getValeur)
                .orElse(0.0);
    }


    public Enseignants getStudent() {
        return enseignants;
    }

    public Examen getExam() {
        return examen;
    }

    @Override
    public String toString() {
        return "NotesEleves{" +
                "enseignants=" + enseignants +
                ", examen=" + examen +
                ", notes=" + notes +
                '}';

    }

    public Object getEtudiant() {
        return this.getEtudiant();
    }
}
