package zeev.fraiman.psalmapp;

// מחלקה המייצגת פרק שלם של תהילים, המכיל רשימה של פסוקים.

import java.util.List;

public class PsalmChapter {
    private int chapterNumber;
    private List<PsalmVerse> verses;

    public PsalmChapter(int chapterNumber, List<PsalmVerse> verses) {
        this.chapterNumber = chapterNumber;
        this.verses = verses;
    }

    public int getChapterNumber() {
        return chapterNumber;
    }

    public List<PsalmVerse> getVerses() {
        return verses;
    }
}