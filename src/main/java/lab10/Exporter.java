package lab10;

import lab11.IStudentiExport;
import lab11.Student;

import java.util.List;

public class Exporter {
    void startExport(IStudentiExport strategyInstance, List<Student> students) {
        strategyInstance.doExport(students);
    }
}