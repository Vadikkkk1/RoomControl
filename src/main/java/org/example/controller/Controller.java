package org.example.controller;

import org.example.model.Room;
import org.example.model.device.BlindsDevice;
import org.example.model.device.Device;
import org.example.model.device.LightDevice;
import org.example.view.MyFrame;
import org.example.view.RemotePanel;
import org.example.view.RoomPanel;
import org.example.view.menu.CommandActionListener;
import org.example.view.menu.SwitchDevice;
import org.example.view.menu.TurnOff;
import org.example.view.menu.TurnOn;

import javax.swing.JToolBar;

/**
 * Контроллер (посредник): единственное место, где меняется модель.
 * Кнопки пульта ничего не знают про комнату, а виды ничего не знают про кнопки.
 */
public class Controller {

    private static Controller instance;

    private final Room room = new Room();
    private final Device light;
    private final Device blinds;
    private final MyFrame frame;
    private final RoomPanel roomPanel;
    private final RemotePanel remotePanel;

    private Controller() {
        light = new LightDevice(room);
        blinds = new BlindsDevice(room);
        room.setCurrent(light);

        roomPanel = new RoomPanel(room);
        remotePanel = new RemotePanel(room, createRemote());

        room.addObserver(roomPanel);
        room.addObserver(remotePanel);

        frame = new MyFrame();
        frame.setPanels(roomPanel, remotePanel);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    public static synchronized Controller getInstance() {
        if (instance == null) {
            instance = new Controller();
        }
        return instance;
    }

    /** Пульт: один на всю программу, 4 кнопки. */
    private JToolBar createRemote() {
        JToolBar remote = new JToolBar(JToolBar.VERTICAL);
        remote.setFloatable(false);

        remote.add(new CommandActionListener("ON", null, new TurnOn(this)));
        remote.add(new CommandActionListener("OFF", null, new TurnOff(this)));
        remote.add(new CommandActionListener("СВЕТ", null, new SwitchDevice(this, light)));
        remote.add(new CommandActionListener("ЖАЛЮЗИ", null, new SwitchDevice(this, blinds)));

        return remote;
    }

    // --- действия, которые вызывают команды пульта ---

    public void switchDevice(Device device) {
        room.setCurrent(device);
    }

    public void turnOn() {
        Device device = room.getCurrent();
        if (device != null) {
            device.on();
        }
    }

    public void turnOff() {
        Device device = room.getCurrent();
        if (device != null) {
            device.off();
        }
    }
}
