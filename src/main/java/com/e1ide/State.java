package com.e1ide;

import java.util.HashMap;

public class State{
    int id;
    HashMap<String, String> fieldsValues = new HashMap<>();

    public State(int id, HashMap<String, String> fieldsValues) {
        this.id = id;
        this.fieldsValues = fieldsValues;
    }

    public HashMap<String, String> getFieldsValues() {
        return fieldsValues;
    }
}
