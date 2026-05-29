package lab11;

import java.util.List;

public class TimeExecution implements ITimeExecution {
    protected IStudentiExport exporter;

    public TimeExecution(IStudentiExport exporter) {
        this.exporter = exporter;
    }

    @Override
    public long executionTime(List<Student> studenti) {
        if (exporter != null) {
            exporter.doExport(studenti);
        }
        return 0;
    }
}
