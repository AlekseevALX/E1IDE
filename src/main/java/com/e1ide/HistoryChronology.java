package com.e1ide;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.HashMap;

public class HistoryChronology {
    HashMap<String, String> currentState = new HashMap<>();
    ArrayList<State> states = new ArrayList<>();
    ArrayList<String> fields;

    public HistoryChronology(ArrayList<String> fields) {
        this.fields = fields;
        for (String s:fields){
            currentState.put(s,"");
        }
    }

    public void correctCurrentStateField(String field, String value){
        currentState.put(field, value);
    }

    public void fixTheCurrentState(int id){
        HashMap<String, String> stMap = new HashMap<>();
        stMap = new HashMap<>(currentState);
        State st = new State(id, stMap);
        states.add(st);
    }

    public State findStateForId(int id){
        for (State s:states){
            if (s.id == id){
                return s;
            }
        }
        return null;
    }





}
