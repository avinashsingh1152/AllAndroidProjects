package com.avinash.firebaseconnection;

public class Elements {
    String id;
    String name;
    String elementslist;

    public Elements(String id, String name, String elementslist) {
        this.id = id;
        this.name = name;
        this.elementslist = elementslist;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getElementslist() {
        return elementslist;
    }
}
