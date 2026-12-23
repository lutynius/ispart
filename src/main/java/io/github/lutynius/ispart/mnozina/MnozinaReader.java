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
            throw new IOException("File parameters are invalid. There must be at least 3 rows of content for every .seznam file.");
        }
        if (!(lines.get(0).equals("@ MNOZINA"))) {
            throw new IOException("Header is invalid. Header has to be on row 1 and it must be '@ MNOZINA'.");
        }
        if (!(lines.get(1).startsWith("# "))) {
            throw new IOException("Title is invalid. Title has to be on row 2 and it must start with '# '.");
        }
        if (!(lines.get(2).equals("⬤ CASENSITIVE") || lines.get(2).equals("⬤ CASEDIFF"))){
            throw new IOException("Case type is invalid. Case type has to be on row 3 and it must either be '⬤ CASENSITIVE' for case-sensitive set, or '⬤ CASEDIFF' for case-indifferent set.");
        }
        String prefix = "◯ ELEMENTS-PER-ROW=";
        if (lines.get(3).startsWith(prefix)){
            String tail = lines.get(3).substring(prefix.length());
            int value = Integer.parseInt(tail);
        }
        else {
            throw new IOException("Elements-per-row parameter is invalid. Elements-per-row has to be declared on row 4 and it must start with '◯ ELEMENTS-PER-ROW=' followed by an integer number.");
        }

        if (!(lines.get(4).equals(">>"))) {
            throw new IOException("Separator is invalid. Separator has to be on row 3 and it must be '>>'.");
        }
    }

    public static List<String> getFileParameters(String path) throws IOException {
        checkIfValidFile(path);

        List<String> lines = Files.readAllLines(Path.of(path + ".mnozina"));

        String title = lines.get(1).substring(2);
        String caseType = lines.get(2).substring(2);
        String elementsPerRow = lines.get(3).substring(19);
        int elementAmount = getElementAmount(path);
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
            throw new IllegalArgumentException("Hmm case type..");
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

    public static int getElementAmount(String path) throws IOException {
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
}
