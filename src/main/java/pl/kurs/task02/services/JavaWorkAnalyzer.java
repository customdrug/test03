package pl.kurs.task02.services;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.time.DayOfWeek;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.*;

public class JavaWorkAnalyzer {

    /// Zadanie 02:
    /// Zobaczymy kiedy pracujesz, zrob mi ladne zestawienie NAZWA DNIA TYGODNIA -> ILOSC stworzonych plikow
    /// java tego dnia tygodnia (uzyj katalogu w ktorym masz projekty java)
    /// i wklej wynik w komentarz zebym widzial w jakie dni tygodnia najwiecej pracujesz ;)


    public static void printWeeklyWorkSummary(File directory) {
        Map<DayOfWeek, Integer> dayOfWeekIntegerMap = countCreatedFilesByTheDayOfWeek(directory);
        for (DayOfWeek day : DayOfWeek.values()) {
            if (dayOfWeekIntegerMap.containsKey(day))
                System.out.println(day + " -> " + dayOfWeekIntegerMap.get(day));
        }
    }


    private static Map<DayOfWeek, Integer> countCreatedFilesByTheDayOfWeek(File directory) {
        List<File> list = createListOfFoundJavaFiles(directory);
        Map<DayOfWeek, Integer> summary = new HashMap<>();
        for (File f : list) {
            DayOfWeek day = getDayOfWeekFromFile(f);
            if (summary.containsKey(day)) {
                summary.put(day, summary.get(day) + 1);
            } else {
                summary.put(day, 1);
            }
        }
        return Map.copyOf(summary);
    }


    private static DayOfWeek getDayOfWeekFromFile(File f) {
        DayOfWeek dayOfWeek = null;
        try {
            BasicFileAttributes bfa = Files.readAttributes(Path.of(f.getAbsolutePath()), BasicFileAttributes.class);

            long unixCreationTimeInMs = bfa.creationTime().toMillis();
            LocalDateTime ldt = Instant.ofEpochMilli(unixCreationTimeInMs)
                    .atZone(ZoneId.systemDefault())
                    .toLocalDateTime();

            dayOfWeek = ldt.getDayOfWeek();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return dayOfWeek;
    }

    private static void findJavaFiles(File directory, List<File> list) {
        if (!directory.isDirectory())
            throw new RuntimeException("Dany plik nie jest folderem!");
        File[] filesArray = directory.listFiles();
        if (filesArray != null) {
            for (File f : filesArray) {
                if (f.isDirectory()) {
                    findJavaFiles(f, list);
                } else if (f.getName().endsWith(".java")) {
                    list.add(f);
                }
            }
        }
    }

    private static List<File> createListOfFoundJavaFiles(File directory) {
        List<File> list = new ArrayList<>();
        findJavaFiles(directory, list);
        return List.copyOf(list);
    }


}
