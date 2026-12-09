package org.example.model.device;

import org.example.model.Room;

public class LightDevice implements Device {
    private final Room room;

    public LightDevice(Room room) {
        this.room = room;
    }

    @Override
    public void on() {
        room.setLightOn(true);
    }

    @Override
    public void off() {
        room.setLightOn(false);
    }

    @Override
    public boolean isOn() {
        return room.isLightOn();
    }

    @Override
    public String getName() {
        return "СВЕТ";
    }
}
