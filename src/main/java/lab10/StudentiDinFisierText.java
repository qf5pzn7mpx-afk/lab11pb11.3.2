package lab10;

import lab11.IStudentiImport;
import lab11.Student;

import java.util.ArrayList;
import java.util.List;

public class StudentiDinFisierText implements IStudentiImport {
    private String fileName;

    public StudentiDinFisierText(String fileName) {
        this.fileName = fileName;
    }

    @Override
    public List<Student> doImport() {
        System.out.println("Simulare citire studenti din fisierul text: " + fileName);
        return new ArrayList<>(); // Returneaza o lista simulata
    }
}
