package io.github.lutynius.ispart.objectory;

import io.github.lutynius.ispart.mnozina.MnozinaOperations;
import io.github.lutynius.ispart.seznam.SeznamData;
import io.github.lutynius.ispart.seznam.SeznamOperations;
import io.github.lutynius.ispart.seznam.SeznamReader;
import io.github.lutynius.ispart.seznam.SeznamWriter;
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

    public static void add(String[] args) throws IOException {
        String element = Args.get(args, 1);
        if (Args.get(args, 2).equals("to")){
            String name = Args.get(args, 3);
            if (name.endsWith(".seznam")){
                SeznamData data = SeznamReader.readFile(PathResolver.toPath(name));
                data.getList().add(element);
                SeznamWriter.write(data);
            }
            else if (name.endsWith(".mnozina")){
                MnozinaOperations.addElement(name, element);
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
        SeznamData data = SeznamReader.readFile(PathResolver.toPath(name));
        System.out.println("File name: " + data.getPath());
        System.out.println("Title: " + data.getTitle());
        System.out.println("Size: " + data.getList().size());
    }

    public static void title(String name) throws IOException {
        System.out.println(SeznamReader.readFile(PathResolver.toPath(name)).getTitle());
    }

    public static void size(String name) throws IOException {
        System.out.println(SeznamReader.readFile(PathResolver.toPath(name)).getList().size());
    }

    public static void remove(String name, String targetElement) throws IOException {
        SeznamData data = SeznamReader.readFile(PathResolver.toPath(name));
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
        SeznamData data = SeznamReader.readFile(PathResolver.toPath(name));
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
