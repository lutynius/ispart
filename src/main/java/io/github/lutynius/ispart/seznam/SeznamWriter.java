package io.github.lutynius.ispart.seznam;

import java.io.IOException;
import java.nio.file.*;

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
}
