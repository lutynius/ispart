package io.github.lutynius.ispart.seznam;

import io.github.lutynius.ispart.storage.Texts;

import java.io.IOException;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.List;

public class SeznamOperations
{
    public static void buildFile(String name, String title){
        Path path = Path.of(name + ".seznam");

        try {
            SeznamWriter.createFile(path);
            SeznamWriter.writeHeader(path);
            SeznamWriter.writeTitle(path, title);
            SeznamWriter.writeSeperator(path);
        }
        catch (FileAlreadyExistsException faee){
            System.out.println(Texts.suchFileExists(String.valueOf(path)));
        }
        catch (IOException ioe){
            System.out.println(Texts.genericIOExceptionMessageFallback(ioe.getMessage()));
        }
    }

    public static void printFileParameters(String name){
        Path path = Path.of(name);

        try {
            SeznamReader.checkIfValidFile(path);
            List<String> parameters = SeznamReader.getFileParameters(path);
            System.out.println("Title: " + parameters.get(1));
            System.out.println("Amount of elements: " + parameters.get(2));
        }
        catch (IllegalStateException ise){
            System.out.println("Error: " + ise.getMessage());
        }
        catch (NoSuchFileException nsfe){
            System.out.println(Texts.noSuchFileMessage(name));
        }
        catch (IOException ioe){
            System.out.println(Texts.genericIOExceptionMessageFallback(ioe.getMessage()));
        }
    }

    public static void printTitle(String name){
        Path path = Path.of(name);

        try {
            SeznamReader.checkIfValidFile(path);
            System.out.println(SeznamReader.getTitle(path));
        }
        catch (IllegalStateException ise){
            System.out.println("Error: " + ise.getMessage());
        }
        catch (NoSuchFileException nsfe){
            System.out.println(Texts.noSuchFileMessage(name));
        }
        catch (IOException ioe){
            System.out.println(Texts.genericIOExceptionMessageFallback(ioe.getMessage()));
        }
    }

    public static void addElement(String name, String element){
        Path path = Path.of(name);

        try {
            SeznamReader.checkIfValidFile(path);
            SeznamWriter.writeElement(path, element);
        }
        catch (IllegalStateException ise){
            System.out.println("Error: " + ise.getMessage());
        }
        catch (NoSuchFileException nsfe){
            System.out.println(Texts.noSuchFileMessage(name));
        }
        catch (IOException ioe){
            System.out.println(Texts.genericIOExceptionMessageFallback(ioe.getMessage()));
        }
    }

    public static void printSize(String name){
        Path path = Path.of(name);

        try {
            SeznamReader.checkIfValidFile(path);
            System.out.println(SeznamReader.getSize(path));
        }
        catch (IllegalStateException | IllegalArgumentException ise){
            System.out.println("Error: " + ise.getMessage());
        }
        catch (NoSuchFileException nsfe){
            System.out.println(Texts.noSuchFileMessage(name));
        }
        catch (IOException ioe){
            System.out.println(Texts.genericIOExceptionMessageFallback(ioe.getMessage()));
        }
    }

    public static void printFirstElement(String name){
        Path path = Path.of(name + ".seznam");

        try {
            SeznamReader.checkIfValidFile(path);
            System.out.println(SeznamReader.getFirstElement(path));
        }
        catch (IndexOutOfBoundsException ioobe){
            System.out.println("Error: " + ioobe);
        }
        catch (IllegalStateException | IllegalArgumentException ise){
            System.out.println("Error: " + ise.getMessage());
        }
        catch (NoSuchFileException nsfe){
            System.out.println(Texts.noSuchFileMessage(String.valueOf(path)));
        }
        catch (IOException ioe){
            System.out.println(Texts.genericIOExceptionMessageFallback(ioe.getMessage()));
        }
    }

    public static void printLastElement(String name){
        Path path = Path.of(name + ".seznam");

        try {
            SeznamReader.checkIfValidFile(path);
            System.out.println(SeznamReader.getLastElement(path));
        }
        catch (IndexOutOfBoundsException ioobe){
            System.out.println("idk crashed");
        }
        catch (IllegalStateException | IllegalArgumentException ise){
            System.out.println("Error: " + ise.getMessage());
        }
        catch (NoSuchFileException nsfe){
            System.out.println(Texts.noSuchFileMessage(String.valueOf(path)));
        }
        catch (IOException ioe){
            System.out.println(Texts.genericIOExceptionMessageFallback(ioe.getMessage()));
        }
    }

    public static void printElement(String name, String ordinal){
        Path path = Path.of(name + ".seznam");

        try {
            SeznamReader.checkIfValidFile(path);
            System.out.println(SeznamReader.getElement(path, Integer.parseInt(ordinal)));
        }
        catch (IndexOutOfBoundsException ioobe){
            System.out.println("Error: Something very unexpected happened\n" + Texts.FOR_MORE_INFO_MESSAGE);
        }
        catch (NumberFormatException nfe){
            System.out.println("Error: Ordinal must be an integer above 0.");
        }
        catch (IllegalStateException | IllegalArgumentException ise){
            System.out.println("Error: " + ise.getMessage());
        }
        catch (NoSuchFileException nsfe){
            System.out.println(Texts.noSuchFileMessage(String.valueOf(path)));
        }
        catch (IOException ioe){
            System.out.println(Texts.genericIOExceptionMessageFallback(ioe.getMessage()));
        }
    }

    public static void printArrayList(String name){
        Path path = Path.of(name + ".seznam");

        try {
            SeznamReader.checkIfValidFile(path);
            System.out.println(SeznamReader.getArrayList(path));
        }
        catch (IllegalStateException ise) {
            System.out.println("Error: " + ise.getMessage());
        }
        catch (NoSuchFileException nsfe){
            System.out.println(Texts.noSuchFileMessage(String.valueOf(path)));
        }
        catch (IOException ioe){
            System.out.println(Texts.genericIOExceptionMessageFallback(ioe.getMessage()));
        }
    }

    public static void contains(String name, String element){
        Path path = Path.of(name);

        try {
            SeznamReader.checkIfValidFile(path);
            System.out.println(SeznamReader.contains(path, element));
        }
        catch (IllegalStateException ise){
            System.out.println("Error: " + ise.getMessage());
        }
        catch (NoSuchFileException nsfe){
            System.out.println(Texts.noSuchFileMessage(name));
        }
        catch (IOException ioe){
            System.out.println(Texts.genericIOExceptionMessageFallback(ioe.getMessage()));
        }
    }

    public static void listOut(String name) {
        Path path = Path.of(name);

        try {
            SeznamReader.checkIfValidFile(path);
            SeznamReader.listOut(path);
        }
        catch (IllegalStateException ise) {
            System.out.println("Error: " + ise.getMessage());
        }
        catch (NoSuchFileException nsfe) {
            System.out.println(Texts.noSuchFileMessage(name));
        }
        catch (IOException ioe) {
            System.out.println(Texts.genericIOExceptionMessageFallback(ioe.getMessage()));
        }
    }
}
