package io.github.lutynius.ispart.universal;

import io.github.lutynius.ispart.mnozina.MnozinaOperations;
import io.github.lutynius.ispart.objectory.SeznamData;
import io.github.lutynius.ispart.seznam.SeznamOperations;
import io.github.lutynius.ispart.seznam.SeznamReader;
import io.github.lutynius.ispart.seznam.SeznamWriter;
import io.github.lutynius.ispart.storage.Texts;

import java.io.IOException;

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

    static void add(String[] args) throws IOException {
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
}
