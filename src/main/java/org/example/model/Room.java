package org.example.model;

import org.example.model.device.Device;

import java.util.Observable;

/**
 * Модель: состояние комнаты (свет, жалюзи) и выбранное устройство пульта.
 * Ничего не знает про Swing — только данные. При любом изменении оповещает
 * наблюдателей (виды), которые перерисовываются.
 */
public class Room extends Observable {
    private boolean lightOn;
    private boolean blindsClosed = true;

    private Device current;

    public void setCurrent(Device device) {
        current = device;
        update();
    }

    public Device getCurrent() {
        return current;
    }

    public boolean isLightOn() {
        return lightOn;
    }

    public boolean isBlindsClosed() {
        return blindsClosed;
    }

    public void setLightOn(boolean lightOn) {
        if (this.lightOn == lightOn) {
            return;
        }
        this.lightOn = lightOn;
        update();
    }

    public void setBlindsClosed(boolean blindsClosed) {
        if (this.blindsClosed == blindsClosed) {
            return;
        }
        this.blindsClosed = blindsClosed;
        update();
    }

    // Без setChanged() notifyObservers() ничего не сделает.
    public void update() {
        setChanged();
        notifyObservers();
    }
}
