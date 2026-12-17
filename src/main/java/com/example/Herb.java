/*
* File: Herb.java
* Author: Csorba Péter
* Copyright: 2026, Csorba Péter
* Group: Szoft II-N
* Date: 2026-12-17
* Github: https://github.com/Gunkhu
* Licenc: MIT
*/
package com.example;

public class Herb {
    int id;
    String name;
    public Herb() {
    }
    public Herb(String name) {
        this.name = name;
    }
    public Herb(int id, String name) {
        this.id = id;
        this.name = name;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    
}
