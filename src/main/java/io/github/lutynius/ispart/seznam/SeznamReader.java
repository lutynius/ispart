package io.github.lutynius.ispart.seznam;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class SeznamReader {
    public static void checkIfValidFile(String path) throws IOException {
        List<String> lines = Files.readAllLines(Path.of(path + ".seznam"));
        if (lines.size() < 3) {
            throw new IOException("File parameters are invalid. There must be at least 3 rows of content for every .seznam file.");
        }
        if (!(lines.get(0).equals("@ SEZNAM"))) {
            throw new IOException("Header is invalid. Header has to be on row 1 and it must be '@ SEZNAM'.");
        }
        if (!(lines.get(1).startsWith("# "))) {
            throw new IOException("Title is invalid. Title has to be on row 2 and it must start with '# '.");
        }
        if (!(lines.get(2).equals(">>"))) {
            throw new IOException("Separator is invalid. Separator has to be on row 3 and it must be '>>'.");
        }
    }

    public static List<String> getFileParameters(String path) throws IOException {
        checkIfValidFile(path);

        List<String> lines = Files.readAllLines(Path.of(path + ".seznam"));

        String title = lines.get(1).substring(2);
        int elementAmount = getElementAmount(path);
        return new ArrayList<>(List.of(path + ".seznam", title, String.valueOf(elementAmount)));
    }

    public static String getTitle(String path) throws IOException {
        checkIfValidFile(path);

        List<String> lines = Files.readAllLines(Path.of(path + ".seznam"));
        String title = lines.get(1).substring(2);
        return title;
    }

    public static int getElementAmount(String path) throws IOException {
        checkIfValidFile(path);

        List<String> lines = Files.readAllLines(Path.of(path + ".seznam"));
        int elementAmount = lines.size() - 3;
        return elementAmount;
    }

    public static String getLastElement(String path) throws IOException {
        checkIfValidFile(path);

        List<String> lines = Files.readAllLines(Path.of(path + ".seznam"));
        String lastElement = lines.getLast().substring(3);
        return lastElement;
    }

    public static String getFirstElement(String path) throws IOException {
        checkIfValidFile(path);

        List<String> lines = Files.readAllLines(Path.of(path + ".seznam"));
        String firstElement = lines.get(3).substring(3);
        return firstElement;
    }

    public static String getElement(String path, int ordinal) throws IOException {
        checkIfValidFile(path);

        if (ordinal < 1) {throw new IllegalArgumentException("Elements aren't ordered in the negatives or zero index.");}
        List<String> lines = Files.readAllLines(Path.of(path + ".seznam"));
        String element = lines.get(ordinal + 2).substring(3);
        return element;
    }

    public static ArrayList<String> getArrayList(String path){
        try {
            checkIfValidFile(path);

            List<String> lines = Files.readAllLines(Path.of(path + ".seznam"));
            ArrayList<String> elements = new ArrayList<>();
            for (int row = 3; row < lines.size(); row++){
                String element = lines.get(row).substring(3);
                elements.add(element);
            }
            return elements;
        }
        catch (IOException ioe) {
            System.out.println("ERROR: " + ioe.getMessage());
        }
        return null;
    }
}