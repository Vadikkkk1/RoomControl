package org.example.view.menu;

import org.example.controller.Controller;

/** Кнопка OFF: выключает то устройство, на которое сейчас переключён пульт. */
public class TurnOff implements AppCommand {
    private final Controller controller;

    public TurnOff(Controller controller) {
        this.controller = controller;
    }

    @Override
    public void execute() {
        controller.turnOff();
    }
}
