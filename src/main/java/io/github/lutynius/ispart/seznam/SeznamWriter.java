package io.github.lutynius.ispart.seznam;

import java.io.IOException;
import java.nio.file.*;

public class SeznamWriter
{
    public static void createFile(String path) throws IOException {
        Files.createFile(Path.of(path + ".seznam"));
    }

    public static void writeHeader(String path) throws IOException {
        Files.writeString(Path.of(path + ".seznam"), "@ SEZNAM\n", StandardOpenOption.APPEND);
    }

    public static void writeTitle(String path, String title) throws IOException {
        Files.writeString(Path.of(path + ".seznam"), "# " + title + "\n", StandardOpenOption.APPEND);
    }

    public static void writeSeperator(String path) throws IOException {
        Files.writeString(Path.of(path + ".seznam"), ">>\n", StandardOpenOption.APPEND);
    }

    public static void writeElement(String path, String element) throws IOException {
        Files.writeString(Path.of(path + ".seznam"), (SeznamReader.getElementAmount(path) + 1) + ". " + element + "\n", StandardOpenOption.APPEND);
    }
}
