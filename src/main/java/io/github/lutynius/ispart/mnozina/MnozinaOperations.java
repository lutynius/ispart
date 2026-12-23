package io.github.lutynius.ispart.mnozina;

import io.github.lutynius.ispart.seznam.SeznamReader;
import io.github.lutynius.ispart.storage.CaseType;
import io.github.lutynius.ispart.storage.Texts;

import java.io.IOException;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.NoSuchFileException;
import java.util.List;
import java.util.Scanner;

public class MnozinaOperations
{
    public static void buildFile(String name, String title, String caseType, String elementsPerRow) {
        try {
            MnozinaWriter.createFile(name);
            MnozinaWriter.writeHeader(name);
            MnozinaWriter.writeTitle(name, title);
            if (caseType.equals("s")){
                MnozinaWriter.writeCaseType(name, CaseType.CASENSITIVE);
            }
            else if (caseType.equals("d")){
                MnozinaWriter.writeCaseType(name, CaseType.CASEDIFF);
            }
            else {
                throw new IllegalArgumentException();
            }
            MnozinaWriter.writeElementAmountPerRow(name, Integer.parseInt(elementsPerRow));
            MnozinaWriter.writeSeperator(name);
        }
        catch (FileAlreadyExistsException faee){
            System.out.println(Texts.suchFileExists(name + ".mnozina"));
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
        try {
            MnozinaReader.checkIfValidFile(name);
            List<String> parameters = MnozinaReader.getFileParameters(name);
            System.out.println("Title: " + parameters.get(1));
            System.out.println("Case type: " + parameters.get(2));
            System.out.println("Elements per row: " + parameters.get(3));
            System.out.println("Amount of elements: " + parameters.get(4));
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

        System.out.println("Getting the .mnozina file title:");
        System.out.println("Name of the file:");
        String filePath = phoney.nextLine();
        MnozinaReader.checkIfValidFile(filePath);
        String title = MnozinaReader.getTitle(filePath);

        System.out.println(Texts.BUNCH_OF_DASHES);
        System.out.println("Title: " + title);
        System.out.println(Texts.BUNCH_OF_DASHES);
    }

    public static void readFileCaseType() throws IOException {
        Scanner phoney = new Scanner(System.in);

        System.out.println("Getting the .mnozina file case type:");
        System.out.println("Name of the file:");
        String filePath = phoney.nextLine();
        MnozinaReader.checkIfValidFile(filePath);
        String caseType = String.valueOf(MnozinaReader.getCaseType(filePath));

        System.out.println(Texts.BUNCH_OF_DASHES);
        System.out.println("Case type: " + caseType);
        System.out.println(Texts.BUNCH_OF_DASHES);
    }

    public static void readFileElementsPerRow() throws IOException {
        Scanner phoney = new Scanner(System.in);

        System.out.println("Getting the .mnozina file elements-per-row:");
        System.out.println("Name of the file:");
        String filePath = phoney.nextLine();
        MnozinaReader.checkIfValidFile(filePath);
        String elementsPerRow = String.valueOf(MnozinaReader.getElementsPerRow(filePath));

        System.out.println(Texts.BUNCH_OF_DASHES);
        System.out.println("Elements per row: " + elementsPerRow);
        System.out.println(Texts.BUNCH_OF_DASHES);
    }

    public static void addElement(String name, String element){
        try {
            MnozinaReader.checkIfValidFile(name);
            MnozinaWriter.writeElement(name, element);
        }
        catch (NoSuchFileException nsfe){
            System.out.println(Texts.noSuchFileMessage(name));;
        }
        catch (IOException ioe){
            System.out.println(Texts.genericIOExceptionMessageFallback(ioe.getMessage()));
        }
    }

    public static void printHashSet(String name){
        System.out.println(MnozinaReader.getHashSet(name));
    }

    public static void getElementAmount() throws IOException {
        Scanner phoney = new Scanner(System.in);

        System.out.println("Getting the element amount of a .mnozina file:");
        System.out.println("Name of the file:");
        String filePath = phoney.nextLine();
        MnozinaReader.checkIfValidFile(filePath);
        String elementAmount = String.valueOf(MnozinaReader.getElementAmount(filePath));

        System.out.println(Texts.BUNCH_OF_DASHES);
        System.out.println("Element amount: " + elementAmount);
        System.out.println(Texts.BUNCH_OF_DASHES);
    }
}
