package io.github.lutynius.ispart.storage;

public class Texts {

    public static final String BUNCH_OF_DASHES = "-------------------------------------------------------";
    public static final String FILE_CANNOT_BE_BLANK = "File name cannot be blank or null.";
    public static final String FOR_MORE_INFO_MESSAGE = "For more info, type '--help', 'help', '-h' or 'h'";
    public static final String ELEMENTS_PER_ROW_NOT_AN_INT_ERROR_MESSAGE = "Error: You typed a non-integer value into the <elements-per-row> spot.\n" + "The mandatory format is: ispart new mnozina <case-type> <elements-per-row> <file-name-without-extension>\n" + FOR_MORE_INFO_MESSAGE;
    public static final String ORDINAL_NOT_AN_INT_ERROR_MESSAGE = "Error: You typed a non-integer value into the <ordinal> spot.\n" + "The mandatory format is: ispart get <ordinal> <file-name-without-extension>\n" + FOR_MORE_INFO_MESSAGE;

    public static String suchFileExists(String name){
        return "Error: Such file of a name '" + name + "' already exists within the directory.";
    }

    public static final String CASE_TYPE_BASH_INPUT_IS_INVALID_ERROR_MESSAGE = "You typed an invalid input for the file's case type.\n" + "The valid input options are only 's' for case-sensitive and 'd' for case-indifferent.\n" + "The mandatory format is: ispart new mnozina <case-type> <elements-per-row> <file-name-without-extension>\n" + FOR_MORE_INFO_MESSAGE;

    public static String genericIOExceptionMessageFallback(String message){
        return "Error: An abnormal IOException has happened with the message of: " + message + "\n" + FOR_MORE_INFO_MESSAGE;
    }

    public static String noSuchFileMessage(String name){
        return "Error: No such file named " + name + " exists within this directory.";
    }

    public static String INCOMPLETE_COMMAND_ADD_ELEMENT_MESSAGE = "Error: Incomplete command. The correct sequence is: ispart add <element> to <file-name-with-extension>.\n" + FOR_MORE_INFO_MESSAGE;
    public static String WRONG_FILETYPE_ERROR_MESSAGE = "Error: Ispart program only works with .mnozina and .seznam files.\n" + FOR_MORE_INFO_MESSAGE;

    public static String HELP = """
            Options:
            
                General Options:
            
                    -h, --help, help, h                                                                 Prints this exact same output.
            
                Creating Options:
            
                    new mnozina <case-type> <elements-per-row> <file-name-without-extension>            Creates a new empty .mnozina file.
                    new seznam <file-name-without-extension>                                            Creates a new empty .seznam file.
            
                Returning Options:
            
                    title <file-name-with-extension>                        Spits out a title of the file. Works identically on .seznam and .mnozina files.
                    size <file-name-with-extension>                         Spits out the size (amount of elements) of the file. Works on .seznam and .mnozina files,
                    pars <file-name-with-extension>                         Spits out the parameters of the file. Works on .seznam and .mnozina files.
            
                    get <ordinal> <seznam-file-without-extension>           Spits out the element of the ordinal you put in. Works only on .seznam files.
                    get first <seznam-file-without-extension>               Spits out the first element. Works only on .seznam files.
                    get last <seznam-file-without-extension>                Spits out the last element. Works only on .seznam files.
            
                    casetype <mnozina-file-without-extension>               Spits out the case-type of the .mnozina file. Works only on .mnozina files.
                    elements-per-row <mnozina-file-without-extension>       Spits out the elements-per-row of the .mnozina file. Works only on .mnozina files.
            
                    getlist <seznam-file-without-extension>                 Creates and spits out a formatted array-like list that consists of all the elements. Works only on .seznam files.
                    getset <mnozina-file-without-extension>                 Creates and spits out a formatted hashset-like list that consists of all the elements. Works only on .mnozina files.
            
                    listout <file-with-extension>                           Spits out the elements and prints each one on each row. Works on both .seznam and .mnozina files
            
                    <file-with-extension> contains <element>                Spits out either 'true' or 'false', based on if the target file contains the target element. Both .seznam and .mnozine files.
            
                Modification Options:
            
                    add <element> to <file-name-with-extension>             Adds an element to the end of the file.
            
                    remove <ordinal> from <seznam-file-without-extension>           Removes the element of the ordinal you put in. Works only on .seznam files.
                    remove first from <seznam-file-without-extension>               Removes the first element. Works only on .seznam files.
                    remove last from <seznam-file-without-extension>                Removes the last element. Works only on .seznam files.
            
                    change <ordinal> to <newElement> in <seznam-file-without-extension>           Changes the element of the ordinal you put in. Works only on .seznam files.
                    change first to <newElement> in <seznam-file-without-extension>               Changes the first element. Works only on .seznam files.
                    change last to <newElement> in <seznam-file-without-extension>                Changes the last element. Works only on .seznam files.
            
            """;
}
