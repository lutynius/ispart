package io.github.lutynius.ispart.mnozina;

import io.github.lutynius.ispart.storage.CaseType;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class MnozinaReader
{
    public static void checkIfValidFile(String path) throws IOException {
        List<String> lines = Files.readAllLines(Path.of(path + ".mnozina"));
        if (lines.size() < 5){
            throw new IllegalStateException("Invalid file state. Missing either header, title, type, elements-per-row, or a separator.");
        }
        if (!(lines.get(0).equals("@ MNOZINA"))) {
            throw new IllegalStateException("Missing a valid header. Must be '@ MNOZINA'.");
        }
        if (!(lines.get(1).startsWith("# "))) {
            throw new IllegalStateException("Missing a valid title. Must start with '# '.");
        }
        if (!(lines.get(2).equals("⬤ CASENSITIVE") || lines.get(2).equals("⬤ CASEDIFF"))){
            throw new IllegalStateException("Missing a valid type. Must be either '⬤ CASENSITIVE' (case-sensitive) or '⬤ CASEDIFF' (case-indifferent).");
        }
        String prefix = "◯ ELEMENTS-PER-ROW=";
        if (lines.get(3).startsWith(prefix)){
            String tail = lines.get(3).substring(prefix.length());
            try {
                int value = Integer.parseInt(tail);
                if (value <= 0){
                    throw new IllegalStateException("Missing a valid elements-per-row. Value must be an integer above 0.");
                }
            }
            catch (NumberFormatException nfe) {
                throw new IllegalStateException("Missing a valid elements-per-row. Value must be an integer above 0.");
            }
        }
        else {
            throw new IllegalStateException("Missing a valid elements-per-row. Must start with '◯ ELEMENTS-PER-ROW=' followed by a positive integer.");
        }

        if (!(lines.get(4).equals(">>"))) {
            throw new IllegalStateException("Missing a valid separator. Must be '>>'.");
        }
    }

    public static List<String> getFileParameters(String path) throws IOException {
        checkIfValidFile(path);

        List<String> lines = Files.readAllLines(Path.of(path + ".mnozina"));

        String title = lines.get(1).substring(2);
        String caseType = lines.get(2).substring(2);
        String elementsPerRow = lines.get(3).substring(19);
        int elementAmount = getSize(path);
        return new ArrayList<>(List.of(path + ".mnozina", title, caseType, elementsPerRow, String.valueOf(elementAmount)));
    }

    public static String getTitle(String path) throws IOException {
        checkIfValidFile(path);

        List<String> lines = Files.readAllLines(Path.of(path + ".mnozina"));
        String title = lines.get(1).substring(2);
        return title;
    }

    public static CaseType getCaseType(String path) throws IOException {
        checkIfValidFile(path);

        List<String> lines = Files.readAllLines(Path.of(path + ".mnozina"));
        String caseType = lines.get(2).substring(2);
        if (caseType.equals("CASENSITIVE")){
            return CaseType.CASENSITIVE;
        }
        else if (caseType.equals("CASEDIFF")){
            return CaseType.CASEDIFF;
        }
        else {
            throw new IllegalStateException("Missing a valid type. Must be either '⬤ CASENSITIVE' (case-sensitive) or '⬤ CASEDIFF' (case-indifferent).");
        }
    }

    public static int getElementsPerRow(String path) throws IOException {
        checkIfValidFile(path);

        List<String> lines = Files.readAllLines(Path.of(path + ".mnozina"));
        String elementsPerRow = lines.get(3).substring(19);
        return Integer.parseInt(elementsPerRow);
    }

    public static HashSet<String> getHashSet(String path){
        try {
            checkIfValidFile(path);

            HashSet<String> hashSet = new HashSet<>();
            List<String> lines = Files.readAllLines(Path.of(path + ".mnozina"));

            for (int row = 5; row < lines.size(); row++){
                String[] elementsInRow = lines.get(row).split(";");
                for (String element : elementsInRow){
                    hashSet.add(element);
                }
            }
            return hashSet;
        }
        catch (IOException ioe) {
            System.out.println("ERROR: " + ioe.getMessage());
        }
        return null;
    }

    public static int getSize(String path) throws IOException {
        checkIfValidFile(path);

        int amount = 0;
        List<String> lines = Files.readAllLines(Path.of(path + ".mnozina"));

        for (int row = 5; row < lines.size(); row++){
            String[] elementsInRow = lines.get(row).split(";");
            for (String element : elementsInRow){
                amount++;
            }
        }
        return amount;
    }

    public static boolean contains(String path, String target) throws IOException {
        List<String> lines = Files.readAllLines(Path.of(path + ".mnozina"));

        for (int row = 5; row < lines.size(); row++){
            String[] elementsInRow = lines.get(row).split(";");
            for (String candidate : elementsInRow){
                if (candidate.equals(target)){
                    return true;
                }
            }
        }
        return false;
    }

    public static void listOut(String path) throws IOException {
        List<String> lines = Files.readAllLines(Path.of(path + ".mnozina"));

        for (int row = 5; row < lines.size(); row++){
            String[] elements = lines.get(row).split(";");
            for (String element : elements){
                System.out.println(element);
            }
        }
    }
}
