package ro.ulbs.proiectaresoftware.students;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        String studentFile = "src/main/java/lab4/studenti.txt";
        String noteFile = "src/main/java/lab4/note_anon.txt";
        Map<Integer, Student> studentMap = new HashMap<>();

        try {
            List<String> studentLines = Files.readAllLines(Paths.get(studentFile));
            for (String line : studentLines) {
                String[] parts = line.split(",");
                if (parts.length < 4) continue;
                int id = Integer.parseInt(parts[0].trim());
                Student s = new Student(id, parts[1].trim(), parts[2].trim(), parts[3].trim());
                studentMap.put(id, s);
            }

            List<String> noteLines = Files.readAllLines(Paths.get(noteFile));
            for (String line : noteLines) {
                String[] parts = line.split(",");
                if (parts.length < 2) continue;
                int id = Integer.parseInt(parts[0].trim());
                float nota = Float.parseFloat(parts[1].trim());

                if (studentMap.containsKey(id)) {
                    studentMap.get(id).setNota(nota);
                }
            }

            for (Student s : studentMap.values()) {
                System.out.println(s);
            }
        } catch (IOException | NumberFormatException e) {
            System.out.println("Eroare: " + e.getMessage());
        }
    }
}
