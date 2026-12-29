package io.github.lutynius.ispart.seznam;

import io.github.lutynius.ispart.storage.Texts;

import java.io.IOException;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.List;

public class SeznamOperations
{
    private static Path toSeznamPath(String name){
        if (name == null || name.isBlank()){
            throw new IllegalArgumentException("File name cannot be null or blank.");
        }
        else if (name.endsWith(".seznam")){
            return Path.of(name);
        }
        else if (name.endsWith(".mnozina")){
            throw new IllegalArgumentException("You are trying to use .seznam command on a .mnozina file.");
        }
        else {
            return Path.of(name + ".seznam");
        }
    }

    public static void buildFile(String name, String title){
        Path path = null;
        try {
            path = toSeznamPath(name);
            SeznamWriter.createFile(path);
            SeznamWriter.writeHeader(path);
            SeznamWriter.writeTitle(path, title);
            SeznamWriter.writeSeperator(path);
        }
        catch (IllegalStateException | IllegalArgumentException ise){
            System.out.println("Error: " + ise.getMessage());
        }
        catch (FileAlreadyExistsException faee){
            System.out.println(Texts.suchFileExists(String.valueOf(path)));
        }
        catch (IOException ioe){
            System.out.println(Texts.genericIOExceptionMessageFallback(ioe.getMessage()));
        }
    }

