package com.e1ide;

import java.util.ArrayList;
import java.util.HashMap;

public class Result {
    HashMap<String, ArrayList<String>> docs = new HashMap<String, ArrayList<String>>();
    String counteragent = "";
    String status = "";

    public HashMap<String, ArrayList<String>> getDocs() {
        return docs;
    }

    public void setDocs(HashMap<String, ArrayList<String>> docs) {
        this.docs = docs;
    }

    public String getCounteragent() {
        return counteragent;
    }

    public void setCounteragent(String counteragent) {
        this.counteragent = counteragent;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void addDoc(String counteragent, String docID) {
        ArrayList<String> list = docs.get(counteragent);
        if (list != null) {
            list.add(docID);
        } else {
            ArrayList<String> l = new ArrayList<>();
            l.add(docID);
            docs.put(counteragent, l);
        }
    }

}
