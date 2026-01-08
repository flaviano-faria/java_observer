package com.javaobserver;

import com.javaobserver.controllers.BrakeControl;
import com.javaobserver.controllers.ObserverManager;
import com.javaobserver.controllers.SoundControl;
import com.javaobserver.interfaces.Observer;

public class Main {
    public static void main(String[] args) {

        Observer soundControl = new SoundControl();
        Observer brakeControl = new BrakeControl();

        ObserverManager observerManager = new ObserverManager();
        observerManager.addObserver(soundControl);
        observerManager.addObserver(brakeControl);
        observerManager.setVoltage(12);

        observerManager.setVoltage(5);


    }
}