    public static void printFileParameters(String name){
        Path path = null;
        try {
            path = toSeznamPath(name);
            SeznamReader.checkIfValidFile(path);
            List<String> parameters = SeznamReader.getFileParameters(path);
            System.out.println("Title: " + parameters.get(1));
            System.out.println("Amount of elements: " + parameters.get(2));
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

    public static void printTitle(String name){
        Path path = null;
        try {
            path = toSeznamPath(name);
            SeznamReader.checkIfValidFile(path);
            System.out.println(SeznamReader.getTitle(path));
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

    public static void addElement(String name, String element){
        Path path = null;
        try {
            path = toSeznamPath(name);
            SeznamReader.checkIfValidFile(path);
            SeznamWriter.writeElement(path, element);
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

    public static void printSize(String name){
        Path path = null;
        try {
            path = toSeznamPath(name);
            SeznamReader.checkIfValidFile(path);
            System.out.println(SeznamReader.getSize(path));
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

    public static void printFirstElement(String name){
        Path path = null;
        try {
            path = toSeznamPath(name);
            SeznamReader.checkIfValidFile(path);
            System.out.println(SeznamReader.getFirstElement(path));
        }
        catch (IndexOutOfBoundsException ioobe){
            System.out.println("Error: Something very unexpected happened\n" + Texts.FOR_MORE_INFO_MESSAGE);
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
        Path path = null;
        try {
            path = toSeznamPath(name);
            SeznamReader.checkIfValidFile(path);
            System.out.println(SeznamReader.getLastElement(path));
        }
        catch (IndexOutOfBoundsException ioobe){
            System.out.println("Error: Something very unexpected happened\n" + Texts.FOR_MORE_INFO_MESSAGE);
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
        Path path = null;
        try {
            path = toSeznamPath(name);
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
        Path path = null;
        try {
            path = toSeznamPath(name);
            SeznamReader.checkIfValidFile(path);
            System.out.println(SeznamReader.getArrayList(path));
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

    public static void contains(String name, String element){
        Path path = null;
        try {
            path = toSeznamPath(name);
            SeznamReader.checkIfValidFile(path);
            System.out.println(SeznamReader.contains(path, element));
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

    public static void listOut(String name) {
        Path path = null;
        try {
            path = toSeznamPath(name);
            SeznamReader.checkIfValidFile(path);
            SeznamReader.listOut(path);
        }
        catch (IllegalStateException | IllegalArgumentException ise){
            System.out.println("Error: " + ise.getMessage());
        }
        catch (NoSuchFileException nsfe) {
            System.out.println(Texts.noSuchFileMessage(String.valueOf(path)));
        }
        catch (IOException ioe) {
            System.out.println(Texts.genericIOExceptionMessageFallback(ioe.getMessage()));
        }
    }

    public static void removeLastElement(String name){
        Path path = null;
        try {
            path = toSeznamPath(name);
            SeznamReader.checkIfValidFile(path);
            SeznamWriter.removeLastElement(path);
        }
        catch (IllegalStateException | IllegalArgumentException ise){
            System.out.println("Error: " + ise.getMessage());
        }
        catch (NoSuchFileException nsfe) {
            System.out.println(Texts.noSuchFileMessage(String.valueOf(path)));
        }
        catch (IOException ioe) {
            System.out.println(Texts.genericIOExceptionMessageFallback(ioe.getMessage()));
        }
    }

    public static void removeFirstElement(String name){
        Path path = null;
        try {
            path = toSeznamPath(name);
            SeznamReader.checkIfValidFile(path);
            SeznamWriter.removeFirstElement(path);
        }
        catch (IndexOutOfBoundsException ioobe){
            System.out.println("Error: ");
        }
        catch (IllegalStateException | IllegalArgumentException ise){
            System.out.println("Error: " + ise.getMessage());
        }
        catch (NoSuchFileException nsfe) {
            System.out.println(Texts.noSuchFileMessage(String.valueOf(path)));
        }
        catch (IOException ioe) {
            System.out.println(Texts.genericIOExceptionMessageFallback(ioe.getMessage()));
        }
    }

    public static void removeElement(String name, String number){
        Path path = null;
        try {
            path = toSeznamPath(name);
            SeznamReader.checkIfValidFile(path);
            int ordinal = Integer.parseInt(number);
            SeznamWriter.removeElement(path, ordinal);
        }
        catch (NumberFormatException nfe){
            System.out.println("Error: You entered a non-integer (" + number + "), when you should have entered a positive integer.");
        }
        catch (IllegalStateException | IllegalArgumentException ise){
            System.out.println("Error: " + ise.getMessage());
        }
        catch (NoSuchFileException nsfe) {
            System.out.println(Texts.noSuchFileMessage(String.valueOf(path)));
        }
        catch (IOException ioe) {
            System.out.println(Texts.genericIOExceptionMessageFallback(ioe.getMessage()));
        }
    }

    public static void changeFirstElement(String name, String newElement){
        Path path = null;
        try {
            path = toSeznamPath(name);
            SeznamReader.checkIfValidFile(path);
            SeznamWriter.changeFirstElement(path, newElement);
        }
        catch (IndexOutOfBoundsException ioobe){
            System.out.println("Error: ");
        }
        catch (IllegalStateException | IllegalArgumentException ise){
            System.out.println("Error: " + ise.getMessage());
        }
        catch (NoSuchFileException nsfe) {
            System.out.println(Texts.noSuchFileMessage(String.valueOf(path)));
        }
        catch (IOException ioe) {
            System.out.println(Texts.genericIOExceptionMessageFallback(ioe.getMessage()));
        }
    }

    public static void changeLastElement(String name, String newElement){
        Path path = null;
        try {
            path = toSeznamPath(name);
            SeznamReader.checkIfValidFile(path);
            SeznamWriter.changeLastElement(path, newElement);
        }
        catch (IndexOutOfBoundsException ioobe){
            System.out.println("Error: ");
        }
        catch (IllegalStateException | IllegalArgumentException ise){
            System.out.println("Error: " + ise.getMessage());
        }
        catch (NoSuchFileException nsfe) {
            System.out.println(Texts.noSuchFileMessage(String.valueOf(path)));
        }
        catch (IOException ioe) {
            System.out.println(Texts.genericIOExceptionMessageFallback(ioe.getMessage()));
        }
    }

    public static void changeElement(String name, String number, String newElement){
        Path path = null;
        try {
            path = toSeznamPath(name);
            SeznamReader.checkIfValidFile(path);
            int ordinal = Integer.parseInt(number);
            SeznamWriter.changeElement(path, ordinal, newElement);
        }
        catch (IndexOutOfBoundsException ioobe){
            System.out.println("Error: ");
        }
        catch (IllegalStateException | IllegalArgumentException ise){
            System.out.println("Error: " + ise.getMessage());
        }
        catch (NoSuchFileException nsfe) {
            System.out.println(Texts.noSuchFileMessage(String.valueOf(path)));
        }
        catch (IOException ioe) {
            System.out.println(Texts.genericIOExceptionMessageFallback(ioe.getMessage()));
        }
    }
}
