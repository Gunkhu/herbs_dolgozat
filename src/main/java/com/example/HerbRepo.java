/*
* File: HerbRepo.java
* Author: Csorba Péter
* Copyright: 2026, Csorba Péter
* Group: Szoft II-N
* Date: 2026-12-17
* Github: https://github.com/Gunkhu
* Licenc: MIT
*/
package com.example;

import java.util.ArrayList;
import java.util.List;

import hu.szit.resclient.ResClient;
import hu.szit.resclient.ResConvert;

public class HerbRepo implements Repository {
    String host = "http://localhost:8000/api/herbs";
    @Override
    public List<Herb> getHerbs() {
        ResClient client = new ResClient();
        String json = client.get(host);
        Response res = ResConvert.toObject(json, Response.class);
        if(res.success){
            return res.data;
        }
        return new ArrayList<>();
    }
    
}
