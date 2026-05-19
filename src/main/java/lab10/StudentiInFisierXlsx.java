package lab10;

import java.io.FileWriter;
import java.io.IOException;
import java.util.List;
import java.util.ArrayList;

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
