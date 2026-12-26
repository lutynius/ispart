package io.github.lutynius.ispart.mnozina;

import io.github.lutynius.ispart.storage.CaseType;
import io.github.lutynius.ispart.storage.Texts;

import java.io.IOException;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.List;

public class MnozinaOperations
{
    public static void buildFile(String name, String title, String caseType, String elementsPerRow) {
        Path path = Path.of(name + ".mnozina");

        try {
            MnozinaWriter.createFile(path);
            MnozinaWriter.writeHeader(path);
            MnozinaWriter.writeTitle(path, title);
            if (caseType.equals("s")){
                MnozinaWriter.writeCaseType(path, CaseType.CASENSITIVE);
            }
            else if (caseType.equals("d")){
                MnozinaWriter.writeCaseType(path, CaseType.CASEDIFF);
            }
            else {
                throw new IllegalArgumentException();
            }
            MnozinaWriter.writeElementAmountPerRow(path, Integer.parseInt(elementsPerRow));
            MnozinaWriter.writeSeperator(path);
        }
        catch (FileAlreadyExistsException faee){
            System.out.println(Texts.suchFileExists(String.valueOf(path)));
        }
        catch (NumberFormatException nfe){
            System.out.println(Texts.ELEMENTS_PER_ROW_NOT_AN_INT_ERROR_MESSAGE);
        }
        catch (IllegalArgumentException iae){
            System.out.println(Texts.CASE_TYPE_BASH_INPUT_IS_INVALID_ERROR_MESSAGE);
        }
        catch (IOException ioe){
            System.out.println(Texts.genericIOExceptionMessageFallback(ioe.getMessage()));
        }
    }

    public static void printFileParameters(String name){
        Path path = Path.of(name);

        try {
            MnozinaReader.checkIfValidFile(path);
            List<String> parameters = MnozinaReader.getFileParameters(path);
            System.out.println("Title: " + parameters.get(1));
            System.out.println("Case type: " + parameters.get(2));
            System.out.println("Elements per row: " + parameters.get(3));
            System.out.println("Amount of elements: " + parameters.get(4));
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
            MnozinaReader.checkIfValidFile(path);
            System.out.println(MnozinaReader.getTitle(path));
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

    public static void printCaseType(String name){
        Path path = Path.of(name + ".mnozina");

        try {
            MnozinaReader.checkIfValidFile(path);
            System.out.println(MnozinaReader.getCaseType(path));
        }
        catch (IllegalStateException ise){
            System.out.println("Error: " + ise.getMessage());
        }
        catch (NoSuchFileException nsfe){
            System.out.println(Texts.noSuchFileMessage(String.valueOf(path)));
        }
        catch (IOException ioe){
            System.out.println(Texts.genericIOExceptionMessageFallback(ioe.getMessage()));
        }
    }

    public static void printElementsPerRow(String name){
        Path path = Path.of(name + "mnozina");

        try {
            MnozinaReader.checkIfValidFile(path);
            System.out.println(MnozinaReader.getElementsPerRow(path));
        }
        catch (IllegalStateException ise){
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
        Path path = Path.of(name);

        try {
            MnozinaReader.checkIfValidFile(path);
            System.out.println(MnozinaReader.getSize(path));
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

    public static void addElement(String name, String element){
        Path path = Path.of(name);

        try {
            MnozinaReader.checkIfValidFile(path);
            MnozinaWriter.writeElement(path, element);
        }
        catch (IllegalArgumentException | IllegalStateException nfe){
            System.out.println("Error: " + nfe.getMessage());
        }
        catch (NoSuchFileException nsfe){
            System.out.println(Texts.noSuchFileMessage(name));
        }
        catch (IOException ioe){
            System.out.println(Texts.genericIOExceptionMessageFallback(ioe.getMessage()));
        }
    }

    public static void printHashSet(String name){
        Path path = Path.of(name + ".mnozina");

        try {
            MnozinaReader.checkIfValidFile(path);
            System.out.println(MnozinaReader.getHashSet(path));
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

    public static void contains(String name, String target){
        Path path = Path.of(name);

        try {
            MnozinaReader.checkIfValidFile(path);
            System.out.println(MnozinaReader.contains(path, target));
        }
        catch (IllegalArgumentException | IllegalStateException nfe){
            System.out.println("Error: " + nfe.getMessage());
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
            MnozinaReader.checkIfValidFile(path);
            MnozinaReader.listOut(path);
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
