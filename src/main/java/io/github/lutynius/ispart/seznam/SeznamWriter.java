package io.github.lutynius.ispart.seznam;

import io.github.lutynius.ispart.objectory.SeznamData;

import java.io.IOException;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;

public class SeznamWriter
{
    public static void createFile(Path path) throws IOException {
        Files.createFile(path);
    }

    public static void writeHeader(Path path) throws IOException {
        Files.writeString(path, "@ SEZNAM\n", StandardOpenOption.APPEND);
    }

    public static void writeTitle(Path path, String title) throws IOException {
        Files.writeString(path, "# " + title + "\n", StandardOpenOption.APPEND);
    }

    public static void writeSeperator(Path path) throws IOException {
        Files.writeString(path, ">>\n", StandardOpenOption.APPEND);
    }

    public static void writeElement(Path path, String element) throws IOException {
        Files.writeString(path, (SeznamReader.getSize(path) + 1) + ". " + element + "\n", StandardOpenOption.APPEND);
    }

    public static void removeLastElement(Path path) throws IOException {
        List<String> lines = Files.readAllLines(path);
        if (lines.size() <= 3){
            throw new IllegalArgumentException("You cannot remove the 'last' element inside an empty .seznam file.");
        }
        lines.remove(lines.getLast());
        Files.write(path, lines);
    }

    public static void removeFirstElement(Path path) throws IOException {
        List<String> lines = Files.readAllLines(path);
        if (lines.size() <= 3){
            throw new IllegalArgumentException("You cannot remove the 'first' element inside an empty .seznam file.");
        }
        lines.remove(lines.get(3));
        for (int i = 0; i < lines.size() - 3; i++){
            String line = lines.get(3);
            lines.remove(line);
            int dotIndex = line.indexOf(". ");
            String number = line.substring(0, dotIndex);
            int ordinal = Integer.parseInt(number) - 1;
            String number2 = String.valueOf(ordinal);
            line = line.replace(number, number2);
            lines.add(line);
        }
        Files.write(path, lines);
    }

    public static void removeElement(Path path, int ordinal) throws IOException {
        int index = ordinal + 2;
        List<String> lines = Files.readAllLines(path);
        if (lines.size() <= index){
            throw new IllegalArgumentException("You cannot remove the X element because it doesn't exist.");
        }
        lines.remove(lines.get(index));
        for (int i = index; i < lines.size(); i++){
            String line = lines.get(index);
            lines.remove(index);
            int dotIndex = line.indexOf(". ");
            int number = Integer.parseInt(line.substring(0, dotIndex));
            int number2 = number - 1;
            line = line.replace(String.valueOf(number), String.valueOf(number2));
            lines.add(line);
        }
        Files.write(path, lines);
    }

    public static void changeFirstElement(Path path, String newElement) throws IOException {
        List<String> lines = Files.readAllLines(path);
        String line = lines.get(3);
        int dotIndex = line.indexOf(". ");
        String oldElement = line.substring(dotIndex + 2);
        line = line.replace(oldElement, newElement);
        lines.set(3, line);
        Files.write(path, lines);
    }

    public static void changeLastElement(Path path, String newElement) throws IOException {
        List<String> lines = Files.readAllLines(path);
        String line = lines.getLast();
        int dotIndex = line.indexOf(". ");
        String oldElement = line.substring(dotIndex + 2);
        line = line.replace(oldElement, newElement);
        lines.set(lines.size() - 1, line);
        Files.write(path, lines);
    }

    public static void changeElement(Path path, int ordinal, String newElement) throws IOException {
        List<String> lines = Files.readAllLines(path);
        String line = lines.get(ordinal + 2);
        int dotIndex = line.indexOf(". ");
        String oldElement = line.substring(dotIndex + 2);
        line = line.replace(oldElement, newElement);
        lines.set(ordinal + 2, line);
        Files.write(path, lines);
    }

    public static void write(SeznamData data) throws IOException {
        Path temporaryFile = Path.of(data.getPath().toString() + ".tmp");

        System.out.println("Path at rite: " + data.getPath());
        Files.writeString(temporaryFile, "@ SEZNAM\n");
        Files.writeString(temporaryFile, "# " + data.getTitle() + "\n", StandardOpenOption.APPEND);
        Files.writeString(temporaryFile, ">>\n", StandardOpenOption.APPEND);

        ArrayList<String> list = data.getList();

        for (int i = 0; i < list.size(); i++){
            Files.writeString(temporaryFile, (i + 1) + ". " + list.get(i) + "\n", StandardOpenOption.APPEND);
        }

        Files.write(data.getPath(), Files.readAllLines(temporaryFile));
        Files.deleteIfExists(temporaryFile);
    }
}
