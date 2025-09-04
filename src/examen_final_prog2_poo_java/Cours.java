package examen_final_prog2_poo_java;

public class Cours {
    //attribut
    private int id;
    private String label;
    private int credits;
    private Enseignants teacher;

    //constructeur
    public Cours(int id, String label, int credits, E teacher) {
        this.id = id;
        this.label = label;
        this.credits = credits;
        this.teacher = teacher;
    }
    //getter

    public int getId() {
        return id;
    }

    public String getLabel() {
        return label;
    }

    public int getCredits() {
        return credits;
    }

    public Enseignants getTeacher() {
        return teacher;
    }

    @Override
    public String toString() {
        return "Cours{" +
                "id=" + id +
                ", label='" + label + '\'' +
                ", credits=" + credits +
                ", teacher=" + teacher +
                '}';
    }
}
