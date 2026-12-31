package io.github.lutynius.ispart.objectory;

import io.github.lutynius.ispart.universal.PathResolver;

import java.nio.file.Path;
import java.util.ArrayList;

public class SeznamData
{
    private final Path path;
    private final String title;
    private final ArrayList<String> list;

    public static SeznamData constructBrandNew(String name, String title){
        return new SeznamData(PathResolver.toPath(name), title, new ArrayList<>());
    }

    public SeznamData(Path path, String title, ArrayList<String> list){
        System.out.println("path at constr: " + path);
        this.path = path;
        this.title = title;
        this.list = list;
    }

    public Path getPath() {return path;}
    public String getTitle() {return title;}
    public ArrayList<String> getList() {return list;}
}
