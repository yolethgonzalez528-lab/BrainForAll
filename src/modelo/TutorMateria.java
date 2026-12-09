package modelo;

public class TutorMateria {

    private int id_tutor_materia;
    private int id_tutor;
    private int id_materia;

    public TutorMateria() {
    }

    public TutorMateria(int id_tutor_materia, int id_tutor, int id_materia) {
        this.id_tutor_materia = id_tutor_materia;
        this.id_tutor = id_tutor;
        this.id_materia = id_materia;
    }

    public int getId_tutor_materia() {
        return id_tutor_materia;
    }

    public void setId_tutor_materia(int id_tutor_materia) {
        this.id_tutor_materia = id_tutor_materia;
    }

    public int getId_tutor() {
        return id_tutor;
    }

    public void setId_tutor(int id_tutor) {
        this.id_tutor = id_tutor;
    }

    public int getId_materia() {
        return id_materia;
    }

    public void setId_materia(int id_materia) {
        this.id_materia = id_materia;
    }
    @Override
    public String toString() {
        return "Asignación " + id_tutor_materia;
    }
}