package io.github.lutynius.ispart.seznam;

import io.github.lutynius.ispart.objectory.SeznamData;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class SeznamReader {

    public static void checkIfValidFile(Path path) throws IOException {
        List<String> lines = Files.readAllLines(path);

        if (lines.size() < 3) {
            throw new IllegalStateException("File parameters are invalid. There must be at least 3 rows of content for every .seznam file.");
        }
        if (!(lines.get(0).equals("@ SEZNAM"))) {
            throw new IllegalStateException("Header is invalid. Header has to be on row 1 and it must be '@ SEZNAM'.");
        }
        if (!(lines.get(1).startsWith("# "))) {
            throw new IllegalStateException("Title is invalid. Title has to be on row 2 and it must start with '# '.");
        }
        if (!(lines.get(2).equals(">>"))) {
            throw new IllegalStateException("Separator is invalid. Separator has to be on row 3 and it must be '>>'.");
        }
    }

    public static List<String> getFileParameters(Path path) throws IOException {
        List<String> lines = Files.readAllLines(path);

        String title = lines.get(1).substring(2);
        int elementAmount = getSize(path);
        return new ArrayList<>(List.of(String.valueOf(path), title, String.valueOf(elementAmount)));
    }

    public static String getTitle(Path path) throws IOException {
        checkIfValidFile(path);

        List<String> lines = Files.readAllLines(path);
        String title = lines.get(1).substring(2);
        return title;
    }

    public static int getSize(Path path) throws IOException {
        checkIfValidFile(path);

        List<String> lines = Files.readAllLines(path);
        int elementAmount = lines.size() - 3;
        return elementAmount;
    }

    public static String getLastElement(Path path) throws IOException {
        checkIfValidFile(path);

        List<String> lines = Files.readAllLines(path);
        if (lines.size() < 4){
            throw new IllegalStateException("You cannot get the last element in an empty .seznam file");
        }
        String line = lines.getLast();
        int dot = line.indexOf(". ");
        String element = line.substring(dot + 2);
        return element;
    }

    public static String getFirstElement(Path path) throws IOException {
        checkIfValidFile(path);

        List<String> lines = Files.readAllLines(path);
        if (lines.size() < 4){
            throw new IllegalStateException("You cannot get the first element in an empty .seznam file");
        }
        String line = lines.get(3);
        int dot = line.indexOf(". ");
        String element = line.substring(dot + 2);
        return element;
    }

    public static String getElement(Path path, int ordinal) throws IOException {
        checkIfValidFile(path);

        if (ordinal < 1){
            throw new IllegalArgumentException("Ordinal must be an integer above 0.");
        }
        else if (ordinal > getSize(path)){
            throw new IllegalArgumentException("Ordinal cannot exceed the amount of elements.");
        }
        List<String> lines = Files.readAllLines(path);
        String line = lines.get(ordinal + 2);
        int dot = line.indexOf(". ");
        String element = line.substring(dot + 2);
        return element;
    }

    public static ArrayList<String> getArrayList(Path path) throws IOException {
        List<String> lines = Files.readAllLines(path);
        ArrayList<String> elements = new ArrayList<>();

        for (int row = 3; row < lines.size(); row++){
            String line = lines.get(row);
            int dot = line.indexOf(". ");
            String element = line.substring(dot + 2);
            elements.add(element);
            //.strip();
        }
        return elements;
    }

    public static boolean contains(Path path, String target) throws IOException{
        List<String> lines = Files.readAllLines(path);

        for (int row = 3; row < lines.size(); row++){
            String line = lines.get(row);
            int dot = line.indexOf(". ");
            String candidate = line.substring(dot + 2);
            if (candidate.equals(target)){
                return true;
            }
        }
        return false;
    }

    public static void listOut(Path path) throws IOException {
        List<String> lines = Files.readAllLines(path);

        for (int row = 3; row < lines.size(); row++){
            String line = lines.get(row);
            System.out.println(line);
        }
    }

    public static SeznamData readFile(Path path) throws IOException {
        List<String> lines = Files.readAllLines(path);

        String title = lines.get(1).substring(2);
        ArrayList<String> elements = new ArrayList<>();

        for (int row = 3; row < lines.size(); row++){
            String line = lines.get(row);
            int dot = line.indexOf(". ");
            String element = line.substring(dot + 2);
            elements.add(element);
            //.strip();
        }
        return new SeznamData(path, title, elements);
    }
}