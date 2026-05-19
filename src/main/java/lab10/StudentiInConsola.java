package lab10;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class StudentiInConsola implements IStudentiExport {
        @Override
        public void doExport(List<Student> studenti) {
            System.out.println("--- Export Studenti in Consola ---");
            for (Student s : studenti) {
                System.out.println(s.toString());
            }
        }
}


