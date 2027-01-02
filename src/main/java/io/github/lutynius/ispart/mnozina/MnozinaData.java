package io.github.lutynius.ispart.mnozina;

import io.github.lutynius.ispart.objectory.PathResolver;
import io.github.lutynius.ispart.storage.CaseType;

import java.nio.file.Path;
import java.util.HashSet;

public class MnozinaData
{
    private final Path path;
    private final String title;
    private final CaseType type;
    private final int elementsPerRow;
    private final HashSet<String> set;

    public static MnozinaData constructBrandNew(String name, String title, CaseType type, int elementsPerRow){
        return new MnozinaData(PathResolver.toMnozinaPath(name), title, type, elementsPerRow, new HashSet<>());
    }

    public MnozinaData(Path path, String title, CaseType type, int elementsPerRow, HashSet<String> set){
        this.path = path;
        this.title = title;
        this.type = type;
        this.elementsPerRow = elementsPerRow;
        this.set = set;
    }

    public Path getPath() {return this.path;}
    public String getTitle() {return this.title;}
    public CaseType getType() {return this.type;}
    public int getElementsPerRow() {return this.elementsPerRow;}
    public HashSet<String> getSet() {return this.set;}
}