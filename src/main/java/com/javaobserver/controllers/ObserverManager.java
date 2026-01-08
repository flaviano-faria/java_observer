package com.javaobserver.controllers;

import com.javaobserver.interfaces.Observer;
import com.javaobserver.interfaces.Subject;

import java.util.ArrayList;

public class ObserverManager implements Subject {

    private ArrayList<Observer> observers = new ArrayList<Observer>();
    private int voltage;

    @Override
    public void addObserver(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        for (Observer observer : observers) {
            observer.update(voltage);
        }
    }

    public void setVoltage(int voltage) {
        this.voltage = voltage;
        notifyObservers();
    }
}
