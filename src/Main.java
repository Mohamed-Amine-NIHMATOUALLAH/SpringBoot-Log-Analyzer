import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static java.util.concurrent.TimeUnit.HOURS;
import static java.util.stream.Collectors.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws InterruptedException {
        Path logDir = Paths.get("logs");

        List<Path> files;
        try (Stream<Path> paths = Files.list(logDir)) {
            files = paths.filter(Files::isRegularFile).collect(Collectors.toList());
        } catch (IOException e) {
            System.err.println("Erreur accès dossier logs : " + e.getMessage());
            return;
        }

        System.out.println("Traitement avec Threads simples...");
        List<LogEntry> allEntriesThread = Collections.synchronizedList(new CopyOnWriteArrayList<>());

        /*List<Thread> threads = new ArrayList<>();
        for (Path file : files) {
            Thread thread = new Thread(new LogFileThread(file, allEntriesThread));
            thread.start();
            threads.add(thread);

        }

        for (Thread thread : threads){
            thread.join();
        }*/
        int cores = Runtime.getRuntime().availableProcessors();
        ExecutorService threads = Executors.newFixedThreadPool(cores);
        for (Path file : files){
            threads.submit(new LogFileThread(file, allEntriesThread));
        }
        threads.shutdown();
        threads.awaitTermination(1, HOURS);

        afficherStatistiques(allEntriesThread);

    }


    private static void afficherStatistiques(List<LogEntry> entries) {
        System.out.println("Nombre total d’entrées : "+entries.size());
        Map<String, Long> mapentries = entries.stream().collect(Collectors.groupingBy(LogEntry::getLevel, Collectors.counting()));
        System.out.println("Niveau ERROR :"+mapentries.getOrDefault("ERROR",0L));
        System.out.println("Niveau INFO :"+mapentries.getOrDefault("INFO",0L));
        System.out.println("Niveau WARN :"+mapentries.getOrDefault("WARN",0L));
        Optional<LogEntry> plusActif = entries.stream()
                .filter(logEntry -> logEntry.getMessage().contains("logged in"))
                .max(Comparator.comparing(LogEntry::getTimestamp));
        Long nblog =  entries.stream().filter(logEntry -> logEntry.getMessage().contains("logged in")&& logEntry.getLogger().equals(plusActif.get().getLogger())).count();
        System.out.println("Logger le plus actif : " + plusActif.get().getLogger() +"avec "+nblog+" logs");

        Long nbERRORLog = entries.stream().filter(logEntry -> logEntry.getLevel().equals("ERROR") && logEntry.getMessage().contains("logged in")).count();
        System.out.println("Nombre de logs ERROR :"+nbERRORLog);
    }
}