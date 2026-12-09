package org.example.model.device;

import org.example.model.Room;

public class BlindsDevice implements Device {
    private final Room room;

    public BlindsDevice(Room room) {
        this.room = room;
    }

    @Override
    public void on() {
        room.setBlindsClosed(false);
    }

    @Override
    public void off() {
        room.setBlindsClosed(true);
    }

    @Override
    public boolean isOn() {
        return !room.isBlindsClosed();
    }

    @Override
    public String getName() {
        return "ЖАЛЮЗИ";
    }
}
