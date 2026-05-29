package lab10;

import lab11.IStudentiExport;
import lab11.Student;

import java.util.List;

public class StudentiInFisierXlsx implements IStudentiExport {
    private String fileName;

    public StudentiInFisierXlsx(String fileName) {
        this.fileName = fileName;
    }

    @Override
    public void doExport(List<Student> studenti) {
        // Aici ar veni logica de Apache POI pentru generarea fisierului Excel
        System.out.println("Export simulat in fisierul Excel: " + fileName);
    }
}
