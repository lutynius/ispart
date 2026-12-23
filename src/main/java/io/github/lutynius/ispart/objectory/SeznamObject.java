package io.github.lutynius.ispart.objectory;

public class SeznamObject
{
    private String fileName;
    private String title;
    private int elementAmount;

    public SeznamObject(String fileName, String title, int elementAmount){
        this.fileName = fileName;
        this.title = title;
        this.elementAmount = elementAmount;
    }

    public String getFileName() {return this.fileName;}
    public String getTitle() {return this.title;}
    public int getElementAmount() {return this.elementAmount;}
}
