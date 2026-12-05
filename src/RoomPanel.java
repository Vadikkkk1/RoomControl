import javax.swing.*;
import java.awt.*;

class RoomPanel extends JPanel {
    private final Room room;
    private final Command[] buttons;

    public RoomPanel(Room room, Command[] buttons) {
        this.room = room;
        this.buttons = buttons;

        setLayout(null);
        String[] names = {"ON", "OFF", "ЖАЛЮЗИ", "СВЕТ"};
        for (int i = 0; i < buttons.length; i++) {
            JButton button = new JButton(names[i]);
            button.setBounds(420, 40 + i * 70, 140, 50);
            int index = i;
            button.addActionListener(e -> {
                buttons[index].execute();
                repaint();
            });
            add(button);
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // стена и пол
        g.setColor(new Color(230, 225, 210));
        g.fillRect(0, 0, getWidth(), getHeight());
        g.setColor(new Color(150, 110, 70));
        g.fillRect(0, 330, getWidth(), getHeight() - 330);

        // окно и небо
        g.setColor(Color.WHITE);
        g.fillRect(50, 60, 260, 190);
        g.setColor(room.isBlindsClosed() ? Color.DARK_GRAY : new Color(120, 190, 240));
        g.fillRect(60, 70, 240, 170);

        // жалюзи
        if (room.isBlindsClosed()) {
            g.setColor(Color.LIGHT_GRAY);
            for (int y = 70; y < 240; y += 16) {
                g.fillRect(60, y, 240, 10);
            }
        }

        // лампа на потолке
        g.setColor(Color.BLACK);
        g.drawLine(350, 0, 350, 50);
        g.setColor(room.isLightOn() ? Color.YELLOW : Color.GRAY);
        g.fillOval(330, 50, 40, 40);

        // стол
        g.setColor(new Color(120, 80, 50));
        g.fillRect(120, 290, 200, 15);
        g.fillRect(130, 305, 12, 45);
        g.fillRect(295, 305, 12, 45);

        // свет в комнате
        if (room.isLightOn()) {
            g.setColor(new Color(255, 255, 180, 80));
            g.fillOval(270, 30, 160, 320);
        } else {
            g.setColor(new Color(0, 0, 0, 120));
            g.fillRect(0, 0, getWidth(), getHeight());
        }

        // состояние
        g.setColor(Color.BLACK);
        g.drawString("Свет: " + (room.isLightOn() ? "вкл" : "выкл"), 20, 20);
        g.drawString("Жалюзи: " + (room.isBlindsClosed() ? "закрыты" : "открыты"), 150, 20);
    }
}
