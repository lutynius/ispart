package io.github.lutynius.ispart.universal;

import java.nio.file.Path;

public class PathResolver
{
    public static Path toPath(String name){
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
}
