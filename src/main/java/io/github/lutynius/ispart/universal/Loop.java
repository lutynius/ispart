package io.github.lutynius.ispart.universal;

import io.github.lutynius.ispart.seznam.SeznamOperations;
import io.github.lutynius.ispart.seznam.SeznamReader;
import io.github.lutynius.ispart.storage.Texts;

import java.io.IOException;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.Scanner;

public class Loop
{
    public static void startSeznam(String fileName){
        try {
            SeznamReader.checkIfValidFile(Path.of(fileName));
            Scanner phoney = new Scanner(System.in);

            while (true){
                System.out.print(fileName + "> ");
                String command = phoney.nextLine();

                switch (command){
                    case "exit" : System.exit(67);
                    case "title" : SeznamOperations.printTitle(fileName); break;
                    case "pars" : SeznamOperations.printFileParameters(fileName); break;
                    case "size" : SeznamOperations.printSize(fileName); break;
                    case "getlist" : SeznamOperations.printArrayList(fileName); break;
                    case "listout" : SeznamOperations.listOut(fileName); break;

                    case String str when str.startsWith("add ") :
                        SeznamOperations.addElement(fileName, str.substring(4)); break;

                    case String str when str.startsWith("contains ") :
                        SeznamOperations.contains(fileName, str.substring(9)); break;

                    case "remove first" : SeznamOperations.removeFirstElement(fileName); break;
                    case "remove last" : SeznamOperations.removeLastElement(fileName); break;
                    case String str when str.startsWith("remove ") :
                        SeznamOperations.removeElement(fileName, str.substring(7)); break;

                    case String str when str.startsWith("change ") :
                    {
                        String[] args = str.substring(7).split(" ");
                        if (args[0].equals("first")){
                            if (args[1].equals("to")){
                                String newElement = args[2];
                                SeznamOperations.changeFirstElement(fileName, newElement);
                            }
                        }
                        else if (args[0].equals("last")){
                            if (args[1].equals("to")){
                                String newElement = args[2];
                                SeznamOperations.changeLastElement(fileName, newElement);
                            }
                        }
                        else {
                            String number = args[0];
                            try {
                                if (args[1].equals("to")){
                                    String newElement = args[2];
                                    SeznamOperations.changeElement(fileName, number, newElement);
                                }
                            } catch (ArrayIndexOutOfBoundsException aioobe) {
                                throw new ArrayIndexOutOfBoundsException("The 'change <ordinal> to <newElement>' command is incomplete.");
                            }
                        }
                    }; break;

                    default :
                        System.out.println("Error: Invalid command.");
                        System.out.println(Texts.FOR_MORE_INFO_MESSAGE);
                }
            }
        }
        catch (ArrayIndexOutOfBoundsException | IllegalStateException | IllegalArgumentException es){
            System.out.println("Error: " + es.getMessage());
            startSeznam(fileName);
        }
        catch (NoSuchFileException nsfe){
            System.out.println("Error: A file named " + fileName + " does not exist.");
        }
        catch (IOException ioe){
            System.out.println("Error: Something unexpected has gone wrong.");
        }
    }
}
