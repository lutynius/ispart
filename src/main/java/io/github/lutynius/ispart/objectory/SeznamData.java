package io.github.lutynius.ispart.objectory;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class SeznamData
{
    private final Path path;
    private final String title;
    private final ArrayList<String> list;

    public static SeznamData constructBrandNew(String name, String title){
        return new SeznamData(toPath(name), title, new ArrayList<>());
    }

    public SeznamData(Path path, String title, ArrayList<String> list){
        System.out.println("path at constr: " + path);
        this.path = path;
        this.title = title;
        this.list = list;
    }

    private static Path toPath(String name){
        if (name == null || name.isBlank()){
            throw new IllegalArgumentException("File name cannot be null or blank.");
        }
        else if (name.endsWith(".seznam")){
            return Path.of(name);
        }
        else if (name.endsWith(".mnozina")){
            throw new IllegalArgumentException("You are trying to use .seznam command on a .mnozina file.");
        }
        else {
            return Path.of(name + ".seznam");
        }
    }

    public Path getPath() {return path;}
    public String getTitle() {return title;}
    public ArrayList<String> getList() {return list;}
}
