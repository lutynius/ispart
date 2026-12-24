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

    public static final String CASE_TYPE_BASH_INPUT_IS_INVALID_ERROR_MESSAGE = "Error: You typed an invalid input for the file's case type.\n" + "The valid input options are only 's' for case-sensitive and 'd' for case-indifferent.\n" + "The mandatory format is: ispart new mnozina <case-type> <elements-per-row> <file-name-without-extension>\n" + FOR_MORE_INFO_MESSAGE;

    public static String genericIOExceptionMessageFallback(String message){
        return "Error: An abnormal IOException has happened with the message of: " + message + "\n" + FOR_MORE_INFO_MESSAGE;
    }

    public static String noSuchFileMessage(String name){
        return "Error: No such file named " + name + " exists within this directory.";
    }

    public static String INCOMPLETE_COMMAND_ADD_ELEMENT_MESSAGE = "Error: Incomplete command. The correct sequence is: ispart add <element> to <file-name-with-extension>.\n" + FOR_MORE_INFO_MESSAGE;
    public static String WRONG_FILETYPE_ERROR_MESSAGE = "Error: Ispart program only works with .mnozina and .seznam files.\n" + FOR_MORE_INFO_MESSAGE;
}
