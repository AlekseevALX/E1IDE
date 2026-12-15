package com.e1ide;

import com.google.gson.annotations.SerializedName;

import java.util.Calendar;
import java.util.List;

public class Event {

    public Calendar date;
    public String author;
    public Document Document;
    public Processes Processes;
    public DocumentLinks DocumentLinks;
    public String docID;
    public int evID;

    public Calendar getDate() {
        return date;
    }

    public void setDate(Calendar date) {
        this.date = date;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getDocID() {
        return docID;
    }

    public void setDocID(String docID) {
        this.docID = docID;
    }

    public int getEvID() {
        return evID;
    }

    public void setEvID(int evID) {
        this.evID = evID;
    }

    class Document {
        public List<RecAddDoc> add;
        public List<RecChangeDoc> change;
        public List<RecDeleteDoc> delete;

        public List<RecAddDoc> getAdd() {
            return add;
        }

        public List<RecChangeDoc> getChangeList() {
            return change;
        }
    }

    class RecAddDoc {
        public String key;
        public String val;
        public String path;
        public String datatype;
        public boolean invisible;
    }

    class RecChangeDoc {
        public String key;
        @SerializedName("new")
        public String New;
        public String old;
        public String path;
        public String datatype;
        public boolean invisible;
    }

    class RecDeleteDoc {
        public String key;
        public String val;
        public String path;
        public String datatype;
        public boolean invisible;
    }

    class Processes{
       public List<RecAddProc> add;
    }

    class RecAddProc{
        public String key;
        public String name;
        public String text;
    }

    class DocumentLinks {
       public List<RecAddLink> add;
       public List<RecDelLink> delete;

    }

    class RecAddLink{
        public String key;
    }

    class RecDelLink{
        public String key;
    }

    public Document getDocument() {
        return Document;
    }
}
