# v1.0.0 "Release"

### December 26 2026

## What's new

### Added functional commands

- ```size <file-with-extension>``` prints the amount of elements in the file
- ```pars <file-with-extension>``` prints the parameters of the file
- ```add <element> to <file-with-extension>``` adds an element to the file
- ```casetype <mnozina-file-without-extension>``` prints out the case-type of the .mnozina file
- ```get <ordinal> <seznam-file-without-extension>``` prints out the element at the ordinal (.seznam files only)
- ```get first <seznam-file-without-extension>``` prints out the first element in .seznam file
- ```get last <seznam-file-without-extension>``` prints the last element in the .seznam file
- ```elements-in-row <mnozina-file-without-extension>``` prints the elements-in-row parameter of the .mnozina file
- ```help```, ```--help```, ```-h```, ```h``` print out the classic help menu
- ```<file-with-extension> contains <element>``` print either 'true' or 'false', based if the target file contains the target element
- ```listout <file-with-extension>``` prints out each element on each row (works for both .mnozina and .seznam files)

### Added an invalid command message

```
Error: Invalid command.
For more info, type '--help', 'help', '-h' or 'h'
```

### Added a help message

- prints out when u type ```help```,```--help```,```h```,```-h```
- here is the, well,  essentially a tutorial, help message:

```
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

```

## What's changed

### Cleaner code

- Cleaned the code a lot for readability and usability

### More secured code

- Cleaning the code also made it safer and guarded

### Setting up clean seperate roles

- Readers/Writers handle dumb IO writing/reading, while Operations handle individual operations
- Readers/Writers throw exceptions, Operations catch them
- Terminal commands result in running Operations methods
- Operations methods consist of many Readers/Writers methods
- Operations now have a helper method that builds the path variable accordingly to the user's input and Operations' purpose

&emsp;
---
&emsp;

# v0.1.0 "Prototype"

## What is Ispart about?
### It is a terminal app used to create, manage and manipulate math set and array-like files.
## Is it any useful?
### I do not know. I made it for myself, cuz i need it.
## Why did you publish this quarter-baked prototype?
### Because I couldn't sit around waiting and polishing and debugging.
## Where to download?
### Under this release, u can download a .deb file.
## Is there gonna be a Windows compatibility?
### For sure, in the future, yes!
## Is there gonna be other Linux compatibility?
### I hope so, in the future.
## Any guide's on how to work with it?
### Nope, the prototype does not even have a help menu.
