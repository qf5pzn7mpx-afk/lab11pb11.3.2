package lab10;

import lab11.IStudentiExport;
import lab11.Student;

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


