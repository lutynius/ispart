package io.github.lutynius.ispart.objectory;

import io.github.lutynius.ispart.mnozina.MnozinaData;
import io.github.lutynius.ispart.mnozina.MnozinaOperations;
import io.github.lutynius.ispart.mnozina.MnozinaReader;
import io.github.lutynius.ispart.mnozina.MnozinaWriter;
import io.github.lutynius.ispart.seznam.SeznamData;
import io.github.lutynius.ispart.seznam.SeznamOperations;
import io.github.lutynius.ispart.seznam.SeznamReader;
import io.github.lutynius.ispart.seznam.SeznamWriter;
import io.github.lutynius.ispart.storage.CaseType;
import io.github.lutynius.ispart.storage.Texts;

import java.io.IOException;
import java.util.List;

public class Commands
{
    public static void newSeznam(String[] args) throws IOException {
        if (Args.get(args, 2).equals("--title")){
            String title = Args.get(args, 3);
            String name = Args.get(args, 4);
            SeznamWriter.write(SeznamData.constructBrandNew(name, title));
        }
        else {
            String name = Args.get(args, 2);
            if (Args.get(args, 3).equals("--title")){
                String title = Args.get(args, 4);
                SeznamOperations.buildFile(name, title);
            }
            else {
                SeznamOperations.buildFile(name, name);
            }
        }
    }

    public static void newMnozina(String[] args) throws IOException {
        if (Args.get(args, 2).equals("--title")){
            String title = Args.get(args, 3);
            if (Args.get(args, 4).equals("s")){
                String elementsPerRow = Args.get(args, 5);
                String name = Args.get(args, 6);
                MnozinaWriter.write(MnozinaData.constructBrandNew(name, title, CaseType.CASENSITIVE, Integer.parseInt(elementsPerRow)));
            }
            else if (Args.get(args, 4).equals("d")){
                String elementsPerRow = Args.get(args, 5);
                String name = Args.get(args, 6);
                // 5,6, that's how it is!
                // came up with that myself yoooo!
                MnozinaOperations.buildFile(name, title, Args.get(args, 4), elementsPerRow);
            }
            else {
                System.out.println("Error: " + Texts.CASE_TYPE_BASH_INPUT_IS_INVALID_ERROR_MESSAGE);
            }
        }
        else if (Args.get(args, 2).equals("s")){
            if (Args.get(args, 3).equals("--title")){
                String title = Args.get(args, 4);
                String elementsPerRow = Args.get(args, 5);
                String name = Args.get(args, 6);
                MnozinaOperations.buildFile(name, title, Args.get(args, 2), elementsPerRow);
            }
            else {
                String elementsPerRow = Args.get(args, 3);
                if (Args.get(args, 4).equals("--title")){
                    String title = Args.get(args, 5);
                    String name = Args.get(args, 6);
                    MnozinaOperations.buildFile(name, title, Args.get(args, 2), elementsPerRow);
                }
                else {
                    String name = Args.get(args, 4);
                    if (Args.get(args, 5).equals("--title")){
                        String title = Args.get(args, 6);
                        MnozinaOperations.buildFile(name, title, Args.get(args, 2), elementsPerRow);
                    }
                    else {
                        MnozinaOperations.buildFile(name, name, Args.get(args, 2), elementsPerRow);
                    }
                }
            }
        }
        else if (Args.get(args, 2).equals("d")){
            if (Args.get(args, 3).equals("--title")){
                String title = Args.get(args, 4);
                String elementsPerRow = Args.get(args, 5);
                String name = Args.get(args, 6);
                MnozinaOperations.buildFile(name, title, Args.get(args, 2), elementsPerRow);
            }
            else {
                String elementsPerRow = Args.get(args, 3);
                if (Args.get(args, 4).equals("--title")){
                    String title = Args.get(args, 5);
                    String name = Args.get(args, 6);
                    MnozinaOperations.buildFile(name, title, Args.get(args, 2), elementsPerRow);
                }
                else {
                    String name = Args.get(args, 4);
                    if (Args.get(args, 5).equals("--title")){
                        String title = Args.get(args, 6);
                        MnozinaOperations.buildFile(name, title, Args.get(args, 2), elementsPerRow);
                    }
                    else {
                        MnozinaOperations.buildFile(name, name, Args.get(args, 2), elementsPerRow);
                    }
                }
            }
        }
        else {
            System.out.println("Error: " + Texts.CASE_TYPE_BASH_INPUT_IS_INVALID_ERROR_MESSAGE);
        }
    }

    public static void add(String[] args) throws IOException {
        String element = Args.get(args, 1);
        if (Args.get(args, 2).equals("to")){
            String name = Args.get(args, 3);
            if (name.endsWith(".seznam")){
                SeznamData data = SeznamReader.readFile(PathResolver.toSeznamPath(name));
                data.getList().add(element);
                SeznamWriter.write(data);
            }
            else if (name.endsWith(".mnozina")){
                MnozinaData data = MnozinaReader.readFile(PathResolver.toMnozinaPath(name));
                data.getSet().add(element);
                MnozinaWriter.write(data);
            }
            else {
                System.out.println(Texts.WRONG_FILETYPE_ERROR_MESSAGE);
            }
        }
        else {
            System.out.println(Texts.INCOMPLETE_COMMAND_ADD_ELEMENT_MESSAGE);
        }
    }

    public static void parameters(String name) throws IOException {
        if (name.endsWith(".seznam")) {
            SeznamData data = SeznamReader.readFile(PathResolver.toSeznamPath(name));
            System.out.println("File name: " + data.getPath());
            System.out.println("Title: " + data.getTitle());
            System.out.println("Size: " + data.getList().size());
        }
        else if (name.endsWith(".mnozina")){
            MnozinaData data = MnozinaReader.readFile(PathResolver.toMnozinaPath(name));
            System.out.println("File name: " + data.getPath());
            System.out.println("Title: " + data.getTitle());
            System.out.println("Type: " + data.getType());
            System.out.println("Elements-per-row: " + data.getElementsPerRow());
            System.out.println("Size: " + data.getSet().size());
        }
        // TODO: ADD AN ELSE WITH ERROR OF INVALID FILE
    }

    public static void title(String name) throws IOException {
        System.out.println(SeznamReader.readFile(PathResolver.toSeznamPath(name)).getTitle());
    }

    public static void size(String name) throws IOException {
        System.out.println(SeznamReader.readFile(PathResolver.toSeznamPath(name)).getList().size());
    }

    public static void remove(String name, String targetElement) throws IOException {
        SeznamData data = SeznamReader.readFile(PathResolver.toSeznamPath(name));
        try {
            int ordinal = Integer.parseInt(targetElement) - 1;
            data.getList().remove(ordinal);
        }
        catch (NumberFormatException e) {
            data.getList().remove(targetElement);
        }
        SeznamWriter.write(data);
    }

    public static void change(String name, String targetElement, String newElement) throws IOException {
        SeznamData data = SeznamReader.readFile(PathResolver.toSeznamPath(name));
        List<String> list = data.getList();
        try {
            int ordinal = Integer.parseInt(targetElement) - 1;
            list.set(ordinal, newElement);
        }
        catch (NumberFormatException e) {
            for (int i = 0; i < list.size(); i++){
                String candidate = list.get(i);
                if (candidate.equals(targetElement)){
                    list.set(i, newElement);
                    break;
                    // TODO: ADD A FEATURE TO DISPLAY IF THERE ARE MORE OF THE SAME
                    // ELEMENTS AND HOW TO DEAL WITH THEM
                }
            }
        }
        SeznamWriter.write(data);
    }
}
