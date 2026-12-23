package io.github.lutynius.ispart.mnozina;

import io.github.lutynius.ispart.storage.CaseType;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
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

    public static void writeElement(String path, String element) throws IOException {
        CaseType caseType = MnozinaReader.getCaseType(path);

        if (caseType == CaseType.CASENSITIVE) {
            if (MnozinaReader.getHashSet(path).contains(element)){
                throw new IllegalArgumentException("This way niggers (sensitive)");
            }
        }
        else if (caseType == CaseType.CASEDIFF) {
            if (MnozinaReader.getHashSet(path).contains(element.toLowerCase())){
                throw new IllegalArgumentException("This way niggers (díndifferent)");
            }
        }
        List<String> lines = Files.readAllLines(Path.of(path + ".mnozina"));
        String lastLine = lines.getLast();
        String[] amountOfElementsInLastLine = lastLine.split(";");
        if (lines.size() < 6){
            if (caseType == CaseType.CASEDIFF) {element = element.toLowerCase();}
            Files.writeString(Path.of(path + ".mnozina"), element, StandardOpenOption.APPEND);
        }
        else if (amountOfElementsInLastLine.length < MnozinaReader.getElementsPerRow(path)){
            if (caseType == CaseType.CASEDIFF) {element = element.toLowerCase();}
            lines.set(lines.size() - 1, lastLine + ";" + element);
            Files.write(Path.of(path + ".mnozina"), lines);
        }
        else {
            if (caseType == CaseType.CASEDIFF) {element = element.toLowerCase();}
            Files.writeString(Path.of(path + ".mnozina"), element, StandardOpenOption.APPEND);
        }
    }
}
