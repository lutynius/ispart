package io.github.lutynius.ispart.universal;

import io.github.lutynius.ispart.mnozina.MnozinaOperations;
import io.github.lutynius.ispart.objectory.SeznamData;
import io.github.lutynius.ispart.seznam.SeznamOperations;
import io.github.lutynius.ispart.seznam.SeznamReader;
import io.github.lutynius.ispart.seznam.SeznamWriter;
import io.github.lutynius.ispart.storage.Texts;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;

public class Main
{
    static void main(String[] args) throws IOException {

        if (getArg(args, 0).equals("--help") || getArg(args, 0).equals("-h") || getArg(args, 0).equals("help") || getArg(args, 0).equals("h")){
            System.out.println(Texts.HELP);
        }
        else if (getArg(args, 0).equals("new")){
            if (getArg(args, 1).equals("seznam")){
                newSeznam(args);
            }
            else if (getArg(args, 1).equals("mnozina")){
                newMnozina(args);
            }
            else {
                System.out.println(Texts.WRONG_FILETYPE_ERROR_MESSAGE);
            }
        }
        else if (getArg(args, 0).equals("getlist")){
            String name = getArg(args, 1);
            SeznamOperations.printArrayList(name);
        }
        else if (getArg(args, 0).equals("getset")){
            String name = getArg(args, 1);
            MnozinaOperations.printHashSet(name);
        }
        else if (getArg(args, 0).equals("add")){
            add(args);
        }
        else if (getArg(args, 0).equals("get")){
            if (getArg(args, 1).equals("first")){
                String name = getArg(args, 2);
                SeznamOperations.printFirstElement(name);
            }
            else if (getArg(args, 1).equals("last")){
                String name = getArg(args, 2);
                SeznamOperations.printLastElement(name);
            }
            else {
                String ordinal = getArg(args, 1);
                String name = getArg(args, 2);
                SeznamOperations.printElement(name, ordinal);
            }
        }
        else if (getArg(args, 0).equals("pars")){
            String name = getArg(args, 1);
            if (name.endsWith(".seznam")){
                SeznamOperations.printFileParameters(name);
            }
            else if (name.endsWith(".mnozina")){
                MnozinaOperations.printFileParameters(name);
            }
            else {
                System.out.println(Texts.WRONG_FILETYPE_ERROR_MESSAGE);
            }
        }
        else if (getArg(args, 0).equals("size")){
            String name = getArg(args, 1);
            if (name.endsWith(".seznam")){
                Path path = PathResolver.toPath(name);
                System.out.println(SeznamReader.readFile(path).getList().size());
            }
            else if (name.endsWith(".mnozina")){
                MnozinaOperations.printSize(name);
            }
            else {
                System.out.println(Texts.WRONG_FILETYPE_ERROR_MESSAGE);
            }
        }
        else if (getArg(args, 0).equals("title")){
            String name = getArg(args, 1);
            if (name.endsWith(".seznam")){
                SeznamOperations.printTitle(name);
            }
            else if (name.endsWith(".mnozina")){
                MnozinaOperations.printTitle(name);
            }
            else {
                System.out.println(Texts.WRONG_FILETYPE_ERROR_MESSAGE);
            }
        }
        else if (getArg(args, 0).equals("casetype")){
            String name = getArg(args, 1);
            MnozinaOperations.printCaseType(name);
        }
        else if (getArg(args, 0).equals("elements-per-row")){
            String name = getArg(args, 1);
            MnozinaOperations.printElementsPerRow(name);
        }
        else if (getArg(args, 0).equals("listout")){
            String name = getArg(args, 1);
            if (name.endsWith(".seznam")){
                SeznamOperations.listOut(name);
            }
            else if (name.endsWith(".mnozina")){
                MnozinaOperations.listOut(name);
            }
            else {
                System.out.println(Texts.WRONG_FILETYPE_ERROR_MESSAGE);
            }
        }
        else if (getArg(args, 0).equals("remove")){
            if (getArg(args, 1).equals("last")){
                if (getArg(args, 2).equals("from")){
                    String file = getArg(args, 3);
                    SeznamOperations.removeLastElement(file);
                }
            }
            else if (getArg(args, 1).equals("first")){
                if (getArg(args, 2).equals("from")){
                    String file = getArg(args, 3);
                    SeznamOperations.removeFirstElement(file);
                }
            }
            else {
                if (getArg(args, 2).equals("from")){
                    SeznamOperations.removeElement(getArg(args, 3), getArg(args, 1));
                }
            }
        }
        else if (getArg(args, 0).equals("change")){
            if (getArg(args, 1).equals("first")){
                if (getArg(args, 2).equals("to")){
                    String newElement = getArg(args, 3);
                    if (getArg(args, 4).equals("in")){
                        String file = getArg(args, 5);
                        SeznamOperations.changeFirstElement(file, newElement);
                    }
                }
            }
            else if (getArg(args, 1).equals("last")){
                if (getArg(args, 2).equals("to")){
                    String newElement = getArg(args, 3);
                    if (getArg(args, 4).equals("in")){
                        String file = getArg(args, 5);
                        SeznamOperations.changeLastElement(file, newElement);
                    }
                }
            }
            else {
                String number = getArg(args, 1);
                if (getArg(args, 2).equals("to")){
                    String newElement = getArg(args, 3);
                    if (getArg(args, 4).equals("in")){
                        String file = getArg(args, 5);
                        SeznamOperations.changeElement(file, number, newElement);
                    }
                }
            }
        }
        else if (getArg(args, 0).equals("loop")){
            String fileName = getArg(args, 1);
            if (fileName.endsWith(".seznam")){
                Loop.startSeznam(fileName);
            }
        }
        else {
            String name = getArg(args, 0);
            if (getArg(args, 1).equals("contains")){
                String element = getArg(args, 2);
                if (name.endsWith(".seznam")){
                    SeznamOperations.contains(name, element);
                }
                else if (name.endsWith(".mnozina")){
                    MnozinaOperations.contains(name, element);
                }
                else {
                    System.out.println(Texts.WRONG_FILETYPE_ERROR_MESSAGE);
                }
            }
            else {
                System.out.println("Error: Invalid command.");
                System.out.println(Texts.FOR_MORE_INFO_MESSAGE);
            }
        }
    }

