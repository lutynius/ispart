package io.github.lutynius.ispart.seznam;

import io.github.lutynius.ispart.storage.Texts;

import java.io.IOException;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.NoSuchFileException;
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
            System.out.println(Texts.noSuchFileMessage(name));;
        }
        catch (IOException ioe){
            System.out.println(Texts.genericIOExceptionMessageFallback(ioe.getMessage()));
        }
    }

    public static void readFileTitle() throws IOException {
        Scanner phoney = new Scanner(System.in);

        System.out.println("Getting the .seznam file title:");
        System.out.println("Name of the file:");
        String filePath = phoney.nextLine();
        String title = SeznamReader.getTitle(filePath);

        System.out.println(Texts.BUNCH_OF_DASHES);
        System.out.println("Title: " + title);
        System.out.println(Texts.BUNCH_OF_DASHES);
    }

    public static void addElement(String name, String element){
        try {
            SeznamReader.checkIfValidFile(name);
            SeznamWriter.writeElement(name, element);
        }
        catch (NoSuchFileException nsfe){
            System.out.println(Texts.noSuchFileMessage(name));;
        }
        catch (IOException ioe){
            System.out.println(Texts.genericIOExceptionMessageFallback(ioe.getMessage()));
        }
    }

    public static void readElementAmount() throws IOException {
        Scanner phoney = new Scanner(System.in);

        System.out.println("Getting the .seznam file elements amount:");
        System.out.println("Name of the file:");
        String filePath = phoney.nextLine();
        SeznamReader.checkIfValidFile(filePath);

        System.out.println(Texts.BUNCH_OF_DASHES);
        System.out.println("Element amount: " + SeznamReader.getElementAmount(filePath));
        System.out.println(Texts.BUNCH_OF_DASHES);
    }

    public static void readFirstElement() throws IOException {
        Scanner phoney = new Scanner(System.in);

        System.out.println("Getting the first element of a .seznam file:");
        System.out.println("Name of the file:");
        String filePath = phoney.nextLine();
        SeznamReader.checkIfValidFile(filePath);

        System.out.println(Texts.BUNCH_OF_DASHES);
        System.out.println("First element: " + SeznamReader.getFirstElement(filePath));
        System.out.println(Texts.BUNCH_OF_DASHES);
    }

    public static void readLastElement() throws IOException {
        Scanner phoney = new Scanner(System.in);

        System.out.println("Getting the last element of a .seznam file:");
        System.out.println("Name of the file:");
        String filePath = phoney.nextLine();
        SeznamReader.checkIfValidFile(filePath);

        System.out.println(Texts.BUNCH_OF_DASHES);
        System.out.println("Last element: " + SeznamReader.getLastElement(filePath));
        System.out.println(Texts.BUNCH_OF_DASHES);
    }

    public static void printElement(String name, String ordinal){
        try {
            SeznamReader.checkIfValidFile(name);
            SeznamReader.getElement(name, Integer.parseInt(ordinal));
        }
        catch (NumberFormatException nfe){
            System.out.println(Texts.ORDINAL_NOT_AN_INT_ERROR_MESSAGE);
        }
        catch (NoSuchFileException nsfe){
            System.out.println(Texts.noSuchFileMessage(name));;
        }
        catch (IOException ioe){
            System.out.println(Texts.genericIOExceptionMessageFallback(ioe.getMessage()));
        }
    }

    public static void printArrayList(String name){
        System.out.println(SeznamReader.getArrayList(name));
    }
}
