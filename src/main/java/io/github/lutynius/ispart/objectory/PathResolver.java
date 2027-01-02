package io.github.lutynius.ispart.objectory;

import java.nio.file.Path;

public class PathResolver
{
    public static Path toSeznamPath(String name){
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

    public static Path toMnozinaPath(String name){
        if (name == null || name.isBlank()){
            throw new IllegalArgumentException("File name cannot be null or blank.");
        }
        else if (name.endsWith(".mnozina")){
            return Path.of(name);
        }
        else if (name.endsWith(".seznam")){
            throw new IllegalArgumentException("You are trying to use .mnozina command on a .seznam file.");
        }
        else {
            return Path.of(name + ".mnozina");
        }
    }

    public static Path toAnyPath(String name){
        if (name == null || name.isBlank()){
            throw new IllegalArgumentException("File name cannot be null or blank.");
        }
        else if (name.endsWith(".seznam")){
            return Path.of(name);
        }
        else if (name.endsWith(".mnozina")){
            return Path.of(name);
        }
        else {
            throw new IllegalArgumentException("You are trying to use Ispart command on a file type that isn't supported.");
        }
    }
}
