package com.e1ide;

import java.util.HashMap;

public class Flow {

    private String name;
    private HashMap<String, Button> buttons = new HashMap<>();

    public void addButton (Button b){
        if (!this.buttons.containsKey(b.getName())){
            this.addButton(b);
        }
    }

    public Flow(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
