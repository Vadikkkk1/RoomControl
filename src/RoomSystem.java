import javax.swing.*;

public class RoomSystem {
    public static void main(String[] args) {
        Room room = new Room();

        // один пульт с 4 кнопками: on, off, жалюзи, свет
        Command[] buttons = {
                new TurnOnCommand(room),
                new TurnOffCommand(room),
                new BlindsCommand(room),
                new LightCommand(room)
        };

        RoomPanel panel = new RoomPanel(room, buttons);

        JFrame frame = new JFrame("Комната: свет и жалюзи");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 450);
        frame.add(panel);
        frame.setVisible(true);
    }
}
