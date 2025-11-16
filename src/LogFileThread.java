import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class LogFileThread implements Runnable{
    private Path filePath;
    private List<LogEntry> listLogEntry;

    public LogFileThread(Path filePath, List<LogEntry> listLogEntry) {
        this.filePath = filePath;
        this.listLogEntry = listLogEntry;
    }

    @Override
    public void run() {
        Stream<String> linesFile;
        try {
            linesFile = Files.lines(filePath);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        List<LogEntry> listLog = linesFile.map(l->LogParser.parse(l)).filter(Objects::nonNull).collect(Collectors.toList());

            listLogEntry.addAll(listLog);
    }
}
