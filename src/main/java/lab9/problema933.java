package lab9;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

class Student {
    private int id;
    private String prenume;
    private String nume;
    private String grupa;
    private double nota;

    public Student(int id, String prenume, String nume, String grupa, double nota) {
        this.id = id;
        this.prenume = prenume;
        this.nume = nume;
        this.grupa = grupa;
        this.nota = nota;
    }

    public double getNota() { return nota; }
    public int getId() { return id; }
    public String getPrenume() { return prenume; }
    public String getNume() { return nume; }
    public String getGrupa() { return grupa; }

    @Override
    public String toString() {
        return prenume + " " + nume + " (Nota: " + nota + ")";
    }
}
public class problema933 {
    public static void main(String[] args) {
        List<Student> studentiCuNote = Arrays.asList(
                new Student(1025, "Andrei", "Popa", "ISM141/2", 8.70),
                new Student(1024, "Ioan", "Mihalcea", "ISM141/1", 10),
                new Student(1026, "Anamaria", "Prodan", "TI131/1", 8.90),
                new Student(1029, "Bianca", "Popescu", "TI131/1", 10),
                new Student(1029, "Maria", "Pana", "TI131/2", 4.10),
                new Student(1029, "Gabriela", "Mohanu", "TI131/2", 7.33),
                new Student(1029, "Marius", "Nasta", "TI131/2", 3.20),
                new Student(1029, "Marius", "Nasta", "TI131/1", 5.12),
                new Student(1029, "Andrei", "Dobrescu", "TI131/2", 2.22)
        );
        System.out.println("Studentii cu nota 10: ");
        studentiCuNote.stream()
                .filter(s -> s.getNota() == 10)
                .forEach(System.out::println);
        System.out.println("Studentii cu nota sub 5:");
        studentiCuNote.stream()
                .filter(s -> s.getNota() < 5)
                .forEach(System.out::println);
        System.out.println("Studentii cu nota mai mica ca 4:");
        List<Student> studentiModificati = studentiCuNote.stream()
                .map(s -> s.getNota() < 4
                        ? new Student(s.getId(), s.getPrenume(), s.getNume(), s.getGrupa(), 4.0)
                        : s)
                .collect(Collectors.toList());
        studentiModificati.forEach(System.out::println);
        System.out.println("Suma notelor tuturor studentilor este:");
        double sumaNotelor = studentiCuNote.stream()
                .map(Student::getNota)
                .reduce(0.0, Double::sum);
        System.out.println("Suma notelor tuturor studentilor: " + sumaNotelor);
        double media = sumaNotelor / studentiCuNote.size();
        System.out.println("Media notelor este: " + media);
    }
}
