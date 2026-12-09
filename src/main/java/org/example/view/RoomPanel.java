package org.example.view;

import org.example.model.Room;

import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.util.Observable;
import java.util.Observer;

/**
 * Вид комнаты. Только читает модель и рисует — ничего не меняет.
 * Подписана на Room как Observer, поэтому перерисовкой управляет модель,
 * а не обработчик кнопки.
 */
public class RoomPanel extends JPanel implements Observer {
    private static final long serialVersionUID = 1L;

    private final transient Room room;

    public RoomPanel(Room room) {
        this.room = room;
        setPreferredSize(new Dimension(560, 440));
    }

    @Override
    public void update(Observable o, Object arg) {
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;

        // стена и пол
        g2.setColor(new Color(230, 225, 210));
        g2.fillRect(0, 0, getWidth(), getHeight());
        g2.setColor(new Color(150, 110, 70));
        g2.fillRect(0, 320, getWidth(), getHeight() - 320);

        // окно и небо
        g2.setColor(Color.WHITE);
        g2.fillRect(50, 60, 260, 190);
        g2.setColor(room.isBlindsClosed() ? Color.DARK_GRAY : new Color(120, 190, 240));
        g2.fillRect(60, 70, 240, 170);

        // жалюзи
        if (room.isBlindsClosed()) {
            g2.setColor(Color.LIGHT_GRAY);
            for (int y = 70; y < 240; y += 16) {
                g2.fillRect(60, y, 240, 10);
            }
        }

        // лампа на потолке
        g2.setColor(Color.BLACK);
        g2.drawLine(350, 0, 350, 50);
        g2.setColor(room.isLightOn() ? Color.YELLOW : Color.GRAY);
        g2.fillOval(330, 50, 40, 40);

        // стол
        g2.setColor(new Color(120, 80, 50));
        g2.fillRect(120, 280, 200, 15);
        g2.fillRect(130, 295, 12, 45);
        g2.fillRect(295, 295, 12, 45);

        // свет в комнате
        if (room.isLightOn()) {
            g2.setColor(new Color(255, 255, 180, 80));
            g2.fillOval(270, 30, 160, 310);
        } else {
            g2.setColor(new Color(0, 0, 0, 120));
            g2.fillRect(0, 0, getWidth(), getHeight());
        }

        // состояние
        g2.setColor(Color.BLACK);
        g2.setFont(new Font("SansSerif", Font.PLAIN, 12));
        g2.drawString("Свет: " + (room.isLightOn() ? "включён" : "выключен"), 20, 20);
        g2.drawString("Жалюзи: " + (room.isBlindsClosed() ? "закрыты" : "открыты"), 150, 20);
    }
}
