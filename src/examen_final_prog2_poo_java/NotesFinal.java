package examen_final_prog2_poo_java;

import java.time.Instant;
import java.util.List;

public class NotesFinal {
    //attribut
    private List<NotesEleves> notesEleves;

    //constructeur

    public NotesFinal(List<NotesEleves> notesEleves) {
        this.notesEleves = notesEleves;
    }

    //getter

    public List<NotesEleves> getNotesEleves() {
        return notesEleves;
    }

    @Override
    public String toString() {
        return "NotesFinal{" +
                "notesEleves=" + notesEleves +
                '}';
    }


    //METHODE 1
    public double getExamGrade(Examen examen, Etudiants etudiants, Instant t) {
        return notesEleves.stream()
                .filter(g -> g.getExamen().equals(examen) && g.getEtudiant().equals(etudiants))
                .findFirst()
                .map(g -> g.getNotesAt(t))
                .orElse(0.0);
    }



    //METHODE 2
    public double getCourseGrade(Cours cours, Etudiants etudiants, Instant t) {
        List<NotesEleves> studentGrades = notesEleves.stream()
                .filter(g -> g.getEtudiant().equals(etudiants) && g.getExamen().getCours().equals(cours))
                .toList();

        double total = 0;
        int totalCoeff = 0;
        for (NotesEleves g : studentGrades) {
            double val = g.getNotesAt(t);
            int coeff = g.getExamen().getCoefficient();
            total += val * coeff;
            totalCoeff += coeff;
        }
        return (totalCoeff == 0) ? 0 : total / totalCoeff;
    }
}
