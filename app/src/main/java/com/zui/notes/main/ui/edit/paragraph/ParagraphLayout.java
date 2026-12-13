package com.zui.notes.main.ui.edit.paragraph;

import android.text.Spanned;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public class ParagraphLayout implements Serializable {
    private static final Pattern LINEBREAK_PATTERN = Pattern.compile("\\r\\n|\\r|\\n");
    private int mNrOfLines;
    private final ArrayList<Paragraph> mParagraphs = new ArrayList<>();

    public ParagraphLayout(Spanned spanned) {
        this.mNrOfLines = 0;
        if (spanned != null) {
            String string = spanned.toString();
            this.mNrOfLines = 1;
            Matcher matcher = LINEBREAK_PATTERN.matcher(string);
            int iEnd = 0;
            while (matcher.find()) {
                this.mParagraphs.add(new Paragraph(iEnd, matcher.end(), this.mNrOfLines == 1, false));
                iEnd = matcher.end();
                this.mNrOfLines++;
            }
            if (this.mParagraphs.size() < this.mNrOfLines) {
                this.mParagraphs.add(new Paragraph(iEnd, string.length(), this.mNrOfLines == 1, true));
            }
        }
    }

    public ArrayList<Paragraph> getParagraphs() {
        return this.mParagraphs;
    }

    public Paragraph getParagraph(int i) {
        if (i < this.mParagraphs.size()) {
            return this.mParagraphs.get(i);
        }
        throw new IndexOutOfBoundsException("paragraph index " + i + " is out of bounds. size = " + this.mParagraphs.size());
    }

    public int getLineForOffset(int i) {
        int i2 = 0;
        while (i2 < this.mNrOfLines && i >= this.mParagraphs.get(i2).end()) {
            i2++;
        }
        return Math.min(Math.max(0, i2), this.mParagraphs.size() - 1);
    }

    public Paragraph getParagraphForOffset(int i) {
        return this.mParagraphs.get(getLineForOffset(i));
    }

    public int getLineStart(int i) {
        int i2 = this.mNrOfLines;
        if (i2 == 0 || i < 0) {
            return 0;
        }
        if (i < i2) {
            return this.mParagraphs.get(i).start();
        }
        return this.mParagraphs.get(i2 - 1).end() - 1;
    }

    public int getLineEnd(int i) {
        int i2 = this.mNrOfLines;
        if (i2 == 0 || i < 0) {
            return 0;
        }
        if (i < i2) {
            return this.mParagraphs.get(i).end();
        }
        return this.mParagraphs.get(i2 - 1).end() - 1;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        int i = 1;
        for (Paragraph paragraph : this.mParagraphs) {
            int i2 = i + 1;
            sb.append(i).append(": ").append(paragraph.start()).append("-").append(paragraph.end()).append(paragraph.isLast() ? "" : ", ");
            i = i2;
        }
        return sb.toString();
    }
}
