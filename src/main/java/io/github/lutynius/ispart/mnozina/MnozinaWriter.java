package io.github.lutynius.ispart.mnozina;

import io.github.lutynius.ispart.storage.CaseType;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.HashSet;
import java.util.List;

public class MnozinaWriter
{
    public static void createFile(String path) throws IOException {
        Files.createFile(Path.of(path + ".mnozina"));
    }

    public static void writeHeader(String path) throws IOException {
        Files.writeString(Path.of(path + ".mnozina"), "@ MNOZINA\n", StandardOpenOption.APPEND);
    }

    public static void writeTitle(String path, String title) throws IOException {
        Files.writeString(Path.of(path + ".mnozina"), "# " + title + "\n", StandardOpenOption.APPEND);
    }

    public static void writeSeperator(String path) throws IOException {
        Files.writeString(Path.of(path + ".mnozina"), ">>\n", StandardOpenOption.APPEND);
    }

    public static void writeCaseType(String path, CaseType caseType) throws IOException {
        if (caseType == CaseType.CASENSITIVE) {
            Files.writeString(Path.of(path + ".mnozina"), "⬤ CASENSITIVE\n", StandardOpenOption.APPEND);
        }
        else {
            Files.writeString(Path.of(path + ".mnozina"), "⬤ CASEDIFF\n", StandardOpenOption.APPEND);
        }
    }

    public static void writeElementAmountPerRow(String path, int amount) throws IOException{
        Files.writeString(Path.of(path + ".mnozina"), "◯ ELEMENTS-PER-ROW=" + amount + "\n", StandardOpenOption.APPEND);
    }

    public static void writeElement(String name, String element) throws IOException {
        Path path = Path.of(name + ".mnozina");

        HashSet<String> set = MnozinaReader.getHashSet(name);
        CaseType type = MnozinaReader.getCaseType(name);
        int elementsPerRow = MnozinaReader.getElementsPerRow(name);

        if (type == CaseType.CASENSITIVE){
            if (set.contains(element)) {
                throw new IllegalArgumentException("Duplicate element: " + element);
            }
        }
        if (type == CaseType.CASEDIFF){
            element = element.toLowerCase();
            if (set.contains(element)){
                throw new IllegalArgumentException("Duplicate element: " + element);
            }
        }

        List<String> lines = Files.readAllLines(path);
        String[] elementsInLastRow = lines.getLast().split(";");

        if (lines.size() == 5){
            Files.writeString(path, element + ";", StandardOpenOption.APPEND);
        }
        else if (elementsInLastRow.length < elementsPerRow){
            Files.writeString(path, element + ";", StandardOpenOption.APPEND);
        }
        else {
            Files.writeString(path, "\n" + element + ";", StandardOpenOption.APPEND);
        }
    }
}
