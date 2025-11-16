import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class LogParser {
    private static final DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS");
    public static LogEntry parse(String lien){
        String [] parts = lien.split(" ",4);
        LocalDateTime DateTime = LocalDateTime.parse(parts[0]+" "+parts[1],dtf);
        String level = parts[2].substring(1,parts[2].length()-1);
        String [] rest =parts[3].split("-",2);
        String logger = rest[0].trim();
        String message = rest[1].trim();
        return new LogEntry(DateTime,level,logger,message);
    }
}
