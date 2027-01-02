package io.github.lutynius.ispart.universal;

import io.github.lutynius.ispart.objectory.Args;
import io.github.lutynius.ispart.objectory.Commands;

import java.io.IOException;

public class Main
{
    static void main(String[] args){
        try {
            String command = args[0];
            switch (command){
                case "new" : {
                    if (args[1].equals("seznam")) {Commands.newSeznam(args);}
                    else if (args[1].equals("mnozina")) {Commands.newMnozina(args);}
                }; break;
                case "pars" : Commands.parameters(Args.get(args, 1)); break;
                case "title" : Commands.title(Args.get(args, 1)); break;
                case "size" : Commands.size(Args.get(args, 1)); break;
                case "add" : Commands.add(args); break;
                case "rm" : Commands.remove(Args.get(args, 1), Args.get(args, 2)); break;
                case "ch" : Commands.change(Args.get(args, 1), Args.get(args, 2), Args.get(args, 3)); break;
            }
        }
        catch (IOException ioe){
            System.out.println("oo");
        }
    }
}
