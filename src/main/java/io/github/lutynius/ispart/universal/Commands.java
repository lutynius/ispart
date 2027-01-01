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

    static void add(String[] args) throws IOException {
        String element = getArg(args, 1);
        if (getArg(args, 2).equals("to")){
            String nameWithSuffix = getArg(args, 3);
            if (nameWithSuffix.endsWith(".seznam")){
                SeznamData data = SeznamReader.readFile(PathResolver.toPath(nameWithSuffix));
                System.out.println("Eles pre: " + data.getList() + " | " + data.getList().size());
                data.getList().add(element);
                System.out.println("Eles post: " + data.getList() + " | " + data.getList().size());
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
