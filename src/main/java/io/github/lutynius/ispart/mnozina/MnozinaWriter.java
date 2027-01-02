package io.github.lutynius.ispart.mnozina;

import io.github.lutynius.ispart.storage.CaseType;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

public class MnozinaWriter
{
    public static void createFile(Path path) throws IOException {
        Files.createFile(path);
    }

    public static void writeHeader(Path path) throws IOException {
        Files.writeString(path, "@ MNOZINA\n", StandardOpenOption.APPEND);
    }

    public static void writeTitle(Path path, String title) throws IOException {
        Files.writeString(path, "# " + title + "\n", StandardOpenOption.APPEND);
    }

    public static void writeSeperator(Path path) throws IOException {
        Files.writeString(path, ">>\n", StandardOpenOption.APPEND);
    }

    public static void writeCaseType(Path path, CaseType caseType) throws IOException {
        if (caseType == CaseType.CASENSITIVE) {
            Files.writeString(path, "⬤ CASENSITIVE\n", StandardOpenOption.APPEND);
        }
        else {
            Files.writeString(path, "⬤ CASEDIFF\n", StandardOpenOption.APPEND);
        }
    }

    public static void writeElementAmountPerRow(Path path, int amount) throws IOException{
        Files.writeString(path, "◯ ELEMENTS-PER-ROW=" + amount + "\n", StandardOpenOption.APPEND);
    }

    public static void writeElement(Path path, String element) throws IOException {
        HashSet<String> set = MnozinaReader.getHashSet(path);
        CaseType type = MnozinaReader.getCaseType(path);
        int elementsPerRow = MnozinaReader.getElementsPerRow(path);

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

        if (lines.size() < 6){
            Files.writeString(path, element + ";", StandardOpenOption.APPEND);
        }
        else if (elementsInLastRow.length >= elementsPerRow){
            Files.writeString(path, "\n" + element + ";", StandardOpenOption.APPEND);
        }
        else {
            Files.writeString(path, element + ";", StandardOpenOption.APPEND);
        }
    }

    public static void write(MnozinaData data) throws IOException {
        int elementsPerRow = data.getElementsPerRow();
        HashSet<String> set = data.getSet();

        Path temporaryFile = Path.of(data.getPath().toString() + ".tmp");
        Files.writeString(temporaryFile, "@ MNOZINA\n");
        Files.writeString(temporaryFile, "# " + data.getTitle() + "\n", StandardOpenOption.APPEND);
        Files.writeString(temporaryFile, "⬤ " + data.getType() + "\n", StandardOpenOption.APPEND);
        Files.writeString(temporaryFile, "◯ ELEMENTS-PER-ROW=" + elementsPerRow + "\n", StandardOpenOption.APPEND);
        Files.writeString(temporaryFile, ">>\n", StandardOpenOption.APPEND);

        List<String> lines;
        for (String element : set){
            lines = Files.readAllLines(temporaryFile);
            if (lines.getLast().split(";").length < elementsPerRow){
                Files.writeString(temporaryFile, element + ";", StandardOpenOption.APPEND);
            }
            else if (lines.getLast().split(";").length >= elementsPerRow){
                Files.writeString(temporaryFile, "\n" + element + ";", StandardOpenOption.APPEND);
            }
        }
        lines = Files.readAllLines(temporaryFile);

        Files.write(data.getPath(), lines);
        Files.delete(temporaryFile);
    }
}
