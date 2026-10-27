package com.e1ide;

import java.util.ArrayList;

public class QlikRow {
    String docID;
    String counteragent;
    ArrayList<Event> events = new ArrayList<>();

    public void addEvent(Event event){
        this.events.add(event);
    }

    public void setDocID(String id){
        this.docID = id;
    }

    public String getDocID(){
        return docID;
    }

    public String getCounteragent() {
        return counteragent;
    }

    public ArrayList<Event> getEvents() {
        return events;
    }

    public void setCounteragent(String counteragent) {
        this.counteragent = counteragent;
    }
}
