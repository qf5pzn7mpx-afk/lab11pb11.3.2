package lab11;

import java.util.List;

public class TimeExecutionDecorator {
    private IStudentiExport exporter;
    private List<Student> studenti;


    public TimeExecutionDecorator(IStudentiExport exporter, List<Student> studenti) {
        this.exporter = exporter;
        this.studenti = studenti;
    }

    public long executionTime() {

        long startTime = System.currentTimeMillis();

        exporter.doExport(studenti);


        long endTime = System.currentTimeMillis();

        long duration = endTime - startTime;


        System.out.println("-> [Decorator] Timpul de executie pentru " +
                exporter.getClass().getSimpleName() + " a fost de: " + duration + " ms");

        return duration;
    }
}
