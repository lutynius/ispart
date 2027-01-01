package io.github.lutynius.ispart.universal;

public class Args
{
    public static String get(String[] args, int index) {
        if (args == null || index < 0 || index >= args.length) {
            return "";
        }
        return args[index];
    }
}
