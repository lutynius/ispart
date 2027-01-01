package io.github.lutynius.ispart.universal;

import java.io.IOException;

public class Main
{
    static void main(String[] args){
        try {
            String command = args[0];
            switch (command){
                case "new" : {
                    if (args[1].equals("seznam")) {Commands.newSeznam(args);}
                }; break;
                case "pars" : Commands.parameters(Args.get(args, 1)); break;
                case "title" : Commands.title(Args.get(args, 1)); break;
                case "size" : Commands.size(Args.get(args, 1)); break;
                case "add" : Commands.add(args); break;
            }
        }
        catch (IOException ioe){
            System.out.println("oo");
        }
    }
}
