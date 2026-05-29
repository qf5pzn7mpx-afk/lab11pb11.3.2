package lab10;

import lab11.IStudentiExport;
import lab11.Student;

import java.io.FileWriter;
import java.io.IOException;
import java.util.List;


    public class StudentiInFisierText implements IStudentiExport {
        private String fileName;

        public StudentiInFisierText(String fileName) {
            this.fileName = fileName;
        }

        @Override
        public void doExport(List<Student> studenti) {
            try (FileWriter writer = new FileWriter(fileName)) {
                for (Student s : studenti) {
                    writer.write(s.toString() + System.lineSeparator());
                }
                System.out.println("Export realizat cu succes in: " + fileName);
            } catch (IOException e) {
                System.err.println("Eroare la scrierea in fisier: " + e.getMessage());
            }
        }
    }

