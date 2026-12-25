package io.github.lutynius.ispart.seznam;

import io.github.lutynius.ispart.storage.Texts;

import java.io.IOException;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.List;
import java.util.Scanner;

public class SeznamOperations
{
    public static void buildFile(String name, String title){
        try {
            SeznamWriter.createFile(name);
            SeznamWriter.writeHeader(name);
            SeznamWriter.writeTitle(name, title);
            SeznamWriter.writeSeperator(name);
        }
        catch (FileAlreadyExistsException faee){
            System.out.println(Texts.suchFileExists(name + ".seznam"));
        }
        catch (IOException ioe){
            System.out.println(Texts.genericIOExceptionMessageFallback(ioe.getMessage()));
        }
    }

    public static void printFileParameters(String name){
        try {
            SeznamReader.checkIfValidFile(name);
            List<String> parameters = SeznamReader.getFileParameters(name);
            System.out.println("Title: " + parameters.get(1));
            System.out.println("Amount of elements: " + parameters.get(2));
        }
        catch (NoSuchFileException nsfe){
            System.out.println(Texts.noSuchFileMessage(name + ".seznam"));
        }
        catch (IOException ioe){
            System.out.println(Texts.genericIOExceptionMessageFallback(ioe.getMessage()));
        }
    }

    public static void printTitle(String name){
        String path = name.substring(0, name.length() - 7);
        try {
            SeznamReader.checkIfValidFile(path);
            System.out.println(SeznamReader.getTitle(path));
        }
        catch (NoSuchFileException nsfe){
            System.out.println(Texts.noSuchFileMessage(name));
        }
        catch (IOException ioe){
            System.out.println(Texts.genericIOExceptionMessageFallback(ioe.getMessage()));
        }
    }

    public static void addElement(String name, String element){
        name = name.substring(0, name.length() - 7);
        try {
            SeznamReader.checkIfValidFile(name);
            SeznamWriter.writeElement(name, element);
        }
        catch (NoSuchFileException nsfe){
            System.out.println(Texts.noSuchFileMessage(name + ".seznam"));
        }
        catch (IOException ioe){
            System.out.println(Texts.genericIOExceptionMessageFallback(ioe.getMessage()));
        }
    }

    public static void printSize(String name){
        String path = name.substring(0, name.length() - 7);
        try {
            SeznamReader.checkIfValidFile(path);
            System.out.println(SeznamReader.getSize(path));
        }
        catch (IllegalArgumentException iae){
            System.out.println("Error: " + iae.getMessage());
        }
        catch (NoSuchFileException nsfe){
            System.out.println(Texts.noSuchFileMessage(name));
        }
        catch (IOException ioe){
            System.out.println(Texts.genericIOExceptionMessageFallback(ioe.getMessage()));
        }
    }

    public static void printFirstElement(String name){
        try {
            SeznamReader.checkIfValidFile(name);
            System.out.println(SeznamReader.getFirstElement(name));
        }
        catch (IllegalArgumentException iae){
            System.out.println("Error: " + iae.getMessage());
        }
        catch (NoSuchFileException nsfe){
            System.out.println(Texts.noSuchFileMessage(name + ".seznam"));
        }
        catch (IOException ioe){
            System.out.println(Texts.genericIOExceptionMessageFallback(ioe.getMessage()));
        }
    }

    public static void printLastElement(String name){
        try {
            SeznamReader.checkIfValidFile(name);
            System.out.println(SeznamReader.getLastElement(name));
        }
        catch (IllegalArgumentException iae){
            System.out.println("Error: " + iae.getMessage());
        }
        catch (NoSuchFileException nsfe){
            System.out.println(Texts.noSuchFileMessage(name + ".seznam"));
        }
        catch (IOException ioe){
            System.out.println(Texts.genericIOExceptionMessageFallback(ioe.getMessage()));
        }
    }

    public static void printElement(String name, String ordinal){
        try {
            SeznamReader.checkIfValidFile(name);
            System.out.println(SeznamReader.getElement(name, Integer.parseInt(ordinal)));
        }
        catch (NumberFormatException nfe){
            System.out.println("Error: Ordinal must be an integer above 0.");
        }
        catch (IllegalArgumentException iae){
            System.out.println("Error: " + iae.getMessage());
        }
        catch (NoSuchFileException nsfe){
            System.out.println(Texts.noSuchFileMessage(name));
        }
        catch (IOException ioe){
            System.out.println(Texts.genericIOExceptionMessageFallback(ioe.getMessage()));
        }
    }

    public static void printArrayList(String name){
        System.out.println(SeznamReader.getArrayList(name));
    }

    public static void contains(String name, String element){
        try {
            SeznamReader.checkIfValidFile(name);
            System.out.println(SeznamReader.contains(name, element));
        }
        catch (NoSuchFileException nsfe){
            System.out.println(Texts.noSuchFileMessage(name));
        }
        catch (IOException ioe){
            System.out.println(Texts.genericIOExceptionMessageFallback(ioe.getMessage()));
        }
    }
}
