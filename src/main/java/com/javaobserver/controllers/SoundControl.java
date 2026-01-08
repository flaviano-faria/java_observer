package com.javaobserver.controllers;

import com.javaobserver.interfaces.Observer;

public class SoundControl implements Observer {

    private int voltage;

    @Override
    public void update(int voltage) {
        this.voltage = voltage;
        display();
    }

    public void display() {
        System.out.println("sound control voltage: " + voltage);
    }
}