    static void newSeznam(String[] args) throws IOException {
        if (getArg(args, 2).equals("--title")){
            String title = getArg(args, 3);
            String name = getArg(args, 4);
            SeznamWriter.write(SeznamData.constructBrandNew(name, title));
        }
        else {
            String name = getArg(args, 2);
            if (getArg(args, 3).equals("--title")){
                String title = getArg(args, 4);
                SeznamOperations.buildFile(name, title);
            }
            else {
                SeznamOperations.buildFile(name, name);
            }
        }
    }

    static void newMnozina(String[] args){
        if (getArg(args, 2).equals("--title")){
            String title = getArg(args, 3);
            if (getArg(args, 4).equals("s")){
                String elementsPerRow = getArg(args, 5);
                String name = getArg(args, 6);
                MnozinaOperations.buildFile(name, title, getArg(args, 4), elementsPerRow);
            }
            else if (getArg(args, 4).equals("d")){
                String elementsPerRow = getArg(args, 5);
                String name = getArg(args, 6);
                // 5,6, that's how it is!
                // came up with that myself yoooo!
                MnozinaOperations.buildFile(name, title, getArg(args, 4), elementsPerRow);
            }
            else {
                System.out.println("Error: " + Texts.CASE_TYPE_BASH_INPUT_IS_INVALID_ERROR_MESSAGE);
            }
        }
        else if (getArg(args, 2).equals("s")){
            if (getArg(args, 3).equals("--title")){
                String title = getArg(args, 4);
                String elementsPerRow = getArg(args, 5);
                String name = getArg(args, 6);
                MnozinaOperations.buildFile(name, title, getArg(args, 2), elementsPerRow);
            }
            else {
                String elementsPerRow = getArg(args, 3);
                if (getArg(args, 4).equals("--title")){
                    String title = getArg(args, 5);
                    String name = getArg(args, 6);
                    MnozinaOperations.buildFile(name, title, getArg(args, 2), elementsPerRow);
                }
                else {
                    String name = getArg(args, 4);
                    if (getArg(args, 5).equals("--title")){
                        String title = getArg(args, 6);
                        MnozinaOperations.buildFile(name, title, getArg(args, 2), elementsPerRow);
                    }
                    else {
                        MnozinaOperations.buildFile(name, name, getArg(args, 2), elementsPerRow);
                    }
                }
            }
        }
        else if (getArg(args, 2).equals("d")){
            if (getArg(args, 3).equals("--title")){
                String title = getArg(args, 4);
                String elementsPerRow = getArg(args, 5);
                String name = getArg(args, 6);
                MnozinaOperations.buildFile(name, title, getArg(args, 2), elementsPerRow);
            }
            else {
                String elementsPerRow = getArg(args, 3);
                if (getArg(args, 4).equals("--title")){
                    String title = getArg(args, 5);
                    String name = getArg(args, 6);
                    MnozinaOperations.buildFile(name, title, getArg(args, 2), elementsPerRow);
                }
                else {
                    String name = getArg(args, 4);
                    if (getArg(args, 5).equals("--title")){
                        String title = getArg(args, 6);
                        MnozinaOperations.buildFile(name, title, getArg(args, 2), elementsPerRow);
                    }
                    else {
                        MnozinaOperations.buildFile(name, name, getArg(args, 2), elementsPerRow);
                    }
                }
            }
        }
        else {
            System.out.println("Error: " + Texts.CASE_TYPE_BASH_INPUT_IS_INVALID_ERROR_MESSAGE);
        }
    }

    static void add(String[] args) throws IOException {
        String element = getArg(args, 1);
        if (getArg(args, 2).equals("to")){
            String nameWithSuffix = getArg(args, 3);
            if (nameWithSuffix.endsWith(".seznam")){
                SeznamData data = SeznamReader.readFile(PathResolver.toPath(nameWithSuffix));
                data.getList().add(element);
                SeznamWriter.write(data);
            }
            else if (nameWithSuffix.endsWith(".mnozina")){
                MnozinaOperations.addElement(nameWithSuffix, element);
            }
            else {
                System.out.println(Texts.WRONG_FILETYPE_ERROR_MESSAGE);
            }
        }
        else {
            System.out.println(Texts.INCOMPLETE_COMMAND_ADD_ELEMENT_MESSAGE);
        }
    }

    private static String getArg(String[] args, int index) {
        if (args == null || index < 0 || index >= args.length) {
            return "";
        }
        return args[index];
    }
}
