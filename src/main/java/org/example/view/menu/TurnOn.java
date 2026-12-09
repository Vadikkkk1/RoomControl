package org.example.view.menu;

import org.example.controller.Controller;

/** Кнопка ON: включает то устройство, на которое сейчас переключён пульт. */
public class TurnOn implements AppCommand {
    private final Controller controller;

    public TurnOn(Controller controller) {
        this.controller = controller;
    }

    @Override
    public void execute() {
        controller.turnOn();
    }
}
