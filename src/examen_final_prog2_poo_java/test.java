package examen_final_prog2_poo_java;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class test {
    public static void main(String[] args) throws InterruptedException {
        Tuteurs t1 = new Tuteurs(1, "Rakoto", "Jean", LocalDate.of(1970, 1, 1), "rakoto@mail.com", "034000111", "Père");E prof = new Teacher(1, "Rabe", "Paul", LocalDate.of(1980, 5, 10), "rabe@mail.com", "034123456", "Backend");
        Etudiants s1 = new Etudiants(1, "Andry", "Michel", LocalDate.of(2000, 3, 15), "andry@mail.com", "034987654", "Groupe A", t1);

        Cours prog2 = new Cours(1, "PROG2", 6, prof);
        Examen exam1 = new Examen(1, "DS1", prog2, LocalDateTime.now(), 2);
        Examen exam2 = new Examen(2, "DS2", prog2, LocalDateTime.now().plusDays(30), 3);

        Instant now = Instant.now();


        NotesEleves g1 = new NotesEleves(s1, exam1, 12, now, "Note initiale");
        g1.updateNotes(14, now.plusSeconds(5), "Correction erreur de saisie");

        NotesEleves g2 = new NotesEleves(s1, exam2, 15, now, "Note initiale");

        List<NotesEleves> allGrades = List.of(g1, g2);
        NotesFinal service = new NotesFinal(allGrades);

        System.out.println("Note DS1 à t0 : " + service.getExamGrade(exam1, s1, now));
        System.out.println("Note DS1 après correction : " + service.getExamGrade(exam1, s1, now.plusSeconds(10)));
        System.out.println("Note finale PROG2 : " + service.getCourseGrade(prog2, s1, now.plusSeconds(10)));
    }
}
