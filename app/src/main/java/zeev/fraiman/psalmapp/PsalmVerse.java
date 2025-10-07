package zeev.fraiman.psalmapp;

// מחלקה המייצגת פסוק בודד של תהילים.

public class PsalmVerse {
    private int chapter;
    private int verse;
    private String text;

    public PsalmVerse(int chapter, int verse, String text) {
        this.chapter = chapter;
        this.verse = verse;
        this.text = text;
    }

    public int getChapter() {
        return chapter;
    }

    public int getVerse() {
        return verse;
    }

    public String getText() {
        return text;
    }
}