package com.spring_assignmnets.Spring_Programs;

import org.springframework.beans.factory.annotation.Autowired;

public class Freshman {
    private String name;
    private DormRoom room;

    public Freshman(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public DormRoom getRoom() {
        return room;
    }

    @Autowired
    public void setRoom(DormRoom room) {
        this.room = room;
    }
}
