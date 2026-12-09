package org.example.view.menu;

import org.example.controller.Controller;
import org.example.model.device.Device;

/** Кнопки «СВЕТ» и «ЖАЛЮЗИ»: переключают управление пульта на другое устройство. */
public class SwitchDevice implements AppCommand {
    private final Controller controller;
    private final Device device;

    public SwitchDevice(Controller controller, Device device) {
        this.controller = controller;
        this.device = device;
    }

    @Override
    public void execute() {
        controller.switchDevice(device);
    }
}
